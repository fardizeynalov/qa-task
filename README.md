# AzPay Bank — QA tapşırığı

Fiktiv "AzPay Bank" mobil tətbiqinin giriş ekranı üçün test analizi, köməkçi funksiyalar
və [Petstore](https://petstore.swagger.io/) API üçün avtomatlaşdırılmış testlər.

**Texnologiyalar:** Java 23, Maven, TestNG 7.10.2, RestAssured 5.5.0

## Struktur

| Yol | Məzmun |
|---|---|
| `requirements.txt` | Tələblər və tapşırıq |
| `docs/test-analysis.md` | Test analizi |
| `docs/AI_USAGE.md` | AI istifadəsi haqqında qeydlər |
| `src/main/java/code/` | Tapşırıq 2.1: funksiyalar və yoxlama skripti |
| `src/test/java/apitests/` | Tapşırıq 2.2: API testləri |
| `testng.xml` | API testlərinin TestNG suite faylı |

## Tələblər

- JDK 23 və ya daha yeni
- Maven
- İnternet bağlantısı (asılılıqlar və Petstore üçün)

Bütün əmrlər layihənin kök qovluğundan icra olunur.

## Kodu işə salmaq (2.1)

```bash
mvn compile
java -cp target/classes code.LoginUtilsDemo
```

Skript hər nümunənin girişini, nəticəsini və PASS/FAIL statusunu çap edir.
IntelliJ-də `LoginUtilsDemo` sinfinin `main` metodunu işə salmaq olar.

## API testlərini işə salmaq (2.2)

```bash
mvn test
```

IntelliJ-də `testng.xml` → sağ klik → **Run**.
Hesabat: `target/surefire-reports/index.html`

## Petstore əlçatan olmazsa

Testlər mock yox, public `https://petstore.swagger.io/v2` serverindən istifadə edir.
Server əlçatan olmadıqda testlər kod səhvi olmadan da uğursuz olur: `UnknownHostException`,
`ConnectException`, timeout və ya gözlənilməyən `5xx` cavabı. `PetCrudTest`-də bir addım
uğursuz olarsa, ondan asılı addımlar `SKIP` olur.

Serverin vəziyyətini yoxlamaq üçün:

```bash
curl -i "https://petstore.swagger.io/v2/pet/findByStatus?status=sold"
```

Cavab `200` deyilsə, bir az sonra yenidən cəhd edin. 2.1-dəki kod Petstore-dan asılı deyil.

## SSL xətası

```
SSLHandshakeException: PKIX path building failed: unable to find valid certification path to requested target
```

**Səbəb:** korporativ proxy HTTPS trafikini öz sertifikatı ilə açır, Java-nın `cacerts`
anbarında isə bu sertifikat yoxdur. Bu, Petstore-un əlçatmazlığı demək deyil.

- **macOS:** əlavə addım tələb olunmur. `BaseApiTest` JDK və Keychain sertifikatlarını
  birləşdirir. Proxy sertifikatı Keychain-də olmalıdır.
- **Windows / Linux:** proxy-nin CA sertifikatını JDK-ya əlavə edin (admin hüququ tələb oluna bilər):

  ```bash
  keytool -importcert -cacerts -alias corporate-proxy -file proxy-ca.crt -storepass changeit
  ```

Asılılıqlar endirilərkən Maven-in özü də bu xətanı verə bilər. `BaseApiTest`-dəki həll
Maven-ə aid deyil. macOS-da bu halda:

```bash
mvn test -Djavax.net.ssl.trustStoreType=KeychainStore
```
