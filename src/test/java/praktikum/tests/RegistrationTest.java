package praktikum.tests;

import io.qameta.allure.*;
import org.junit.After;
import org.junit.Test;
import praktikum.BaseTest;
import praktikum.api.AuthApi;
import praktikum.model.User;
import praktikum.model.UserGenerator;
import praktikum.pages.RegisterPage;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.text;

@Feature("Регистрация")
public class RegistrationTest extends BaseTest {

    private String testToken;

    @Story("Успешная регистрация")
    @Test
    @Description("UI регистрация -> проверка редиректа -> API логин для получения токена -> очистка")
    @Severity(SeverityLevel.CRITICAL)
    public void successfulRegistration() {
        User user = UserGenerator.getValidUser();

        //Регистрация через UI
        new RegisterPage().open()
                .fillData(user.getName(), user.getEmail(), user.getPassword())
                .clickRegister();

        //Проверка перехода на Логин
        $("h2").shouldHave(text("Вход"));

        //Получаем токен для подтверждения регистрации
        testToken = AuthApi.login(user.getEmail(), user.getPassword());
        if (testToken == null || testToken.isEmpty()) {
            throw new AssertionError("Токен не получен. Регистрация не прошла успешно.");
        }
    }

    @Story("Валидация пароля")
    @Test
    @Description("Проверка ошибки при регистрации с паролем менее 6 символов")
    @Severity(SeverityLevel.NORMAL)
    public void registrationWithShortPassword() {
        User user = UserGenerator.getShortPasswordUser();
        RegisterPage registerPage = new RegisterPage();

        registerPage.open()
                .fillData(user.getName(), user.getEmail(), user.getPassword())
                .clickRegister();

        // новый: Проверка через тот же объект страницы
        registerPage.checkErrorText("Некорректный пароль");
    }

    @After
    public void cleanup() {
        if (testToken != null) {
            try {
                AuthApi.deleteUser(testToken);
            } catch (Exception e) {
                System.err.println("Не удалось удалить тестового пользователя: " + e.getMessage());
            }
        }
    }
}