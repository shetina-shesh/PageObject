package tests;

import org.junit.jupiter.api.Test;
import tests.base.AdminPageBaseTest;

import java.math.BigDecimal;

public class AdminPageTest extends AdminPageBaseTest {
    @Test
    void shouldShowNotificationAfterAddingProduct() {
        createProduct("45.50");
        adminPage.check().shouldShowProductAdded();
    }

    @Test
    void shouldShowEditedProductOnMainPage() {
        String originalName = createProduct("55.50");
        int productId = adminPage.productId(originalName);
        String updatedName = newProductName();
        BigDecimal updatedPrice = new BigDecimal("77.25");
        adminPage.editGood(productId, updatedName, updatedPrice.toPlainString())
                .check()
                .shouldShowProductUpdated()
                .page()
                .returnToMainPage()
                .check()
                .shouldShowProductDetails(productId, updatedName, updatedPrice);
    }
}
