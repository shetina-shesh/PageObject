package tests.base;

import io.qameta.allure.Step;
import org.junit.jupiter.api.BeforeEach;
import pages.LoginPage;

public abstract class LoginPageBaseTest extends BaseTest {
    protected LoginPage loginPage;

    @BeforeEach
    @Step("Открыть форму входа перед тестом")
    void openLoginForm() {
        loginPage = new LoginPage().openPage();
    }
}
