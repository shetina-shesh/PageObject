package tests.base;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import config.PROPS;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public abstract class BaseTest {
    private static final String ALLURE_LISTENER = "AllureSelenide";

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
        SelenideLogger.addListener(ALLURE_LISTENER, new AllureSelenide()
                .screenshots(true)
                .savePageSource(true)
                .includeSelenideSteps(true));
    }

    @AfterEach
    void closeBrowser() {
        try {
            closeWebDriver();
        } finally {
            SelenideLogger.removeListener(ALLURE_LISTENER);
        }
    }
}
