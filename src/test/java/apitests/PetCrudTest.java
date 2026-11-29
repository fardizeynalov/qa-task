package apitests;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;

/**
 * Tapşırıq 2.2, addım 1–4: pet-in yaradılması, oxunması, yenilənməsi və silinməsi.
 * Addımlar dependsOnMethods ilə ardıcıl icra olunur: biri uğursuz olsa, sonrakılar SKIP olur.
 */
public class PetCrudTest extends BaseApiTest {

    private static final String PET_NAME = "Rex";

    // Addım 1-də yaradılan pet-in ID-si sonrakı addımlarda istifadə olunur
    private long petId;

    @Test(description = "1. POST /pet — yeni pet yaradılır və ID saxlanılır")
    public void createPet() {
        long requestedId = randomPetId();

        petId = given().spec(spec)
                .body(petJson(requestedId, PET_NAME, "available"))
                .when()
                .post("/pet")
                .then()
                .statusCode(200)
                .body("id", equalTo(requestedId))
                .body("name", equalTo(PET_NAME))
                .body("status", equalTo("available"))
                .body("category.name", equalTo("Dogs"))
                .body("tags.name", hasItem("qa-task"))
                .extract().jsonPath().getLong("id");
    }

    @Test(description = "2. GET /pet/{petId} — pet oxunur, adı yoxlanılır",
            dependsOnMethods = "createPet")
    public void getPet() {
        Response response = getPetUntilStatus(petId, 200);

        response.then()
                .statusCode(200)
                .body("id", equalTo(petId))
                .body("name", equalTo(PET_NAME))
                .body("status", equalTo("available"));
    }

    @Test(description = "3. PUT /pet — status 'sold' olaraq dəyişdirilir və yoxlanılır",
            dependsOnMethods = "getPet")
    public void updatePetStatus() {
        given().spec(spec)
                .body(petJson(petId, PET_NAME, "sold"))
                .when()
                .put("/pet")
                .then()
                .statusCode(200)
                .body("id", equalTo(petId))
                .body("name", equalTo(PET_NAME))
                .body("status", equalTo("sold"));

        // Dəyişikliyin həqiqətən saxlanıldığını ayrıca GET ilə yoxlayırıq
        Response response = null;
        for (int attempt = 1; attempt <= 5; attempt++) {
            response = getPetUntilStatus(petId, 200);
            if ("sold".equals(response.jsonPath().getString("status"))) {
                break;
            }
        }
        response.then()
                .statusCode(200)
                .body("id", equalTo(petId))
                .body("status", equalTo("sold"));
    }

    @Test(description = "4. DELETE /pet/{petId} — pet silinir, sonra GET 404 qaytarır",
            dependsOnMethods = "updatePetStatus")
    public void deletePet() {
        given().spec(spec)
                .when()
                .delete("/pet/{petId}", petId)
                .then()
                .statusCode(200)
                .body("code", equalTo(200))
                .body("message", equalTo(String.valueOf(petId)));

        // Silinmiş pet üçün GET 404 qaytarmalıdır
        getPetUntilStatus(petId, 404).then()
                .statusCode(404)
                .body("type", equalTo("error"))
                .body("message", equalTo("Pet not found"));
    }
}
