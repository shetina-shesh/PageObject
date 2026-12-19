package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tests.base.MainPageBaseTest;

@DisplayName("Главная страница")
public class MainPageTest extends MainPageBaseTest {
    @Test
    @DisplayName("На главной странице видны каталог и кнопки управления")
    void shouldDisplayMainPageElements() {
        mainPage.check()
                .shouldShowAdministrationButton()
                .shouldShowCatalog()
                .shouldShowProductControls(productName)
                .shouldShowProductQuantity(productName, 1);
    }

    @Test
    @DisplayName("С главной страницы открывается админка")
    void shouldOpenAdminPanelFromMainPage() {
        mainPage.check()
                .shouldShowAdministrationButton()
                .page()
                .openAdminPage()
                .shouldBeOpen();
    }

    @Test
    @DisplayName("Перетаскивание добавляет в корзину три единицы товара")
    void shouldDragGoodToCartWithQuantity() {
        mainPage.dragGoodToCart(productName, 3)
                .openCart()
                .check()
                .shouldShowProductInCart(productName, 3);
    }

    @Test
    @DisplayName("Кнопки меняют количество и добавляют товар в корзину")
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
