package praktikum.api;

import com.google.gson.Gson;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import praktikum.model.AuthRequest;
import static io.restassured.RestAssured.given;

public class AuthApi {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru/api";
    private static final Gson gson = new Gson();

    //Регистрация через API.
    @Step("Регистрация пользователя: {email}")
    public static String register(String email, String password, String name) {
        //В JSON
        AuthRequest request = new AuthRequest(email, password, name);
        String jsonBody = gson.toJson(request);

        Response response = given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(jsonBody)
                .post("/auth/register")
                .then().statusCode(200).extract().response();
        return response.jsonPath().getString("accessToken");
    }

    //Авторизация через API
    @Step("Авторизация пользователя: {email}")
    public static String login(String email, String password) {

        AuthRequest request = new AuthRequest(email, password);
        String jsonBody = gson.toJson(request);

        Response response = given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(jsonBody)
                .post("/auth/login")
                .then().statusCode(200).extract().response();
        return response.jsonPath().getString("accessToken");
    }

    @Step("Удаление пользователя")
    public static void deleteUser(String accessToken) {
        given()
                .baseUri(BASE_URL)
                .header("Authorization", accessToken)
                .delete("/auth/user")
                .then().statusCode(202);
    }
}