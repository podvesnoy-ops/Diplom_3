package praktikum.tests;

import io.qameta.allure.*;
import org.junit.Test;
import praktikum.BaseTest;
import praktikum.pages.MainPage;

@Feature("Конструктор бургеров")
public class ConstructorTest extends BaseTest {

    @Story("Переход на вкладку «Соусы»")
    @Test
    @Description("Проверка перехода на вкладку «Соусы» с дефолтной вкладки «Булки»")
    @Severity(SeverityLevel.NORMAL)
    public void switchToSauces() {
        MainPage mainPage = new MainPage().open();

        mainPage.clickConstructorTab("Соусы");
        mainPage.verifyTabIsActive("Соусы");
        mainPage.verifySectionHeaderVisible("Соусы");
    }

    @Story("Переход на вкладку «Начинки»")
    @Test
    @Description("Проверка перехода на вкладку «Начинки» с дефолтной вкладки «Булки»")
    @Severity(SeverityLevel.NORMAL)
    public void switchToFillings() {
        MainPage mainPage = new MainPage().open();

        mainPage.clickConstructorTab("Начинки");
        mainPage.verifyTabIsActive("Начинки");
        mainPage.verifySectionHeaderVisible("Начинки");
    }

    @Story("Переход на вкладку «Булки»")
    @Test
    @Description("Проверка перехода на вкладку «Булки» с вкладки «Соусы» (не дефолтное состояние)")
    @Severity(SeverityLevel.NORMAL)
    public void switchToBuns() {
        MainPage mainPage = new MainPage().open();

        // Переходим на "Соусы"
        mainPage.clickConstructorTab("Соусы");
        mainPage.verifyTabIsActive("Соусы");

        // Переходим на "Булки"
        mainPage.clickConstructorTab("Булки");
        mainPage.verifyTabIsActive("Булки");
        mainPage.verifySectionHeaderVisible("Булки");
    }
}