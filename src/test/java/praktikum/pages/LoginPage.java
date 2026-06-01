package praktikum.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selectors.byText;

public class LoginPage {

    //Локаторы
    // Почта пароль
    private final SelenideElement emailInput = $(byText("Email")).closest(".input__container").$("input");
    private final SelenideElement passwordInput = $(byText("Пароль")).closest(".input__container").$("input");

    // Кнопка "Войти"
    private final SelenideElement loginButton = $(byText("Войти"));

    //Методы

    @Step("Ввести email={0} и пароль={1}")
    public LoginPage fillCredentials(String email, String password) {
        emailInput.setValue(email);
        passwordInput.setValue(password);
        return this;
    }

    @Step("Нажать кнопку «Войти»")
    public void clickLogin() {
        loginButton.click();
    }

}