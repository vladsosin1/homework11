package config;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.*;



public class TestBase {

    @BeforeAll
    public static void setupAll() {
        Configuration.browserSize = "907x879";
        Configuration.timeout = 50000;
        Configuration.pageLoadTimeout = 50000;
        Configuration.browser = "chrome";
    }

    @BeforeEach
    public void setup(){
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .savePageSource(true)
        );
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }


}
