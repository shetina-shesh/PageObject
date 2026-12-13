package assertions;

import org.assertj.core.api.AbstractAssert;
import pages.MainPage;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;

public final class MainPageAssert extends AbstractAssert<MainPageAssert, MainPage> {
    public MainPageAssert(MainPage page) {
        super(page, MainPageAssert.class);
    }

    public MainPageAssert shouldShowAdministrationButton() {
        actual.getAdminButton().shouldBe(visible).shouldHave(exactText("Администрирование"));
        return this;
    }

    public MainPageAssert shouldShowCatalog() {
        actual.getProductsList().shouldBe(visible);
        actual.getProductCards().shouldHave(sizeGreaterThan(0));
        actual.getCartButton().shouldBe(visible, enabled);
        return this;
    }

    public MainPageAssert shouldShowProduct(String name) {
        actual.productCard(name).shouldBe(visible);
        return this;
    }

    public MainPageAssert shouldShowProductControls(String name) {
        actual.addToCartButton(name).shouldBe(visible, enabled).shouldHave(exactText("В корзину"));
        actual.plusButton(name).shouldBe(visible, enabled).shouldHave(exactText("+"));
        actual.minusButton(name).shouldBe(visible, enabled).shouldHave(exactText("-"));
        return this;
    }

    public MainPageAssert shouldShowProductQuantity(String name, int quantity) {
        actual.quantityInput(name).shouldBe(visible).shouldHave(exactValue(Integer.toString(quantity)));
        return this;
    }

    public MainPageAssert shouldShowProductInCart(String name, int quantity) {
        actual.getCartModal().shouldBe(visible);
        actual.cartItemQuantity(name).shouldBe(visible).shouldHave(exactText(Integer.toString(quantity)));
        return this;
    }
}
