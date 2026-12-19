package tests.base;

import io.qameta.allure.Step;
import config.PROPS;
import org.junit.jupiter.api.BeforeEach;
import pages.AdminPage;
import pages.LoginPage;
import pages.MainPage;

import java.util.List;
import java.util.UUID;

import static io.restassured.RestAssured.given;

public abstract class MainPageBaseTest extends BaseTest {
    protected MainPage mainPage;
    protected String productName;

    @BeforeEach
    @Step("Подготовить главную страницу к тесту")
    void setup() {
        AdminPage adminPage = new LoginPage().openPage().loginAsAdmin().shouldBeOpen();
        productName = ensureProductExists(adminPage);

        mainPage = new MainPage().openPage()
                .check()
                .shouldShowProduct(productName)
                .page();
    }

    @Step("Подготовить товар для проверки каталога")
    private String ensureProductExists(AdminPage adminPage) {
        List<String> productNames = given()
                .baseUri(PROPS.UI_CONFIG.url())
                .queryParam("page", 0)
                .queryParam("size", 20)
                .get("/goods/list")
                .then().statusCode(200)
                .extract().jsonPath().getList("goods.name", String.class);

        if (!productNames.isEmpty()) {
            return productNames.get(0);
        }

        String name = PROPS.UI_CONFIG.product_name_test() + UUID.randomUUID();
        adminPage.addGood(name, PROPS.UI_CONFIG.product_price())
                .check()
                .shouldShowProductInTable(name);
        return name;
    }
}
