package pages;

import io.qameta.allure.Step;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.DragAndDropOptions;
import config.PROPS;
import assertions.MainPageAssert;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.exactValue;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class MainPage {

    private static final String BASE_URL = PROPS.UI_CONFIG.url();

    private final SelenideElement adminButton =
            $x("//a[@href='/admin']").as("Кнопка «Администрирование»");

    private final SelenideElement cartButton =
            $x("//*[@id='open-cart-btn']").as("Кнопка «Корзина»");

    private final ElementsCollection productCards =
            $$x("//*[starts-with(@id, 'card-')]").as("Карточки товаров");

    private final SelenideElement productsList =
            $x("//*[@id='products-list']").as("Список товаров");

    private final SelenideElement cartModal =
            $x("//*[@id='cartModal']").as("Окно корзины");
    private final SelenideElement orderButton =
            $x("//*[@id='makeOrder']").as("Кнопка «Оформить заказ»");
    private final SelenideElement cartTotal =
            $x("//*[@id='total-price']").as("Общая стоимость корзины");
    private final ElementsCollection notifications =
            $$x("//*[@id='toast-container']/*").as("Уведомления витрины");


    @Step("Открыть главную страницу")
    public MainPage openPage() {
        open(BASE_URL);
        return this;
    }

    @Step("Клик по кнопке «Администрирование»")
    public AdminPage openAdminPage() {
        adminButton.hover().click();
        return new AdminPage();
    }

    @Step("Добавить товар «{name}» в корзину")
    public MainPage addGoodToCart(String name) {
        addToCartButton(name).hover().click();
        return this;
    }

    @Step("Клик по кнопке «Корзина»")
    public MainPage openCart() {
        cartButton.hover().click();
        return this;
    }

    @Step("Клик по кнопке «Оформить заказ»")
    public MainPage placeOrder() {
        orderButton.hover().click();
        return this;
    }

    public SelenideElement getCartTotal() {
        return cartTotal;
    }

    public ElementsCollection getNotifications() {
        return notifications;
    }

    @Step("Найти количество товара «{name}» в корзине")
    public SelenideElement cartItemQuantity(String name) {
        String productId = productCard(name).shouldBe(visible).getAttribute("data-id");
        return cartModal.$x(".//*[@id='cart-item-" + productId + "']//span")
                .as("Количество товара «" + name + "» в корзине");
    }

    @Step("Клик по кнопке «+» для товара «{name}»")
    public MainPage increaseQuantity(String name) {
        plusButton(name).hover().click();
        return this;
    }

    @Step("Клик по кнопке «−» для товара «{name}»")
    public MainPage decreaseQuantity(String name) {
        minusButton(name).hover().click();
        return this;
    }

    @Step("Перетащить в корзину товар «{name}» в количестве {quantity}")
    public MainPage dragGoodToCart(String name, int quantity) {

        if (quantity < 1) {
            throw new IllegalArgumentException(
                    "Количество товара должно быть не меньше 1"
            );
        }

        SelenideElement input = quantityInput(name);
        int currentQuantity = Integer.parseInt(input.shouldBe(visible).getValue());
        for (int i = currentQuantity; i < quantity; i++) {
            increaseQuantity(name);
        }
        input.shouldHave(exactValue(Integer.toString(quantity)));

        SelenideElement card = productCard(name).shouldBe(visible);
        cartButton.shouldBe(visible);
        card.dragAndDrop(DragAndDropOptions.to(cartButton));

        return this;
    }

    public SelenideElement productCard(String name) {
        return productCards.findBy(attribute("data-name", name))
                .as("Карточка товара «" + name + "»");
    }

    private SelenideElement productCard(int productId) {
        return $x("//*[@id='card-" + productId + "']").as("Карточка товара #" + productId);
    }

    public SelenideElement productTitle(int productId) {
        return productCard(productId).$x(".//h4").as("Название товара");
    }

    public SelenideElement productPrice(int productId) {
        return productCard(productId).$x("./div[contains(normalize-space(.), ' ₽')]").as("Цена товара");
    }

    public SelenideElement addToCartButton(String name) {
        return productCard(name)
                .$x(".//button[@data-action='add-to-cart']").as("Кнопка «В корзину»");
    }

    public SelenideElement plusButton(String name) {
        return productCard(name)
                .$x(".//button[@data-step='1']").as("Кнопка «+»");
    }

    public SelenideElement minusButton(String name) {
        return productCard(name)
                .$x(".//button[@data-step='-1']").as("Кнопка «-»");
    }

    public SelenideElement quantityInput(String name) {
        return productCard(name)
                .$x(".//input[starts-with(@id, 'q-')]").as("Поле «Количество товара»");
    }


    public MainPageAssert check() {
        return new MainPageAssert(this);
    }

    public SelenideElement getAdminButton() {
        return adminButton;
    }

    public SelenideElement getCartButton() {
        return cartButton;
    }

    public SelenideElement getProductsList() {
        return productsList;
    }

    public ElementsCollection getProductCards() {
        return productCards;
    }

    public SelenideElement getCartModal() {
        return cartModal;
    }
}
