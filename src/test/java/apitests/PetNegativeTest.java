package apitests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

/**
 * Tapşırıq 2.2, addım 5: neqativ ssenarilər.
 */
public class PetNegativeTest extends BaseApiTest {

    @Test(description = "Mövcud olmayan ID ilə GET — 404 'Pet not found'")
    public void getNonExistentPet() {
        long missingId = randomPetId();
        // Təsadüfən mövcud ola biləcək ID-ni əvvəlcə silirik ki, test sabit olsun
        given().spec(spec).delete("/pet/{petId}", missingId);

        getPetUntilStatus(missingId, 404).then()
                .statusCode(404)
                .body("code", equalTo(1))
                .body("type", equalTo("error"))
                .body("message", equalTo("Pet not found"));
    }

    @Test(description = "Səhv formatlı ID (rəqəm əvəzinə mətn) ilə GET — 404")
    public void getPetWithInvalidIdFormat() {
        given().spec(spec)
                .when()
                .get("/pet/{petId}", "abc")
                .then()
                .statusCode(404)
                .body("message", containsString("NumberFormatException"));
    }

    @Test(description = "Mövcud olmayan pet-i DELETE — 404")
    public void deleteNonExistentPet() {
        long missingId = randomPetId();

        given().spec(spec)
                .when()
                .delete("/pet/{petId}", missingId)
                .then()
                .statusCode(404);
    }

    @Test(description = "Pozulmuş JSON ilə POST /pet — 400 'bad input'")
    public void createPetWithMalformedJson() {
        given().spec(spec)
                .body("{ \"name\": \"Rex\", ")
                .when()
                .post("/pet")
                .then()
                .statusCode(400)
                .body("message", equalTo("bad input"));
    }
}
