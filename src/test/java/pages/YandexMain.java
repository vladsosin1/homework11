package pages;


import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class YandexMain {



    @Step("Открываем страницу")
    public YandexMain openMain(){
        open("https://yandex.ru");
        return this;
    }
    @Step("Вводим текст")
    public YandexMain setSearchValue(String query){
        SelenideElement searchInput = $(".arrow__input[name=text]");     // Поле поиска
        searchInput.setValue(query);
        return this;
    }
    @Step("Нажимаем кнопку")
    public void clickSearchButton(){
        SelenideElement searchButton = $(".arrow__button[type=submit]");  // Кнопка найти
        searchButton.click();
    }
    @Step("Выполнить поиск")
    public YandexMain searchFor(String query) {
        setSearchValue(query);
        clickSearchButton();
        return this;
    }
    @Step("Проверяем красный элемент")
    public YandexMain checkRedElement(){
        SelenideElement icon = $("svg[viewBox='0 0 26 26']");
        icon.shouldBe(visible);
        return this;
    }


}

