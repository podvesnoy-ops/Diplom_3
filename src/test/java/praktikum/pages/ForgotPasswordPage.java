package praktikum.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import static com.codeborne.selenide.Selenide.*;

public class ForgotPasswordPage {

    // Ссылка "Войти" на странице восстановления пароля
    private final SelenideElement loginLink = $("a[href='/login']");

    @Step("Открыть страницу восстановления пароля")
    public ForgotPasswordPage open() {
        Selenide.open("/forgot-password");
        return this;
    }

    @Step("Нажать ссылку «Войти» на странице восстановления пароля")
    public void clickLoginLink() {
        loginLink.click();
    }
}