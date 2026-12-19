package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tests.base.AdminPageBaseTest;

import java.math.BigDecimal;

@DisplayName("Управление товарами в админке")
public class AdminPageTest extends AdminPageBaseTest {
    @Test
    @DisplayName("Появляется уведомление о создании товара")
    void shouldShowNotificationAfterAddingProduct() {
        createProduct("45.50");
        adminPage.check().shouldShowProductAdded();
    }

    @Test
    @DisplayName("На главной странице видны новые название и цена товара")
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
