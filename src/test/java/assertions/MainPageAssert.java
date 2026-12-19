package assertions;

import io.qameta.allure.Step;
import org.assertj.core.api.AbstractAssert;
import pages.MainPage;

import java.math.BigDecimal;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;

public final class MainPageAssert extends AbstractAssert<MainPageAssert, MainPage> {
    public MainPageAssert(MainPage page) {
        super(page, MainPageAssert.class);
    }

    public MainPage page() {
        return actual;
    }

    @Step("Проверить кнопку «Администрирование»")
    public MainPageAssert shouldShowAdministrationButton() {
        actual.getAdminButton().shouldBe(visible).shouldHave(exactText("Администрирование"));
        return this;
    }

    @Step("Проверить, что каталог и кнопка корзины видны")
    public MainPageAssert shouldShowCatalog() {
        actual.getProductsList().shouldBe(visible);
        actual.getProductCards().shouldHave(sizeGreaterThan(0));
        actual.getCartButton().shouldBe(visible, enabled);
        return this;
    }

    @Step("Проверить, что карточка товара «{name}» видна")
    public MainPageAssert shouldShowProduct(String name) {
        actual.productCard(name).shouldBe(visible);
        return this;
    }

    @Step("Проверить кнопки управления товаром «{name}»")
    public MainPageAssert shouldShowProductControls(String name) {
        actual.addToCartButton(name).shouldBe(visible, enabled).shouldHave(exactText("В корзину"));
        actual.plusButton(name).shouldBe(visible, enabled).shouldHave(exactText("+"));
        actual.minusButton(name).shouldBe(visible, enabled).shouldHave(exactText("-"));
        return this;
    }

    @Step("Проверить, что на карточке товара «{name}» выбрано {quantity} шт.")
    public MainPageAssert shouldShowProductQuantity(String name, int quantity) {
        actual.quantityInput(name).shouldBe(visible).shouldHave(exactValue(Integer.toString(quantity)));
        return this;
    }

    @Step("Проверить, что в корзине {quantity} шт. товара «{name}»")
    public MainPageAssert shouldShowProductInCart(String name, int quantity) {
        actual.getCartModal().shouldBe(visible);
        actual.cartItemQuantity(name).shouldBe(visible).shouldHave(exactText(Integer.toString(quantity)));
        return this;
    }

    @Step("Проверить итоговую сумму корзины: {amount} ₽")
    public MainPageAssert shouldShowCartTotal(BigDecimal amount) {
        actual.getCartTotal().shouldBe(visible)
                .shouldHave(match("сумма равна " + amount.toPlainString(), element -> {
                    try {
                        BigDecimal displayedAmount = new BigDecimal(element.getText().replace(',', '.'));
                        return displayedAmount.compareTo(amount) == 0;
                    } catch (NumberFormatException ignored) {
                        return false;
                    }
                }));
        return this;
    }

    @Step("Проверить уведомление об обработке заказа")
    public MainPageAssert shouldShowOrderAccepted() {
        actual.getNotifications().findBy(exactText("Заказ принят в обработку!")).shouldBe(visible);
        return this;
    }

    @Step("Проверить название «{expectedName}» и цену {expectedPrice} ₽ у товара №{productId}")
    public MainPageAssert shouldShowProductDetails(int productId, String expectedName, BigDecimal expectedPrice) {
        actual.productTitle(productId).shouldBe(visible).shouldHave(exactText(expectedName));
        actual.productPrice(productId).shouldBe(visible)
                .shouldHave(exactText(expectedPrice.stripTrailingZeros().toPlainString() + " ₽"));
        return this;
    }
}
