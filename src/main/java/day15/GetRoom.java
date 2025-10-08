package day15;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetRoom {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://automationintesting.online/auth/login";

        String userData = "{\n" +
                "\t\"username\": \"admin\",\n" +
                "\t\"password\": \"password\"\n" +
                "}";

        given()
                .header("Content-Type", "application/json")
                .body(userData)
                .when()
                .post()
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .body("token", is(notNullValue()))
                .body("$", hasKey("token"));
    }



}
