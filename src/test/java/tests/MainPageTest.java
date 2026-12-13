package tests;

import org.junit.jupiter.api.Test;
import tests.base.MainPageBaseTest;

public class MainPageTest extends MainPageBaseTest {
    @Test
    void shouldDisplayMainPageElements() {
        mainPage.check()
                .shouldShowAdministrationButton()
                .shouldShowCatalog()
                .shouldShowProduct(productName)
                .shouldShowProductControls(productName)
                .shouldShowProductQuantity(productName, 1);
    }

    @Test
    void shouldOpenAdminPanelFromStorefront() {
        mainPage.check().shouldShowAdministrationButton();
        mainPage.openAdminPage().shouldBeOpen();
    }

    @Test
    void shouldDragGoodToCartWithQuantity() {
        mainPage.dragGoodToCart(productName, 3)
                .openCart()
                .check()
                .shouldShowProductInCart(productName, 3);
    }

    @Test
    void shouldAddProductToCartUsingButton() {
        mainPage.increaseQuantity(productName);
        mainPage.check().shouldShowProductQuantity(productName, 2);

        mainPage.decreaseQuantity(productName);
        mainPage.check().shouldShowProductQuantity(productName, 1);

        mainPage.addGoodToCart(productName)
                .openCart()
                .check()
                .shouldShowProductInCart(productName, 1);
    }
}
