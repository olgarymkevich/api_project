package steps;

import static io.restassured.RestAssured.given;

public class RateSteps {
    public String getRateResponse(){
       return given()
                .log().all()
                .when()
                .get("https://kurs.onliner.by/sdapi/kurs/api/bestrate?currency=USD&type=nbrb")
                .then()
                .log().all()
                .statusCode(200)
                //.body("amount", equalTo(""))
                .extract()
                .asString();
    }
}
