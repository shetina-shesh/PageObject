package tests.base;

import org.junit.jupiter.api.BeforeEach;
import pages.LoginPage;

public abstract class LoginPageBaseTest extends BaseTest {
    protected LoginPage loginPage;

    @BeforeEach
    void openLoginForm() {
        loginPage = new LoginPage().openPage();
    }
}
