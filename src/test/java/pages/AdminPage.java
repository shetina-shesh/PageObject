package pages;

import io.qameta.allure.Step;
import assertions.AdminPageAssert;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import config.PROPS;

import static com.codeborne.selenide.Condition.exactValue;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.confirm;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.url;

public class AdminPage {
    private static final String ADMIN_URL = PROPS.UI_CONFIG.url() + "/admin";

    private final SelenideElement nameInput =
            $x("//*[@id='n-name']").as("Поле «Название»");
    private final SelenideElement priceInput =
            $x("//*[@id='n-price']").as("Поле «Цена»");
    private final SelenideElement addButton =
            $x("//*[@id='add-btn']").as("Кнопка «Создать»");
    private final ElementsCollection notifications =
            $$x("//*[@id='toast-container']/*").as("Уведомления админки");
    private final SelenideElement returnToMainPageLink =
            $x("//a[@href='/']").as("Ссылка «Вернуться на сайт»");

    @Step("Открыть страницу админки")
    public AdminPage openPage() {
        open(ADMIN_URL);
        return this;
    }

    @Step("Проверить, что админка открыта")
    public AdminPage shouldBeOpen() {
        webdriver().shouldHave(url(ADMIN_URL));
        nameInput.shouldBe(visible);
        return this;
    }

    @Step("Создать товар «{name}» с ценой {price} ₽")
    public AdminPage addGood(String name, String price) {
        nameInput.setValue(name);
        priceInput.setValue(price);
        addButton.hover().click();
        return this;
    }

    @Step("Изменить товар №{productId}: название «{newName}», цена {newPrice} ₽")
    public AdminPage editGood(int productId, String newName, String newPrice) {
        productNameInput(productId).setValue(newName);
        productPriceInput(productId).setValue(newPrice);
        saveButton(productId).hover().click();
        return this;
    }

    @Step("Клик по ссылке «Вернуться на сайт»")
    public MainPage returnToMainPage() {
        returnToMainPageLink.hover().click();
        return new MainPage();
    }

    @Step("Удалить товар №{productId} и подтвердить удаление")
    public void deleteGood(int productId) {
        SelenideElement deleteButton = deleteButton(productId);
        deleteButton.hover().click();
        confirm();
        deleteButton.shouldNot(exist);
    }

    private SelenideElement productNameInput(int productId) {
        return $x("//*[@id='nm-" + productId + "']").as("Поле «Название товара»");
    }

    private SelenideElement productPriceInput(int productId) {
        return $x("//*[@id='pr-" + productId + "']").as("Поле «Цена товара»");
    }

    private SelenideElement saveButton(int productId) {
        return $x("//button[@data-action='update' and @data-id='" + productId + "']")
                .as("Кнопка «Сохранить»");
    }

    private SelenideElement deleteButton(int productId) {
        return $x("//button[@data-action='delete' and @data-id='" + productId + "']")
                .as("Кнопка «Удалить» для товара #" + productId);
    }

    public AdminPageAssert check() {
        return new AdminPageAssert(this);
    }

    public SelenideElement productNameInput(String name) {
        return $$x("//input[starts-with(@id, 'nm-')]").findBy(exactValue(name))
                .as("Поле названия товара «" + name + "»");
    }

    @Step("Узнать ID товара «{name}»")
    public int productId(String name) {
        String inputId = productNameInput(name).shouldBe(visible).getAttribute("id");
        return Integer.parseInt(inputId.substring("nm-".length()));
    }

    public ElementsCollection getNotifications() {
        return notifications;
    }
}
