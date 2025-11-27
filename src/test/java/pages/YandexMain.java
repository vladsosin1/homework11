package pages;


import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class YandexMain {
    private final SelenideElement searchInput = $(".arrow__input[name=text]").as("Поле поиска");
    private final SelenideElement searchButton = $(".arrow__button[type=submit]").as("Кнопка найти");
    private final SelenideElement icon = $("svg[viewBox='0 0 26 26']").as("Красный элемент");


    @Step("Открываем страницу")
    public YandexMain openMain(){
        open("https://yandex.ru");
        return this;
    }
    @Step("Вводим текст")
    public YandexMain setSearchValue(String query){
        searchInput.click();
        searchInput.setValue(query);
        return this;
    }
    @Step("Нажимаем кнопку")
    public void clickSearchButton(){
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
        icon.shouldBe(visible);
        return this;
    }


}

