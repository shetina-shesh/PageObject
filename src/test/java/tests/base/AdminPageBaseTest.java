package tests.base;

import config.PROPS;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import pages.AdminPage;
import pages.LoginPage;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public abstract class AdminPageBaseTest extends BaseTest {
    protected AdminPage adminPage;
    private final List<Integer> testProductIds = new ArrayList<>();

    @BeforeEach
    void signIn() {
        adminPage = new LoginPage().openPage().loginAsAdmin().shouldBeOpen();
    }

    protected String newProductName() {
        return PROPS.UI_CONFIG.product_name_test() + UUID.randomUUID();
    }

    protected String createProduct(String price) {
        String name = newProductName();
        adminPage.addGood(name, price);
        testProductIds.add(adminPage.productId(name));
        return name;
    }

    @AfterEach
    void deleteTestProducts() {
        if (testProductIds.isEmpty()) {
            return;
        }

        adminPage.openPage();
        for (int id : testProductIds) {
            adminPage.deleteGood(id);
        }
    }
}
