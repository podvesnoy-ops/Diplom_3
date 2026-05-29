package praktikum.api;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class AuthApi {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru/api";

    //Регистрация через API. Возвращает accessToken

    public static String register(String email, String password, String name) {
        Response response = given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(String.format("{\"email\":\"%s\",\"password\":\"%s\",\"name\":\"%s\"}", email, password, name))
                .post("/auth/register")
                .then().statusCode(200).extract().response();
        return response.jsonPath().getString("accessToken");
    }

    //Авторизация через API (используется после UI-регистрации)
    public static String login(String email, String password) {
        Response response = given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(String.format("{\"email\":\"%s\",\"password\":\"%s\"}", email, password))
                .post("/auth/login")
                .then().statusCode(200).extract().response();
        return response.jsonPath().getString("accessToken");
    }

    //Удаление пользователя
    public static void deleteUser(String accessToken) {
        given()
                .baseUri(BASE_URL)
                .header("Authorization", accessToken)
                .delete("/auth/user")
                .then().statusCode(202);
    }
}