package praktikum.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;

public class MainPage {

    //Локаторы
    private final SelenideElement loginButton = $(byText("Войти в аккаунт"));
    private final SelenideElement mainHeader = $("h1.text_type_main-large");
    private final SelenideElement profileLink = $("a[href='/account']");

    //Локаторы вкладок

    private final SelenideElement tabBuns = $(byText("Булки")).closest("div");
    private final SelenideElement tabSauce = $(byText("Соусы")).closest("div");
    private final SelenideElement tabFilling = $(byText("Начинки")).closest("div");

    private static final String ACTIVE_TAB_CLASS = "tab_tab_type_current__2BEPc";

    //Методы
    @Step("Открыть главную страницу")
    public MainPage open() {
        Selenide.open("/");
        return this;
    }

    @Step("Нажать кнопку «Войти в аккаунт»")
    public void clickLoginButton() {
        loginButton.click();
    }

    @Step("Проверить, что главная страница загрузилась")
    public void verifyMainPageLoaded() {
        mainHeader.shouldHave(text("Соберите бургер"));
    }

    @Step("Нажать ссылку «Личный кабинет»")
    public void clickProfileLink() {
        profileLink.click();
    }

    //Методы конструктора
    @Step("Кликнуть по вкладке «{0}»")
    public void clickConstructorTab(String tabName) {
        SelenideElement targetTab;
        switch (tabName) {
            case "Булки": targetTab = tabBuns; break;
            case "Соусы": targetTab = tabSauce; break;
            case "Начинки": targetTab = tabFilling; break;
            default: throw new IllegalArgumentException("Неизвестная вкладка: " + tabName);
        }
        targetTab.shouldBe(visible).click();
    }

    @Step("Проверить, что вкладка «{0}» активна")
    public void verifyTabIsActive(String tabName) {
        SelenideElement targetTab;
        switch (tabName) {
            case "Булки": targetTab = tabBuns; break;
            case "Соусы": targetTab = tabSauce; break;
            case "Начинки": targetTab = tabFilling; break;
            default: throw new IllegalArgumentException("Неизвестная вкладка: " + tabName);
        }
        targetTab.shouldHave(cssClass(ACTIVE_TAB_CLASS));
    }

    @Step("Проверить, что секция «{0}» видна (скролл сработал)")
    public void verifySectionHeaderVisible(String sectionName) {
        $(byText(sectionName)).shouldBe(visible);
    }
}