package tests;

import org.junit.jupiter.api.Test;
import tests.base.AdminPageBaseTest;

import java.math.BigDecimal;

public class CartTest extends AdminPageBaseTest {
    @Test
    void shouldPlaceOrderForThreeUnitsWithinLimit() {
        String name = createProduct("89.50");
        adminPage.returnToMainPage()
                .dragGoodToCart(name, 3)
                .openCart()
                .check()
                .shouldShowProductInCart(name, 3)
                .shouldShowCartTotal(new BigDecimal("268.50"))
                .page()
                .placeOrder()
                .check()
                .shouldShowOrderAccepted();
    }

    @Test
    void shouldCalculateTotalForDifferentProducts() {
        String firstProduct = createProduct("50.25");
        String secondProduct = createProduct("70.50");
        String thirdProduct = createProduct("30.75");

        adminPage.returnToMainPage()
                .addGoodToCart(firstProduct)
                .addGoodToCart(secondProduct)
                .addGoodToCart(thirdProduct)
                .openCart()
                .check()
                .shouldShowProductInCart(firstProduct, 1)
                .shouldShowProductInCart(secondProduct, 1)
                .shouldShowProductInCart(thirdProduct, 1)
                .shouldShowCartTotal(new BigDecimal("151.50"));
    }
}
