package main.client;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ClientAPI {
    private static final String SERVICE_BASE_URL = "https://stellarburgers.nomoreparties.site";
    private static final String ACCOUNT_REGISTRATION_URL = "/api/auth/register";
    private static final String ACCOUNT_AUTHENTICATION_URL = "/api/auth/login";
    private static final String ACCOUNT_REMOVAL_URL = "/api/auth/user";

    public ClientAPI() {
        RestAssured.baseURI = SERVICE_BASE_URL;
    }

    @Step("Execute account registration procedure")
    public Response executeAccountRegistration(Client client) {
        return given()
                .header("Content-type", "application/json")
                .body(client)
                .when()
                .post(ACCOUNT_REGISTRATION_URL);
    }

    @Step("Perform account authentication process")
    public Response performAuthentication(Client client) {
        return given()
                .header("Content-type", "application/json")
                .body(client)
                .when()
                .post(ACCOUNT_AUTHENTICATION_URL);
    }

    @Step("Execute account removal operation")
    public void executeAccountRemoval(Client client) {
        String accessToken = performAuthentication(client).then().extract().path("accessToken");
        if (accessToken != null) {
            given()
                    .header("Authorization", accessToken)
                    .delete(ACCOUNT_REMOVAL_URL);
        } else {
            given().delete(ACCOUNT_REMOVAL_URL);
        }
    }
}
