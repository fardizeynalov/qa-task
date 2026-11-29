package apitests;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.SSLConfig;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyStore;
import java.util.Collections;
import java.util.concurrent.ThreadLocalRandom;

import static io.restassured.RestAssured.given;


public abstract class BaseApiTest {

    protected static final String BASE_URI = "https://petstore.swagger.io/v2";

    protected RequestSpecification spec;

    @BeforeClass
    public void setUpSpec() {
        // Test uğursuz olanda sorğu/cavab avtomatik log olunur
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails(LogDetail.ALL);
        trustMacKeychainCertificates();
        spec = new RequestSpecBuilder()
                .setBaseUri(BASE_URI)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .build();
    }

    /**
     * Korporativ şəbəkədə HTTPS trafikini açan proxy öz sertifikatını təqdim edir.
     * O sertifikat macOS Keychain-də var, Java-nın cacerts anbarında isə yoxdur,
     * ona görə "PKIX path building failed" xətası yaranır.
     * Burada JDK-nın standart sertifikatları ilə Keychain sertifikatları birləşdirilir,
     * beləliklə testlər həm proxy ilə, həm də proxy-siz şəbəkədə işləyir.
     * macOS olmayan sistemlərdə heç nə dəyişmir.
     */
    private static void trustMacKeychainCertificates() {
        if (!System.getProperty("os.name", "").toLowerCase().contains("mac")) {
            return;
        }
        try {
            KeyStore merged = KeyStore.getInstance("PKCS12");
            Path cacerts = Path.of(System.getProperty("java.home"), "lib", "security", "cacerts");
            try (InputStream in = Files.newInputStream(cacerts)) {
                merged.load(in, "changeit".toCharArray());
            }
            // KeychainStore — istifadəçi keychain-i, KeychainStore-ROOT — sistem root-ları (JDK 23+)
            for (String type : new String[]{"KeychainStore", "KeychainStore-ROOT"}) {
                try {
                    KeyStore keychain = KeyStore.getInstance(type);
                    keychain.load(null, null);
                    for (String alias : Collections.list(keychain.aliases())) {
                        if (keychain.isCertificateEntry(alias)) {
                            merged.setCertificateEntry(type + ":" + alias, keychain.getCertificate(alias));
                        }
                    }
                } catch (Exception e) {
                    // Bu JDK versiyasında həmin keystore tipi olmaya bilər — keçirik
                }
            }
            RestAssured.config = RestAssured.config()
                    .sslConfig(SSLConfig.sslConfig().trustStore(merged));
        } catch (Exception e) {
            System.err.println("Keychain sertifikatları yüklənmədi, standart JDK sertifikatları istifadə olunur: " + e);
        }
    }

    protected static long randomPetId() {
        return ThreadLocalRandom.current().nextLong(9_000_000_000L, 9_999_999_999L);
    }

    protected static String petJson(long id, String name, String status) {
        return """
                {
                  "id": %d,
                  "category": { "id": 1, "name": "Dogs" },
                  "name": "%s",
                  "photoUrls": ["https://example.com/rex.jpg"],
                  "tags": [ { "id": 1, "name": "qa-task" } ],
                  "status": "%s"
                }
                """.formatted(id, name, status);
    }

    /**
     * Public Petstore bir neçə server instansiyası üzərində işləyir və yazılan
     * məlumat bəzən dərhal oxunmur. Ona görə GET gözlənilən status kodu gələnə
     * qədər qısa fasilələrlə bir neçə dəfə təkrarlanır.
     */
    protected Response getPetUntilStatus(long petId, int expectedStatus) {
        Response response = null;
        for (int attempt = 1; attempt <= 5; attempt++) {
            response = given().spec(spec).when().get("/pet/{petId}", petId);
            if (response.statusCode() == expectedStatus) {
                return response;
            }
            sleep(1000);
        }
        return response;
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
