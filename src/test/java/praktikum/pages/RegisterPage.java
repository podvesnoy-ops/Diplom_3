package praktikum.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selectors.byText;

public class RegisterPage {

    //Локаторы
    private final SelenideElement nameInput = $(byText("Имя")).closest(".input__container").$("input");
    private final SelenideElement emailInput = $(byText("Email")).closest(".input__container").$("input");
    private final SelenideElement passwordInput = $(byText("Пароль")).closest(".input__container").$("input");
    private final SelenideElement loginLink = $("a[href='/login']");
    private final SelenideElement errorText = $(".input__error");
    //Кнопка Зарегистрироваться
    private final SelenideElement registerButton = $(byText("Зарегистрироваться"));

    //Методы
    @Step("Открыть страницу регистрации")
    public RegisterPage open() {
        Selenide.open("/register");
        return this;
    }

    @Step("Заполнить форму: name={0}, email={1}, password={2}")
    public RegisterPage fillData(String name, String email, String password) {
        nameInput.setValue(name);
        emailInput.setValue(email);
        passwordInput.setValue(password);
        return this;
    }

    @Step("Нажать кнопку «Зарегистрироваться»")
    public void clickRegister() {
        registerButton.click();
    }

    @Step("Нажать ссылку «Уже зарегистрированы? Войти»")
    public void clickLoginLink() {
        loginLink.click();
    }


    //Проверка текста ошибки
    public void checkErrorText(String expectedText) {
        errorText.shouldHave(text(expectedText));
    }
}