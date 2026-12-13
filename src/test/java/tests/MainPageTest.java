package tests;

import org.junit.jupiter.api.Test;
import tests.base.MainPageBaseTest;

public class MainPageTest extends MainPageBaseTest {
    @Test
    void shouldDisplayMainPageElements() {
        mainPage.check()
                .shouldShowAdministrationButton()
                .shouldShowCatalog()
                .shouldShowProductControls(productName)
                .shouldShowProductQuantity(productName, 1);
    }

    @Test
    void shouldOpenAdminPanelFromMainPage() {
        mainPage.check()
                .shouldShowAdministrationButton()
                .page()
                .openAdminPage()
                .shouldBeOpen();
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
        mainPage.increaseQuantity(productName)
                .check()
                .shouldShowProductQuantity(productName, 2)
                .page()
                .decreaseQuantity(productName)
                .check()
                .shouldShowProductQuantity(productName, 1)
                .page()
                .addGoodToCart(productName)
                .openCart()
                .check()
                .shouldShowProductInCart(productName, 1);
    }
}
