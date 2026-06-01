package praktikum.tests;

import io.qameta.allure.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import praktikum.BaseTest;
import praktikum.api.AuthApi;
import praktikum.model.User;
import praktikum.model.UserGenerator;
import praktikum.pages.ForgotPasswordPage;
import praktikum.pages.LoginPage;
import praktikum.pages.MainPage;
import praktikum.pages.RegisterPage;
import static com.codeborne.selenide.Selenide.open;

@Feature("Вход в систему")
public class LoginTest extends BaseTest {

    private User testUser;
    private String testToken;

    @Before
    public void createTestUser() {
        // Создаём пользователя через API перед каждым тестом на вход
        testUser = UserGenerator.getValidUser();
        testToken = AuthApi.register(testUser.getEmail(), testUser.getPassword(), testUser.getName());
    }

    @Story("Вход по кнопке «Войти в аккаунт» на главной")
    @Test
    @Description("Клик по кнопке на главной → переход на логин → вход → проверка главной")
    @Severity(SeverityLevel.CRITICAL)
    public void loginViaButtonOnMainPage() {
        //Открываем главную и кликаем по кнопке "Войти в аккаунт"
        open("/");
        new MainPage().clickLoginButton();

        //Заполняем форму входа и входим
        new LoginPage()
                .fillCredentials(testUser.getEmail(), testUser.getPassword())
                .clickLogin();

        //Проверяем, что попали на главную (виден заголовок конструктора)
        new MainPage().verifyMainPageLoaded();
    }

    @Story("Вход через кнопку «Личный кабинет»")
    @Test
    @Description("Клик по «Личный кабинет» без авторизации -> редирект на логин -> вход -> проверка главной")
    @Severity(SeverityLevel.CRITICAL)
    public void loginViaProfileLink() {
        //Открываем главную и кликаем по ссылке "Личный кабинет" в хедере
        open("/");
        new MainPage().clickProfileLink(); // Ссылка профиля в хедере

        //Заполняем форму входа и входим
        new LoginPage()
                .fillCredentials(testUser.getEmail(), testUser.getPassword())
                .clickLogin();

        //Проверяем, что попали на главную
        new MainPage().verifyMainPageLoaded();
    }

    @Story("Вход через кнопку в форме регистрации")
    @Test
    @Description("Переход с /register на /login по ссылке «Войти» -> вход -> проверка главной")
    @Severity(SeverityLevel.CRITICAL)
    public void loginFromRegistrationForm() {
        //Открываем регистрацию и кликаем ссылку "Уже зарегистрированы? Войти"
        new RegisterPage().open().clickLoginLink();

        //Вводим данные и входим
        new LoginPage()
                .fillCredentials(testUser.getEmail(), testUser.getPassword())
                .clickLogin();

        //Проверяем, что попали на главную
        new MainPage().verifyMainPageLoaded();
    }

    @Story("Вход через кнопку в форме восстановления пароля")
    @Test
    @Description("Переход с /forgot-password на /login -> вход -> проверка главной")
    @Severity(SeverityLevel.CRITICAL)
    public void loginFromPasswordResetForm() { //bvz
        //Открываем восстановление пароля и кликаем ссылку "Войти"
        new ForgotPasswordPage().open().clickLoginLink();

        //Вводим данные и входим
        new LoginPage()
                .fillCredentials(testUser.getEmail(), testUser.getPassword())
                .clickLogin();

        //Проверяем, что попали на главную
        new MainPage().verifyMainPageLoaded();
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