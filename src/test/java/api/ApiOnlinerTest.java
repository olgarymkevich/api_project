package api;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ApiOnlinerTest {

    @DataProvider(name = "currencies")
    public Object[][] currencyProvider() {
        return new Object[][] {
                {"USD"},
                {"RUB"},
                {"EUR"}
        };
    }
    @Test(dataProvider = "currencies")
    public void checkRate(String currency) {
        String url = "https://kurs.onliner.by/sdapi/kurs/api/bestrate?currency=" + currency + "USD&type=nbrb";
        String responseBody = given()
                .log().all()
                .when()
                .get(url)
                .then()
                .log().all()
                .statusCode(200)
                //.body("amount", equalTo(""))
                .extract()
                .asString();

        System.out.println(responseBody.toUpperCase());
    }
}
