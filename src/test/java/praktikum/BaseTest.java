package praktikum;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Allure;
import org.junit.After;
import org.junit.Before;

public class BaseTest {

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");

        // Базовые настройки
        Configuration.baseUrl = "https://stellarburgers.education-services.ru";
        Configuration.timeout = 10000;
        Configuration.pageLoadStrategy = "eager";
        Configuration.browserSize = "1920x1080";
        Configuration.headless = true;

        if ("yandex".equalsIgnoreCase(browser)) {
            //Путь к драйверу
            System.setProperty("webdriver.chrome.driver", "D:/Diplom_3/yandexdriver.exe");

            //Настраиваем браузер
            Configuration.browser = "chrome";
            Configuration.browserBinary = "C:/Program Files/Yandex/YandexBrowser/Application/browser.exe";

            System.out.println("Запуск в браузере:  Yandex");
        }

        Allure.description("Browser: " + browser);
        System.out.println("Запуск в браузере: " + browser);
    }

    @After
    public void tearDown() {
        WebDriverRunner.closeWebDriver();
    }
}