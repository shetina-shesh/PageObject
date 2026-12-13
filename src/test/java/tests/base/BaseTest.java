package tests.base;

import com.codeborne.selenide.Configuration;
import config.PROPS;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public abstract class BaseTest {
    @BeforeEach
    void configureBrowser() {
        System.out.println("URL из конфига: " + PROPS.UI_CONFIG.url());
        System.out.println("TIMEOUT из конфига: " + PROPS.UI_CONFIG.timeout());
        System.out.println("LOG_LEVEL из конфига: " + PROPS.UI_CONFIG.log_level());
        System.out.println("PRODUCT_NAME_ADMIN из конфига: " + PROPS.UI_CONFIG.product_name_admin());
        System.out.println("PRODUCT_NAME_TEST из конфига: " + PROPS.UI_CONFIG.product_name_test());
        System.out.println("PRODUCT_NAME_REFRESH из конфига: " + PROPS.UI_CONFIG.product_name_refresh());
        System.out.println("PRODUCT_NAME_EXPENSIVE из конфига: " + PROPS.UI_CONFIG.product_name_expensive());
        System.out.println("PRODUCT_PRICE из конфига: " + PROPS.UI_CONFIG.product_price());

        Configuration.browser = "chrome";
        Configuration.timeout = PROPS.UI_CONFIG.timeout();
    }

    @AfterEach
    void closeBrowser() {
        closeWebDriver();
    }
}
