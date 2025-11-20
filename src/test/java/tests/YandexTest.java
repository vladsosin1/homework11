package tests;


import config.TestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.YandexMain;




public class YandexTest extends TestBase {

    YandexMain yandexMain = new YandexMain();

    @Test
    @DisplayName("UI-тест для yandex.ru")
    public void testSearch(){
        yandexMain
                .openMain()
                .searchFor("Привет")
                .clickSearchButton();
        yandexMain.checkRedElement();
    }

}
