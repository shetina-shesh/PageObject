package tests;

import org.junit.jupiter.api.Test;
import tests.base.LoginPageBaseTest;

public class LoginPageTest extends LoginPageBaseTest {
    @Test
    void shouldDisplayLoginForm() {
        String username = "test-user";
        String password = "test-password";

        loginPage.check()
                .shouldShowLoginForm()
                .page()
                .enterUsername(username)
                .enterPassword(password)
                .check()
                .shouldShowEnteredCredentials(username, password);
    }

    @Test
    void shouldSignInToAdminPanel() {
        loginPage.loginAsAdmin()
                .shouldBeOpen();
    }

    @Test
    void shouldRejectInvalidCredentials() {
        loginPage.enterUsername("wrong_username")
                .enterPassword("wrong_password")
                .clickLoginButton()
                .check()
                .shouldShowLoginError()
                .shouldShowLoginForm();
    }
}
