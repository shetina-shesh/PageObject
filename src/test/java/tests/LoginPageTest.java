package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tests.base.LoginPageBaseTest;

@DisplayName("Вход в админку")
public class LoginPageTest extends LoginPageBaseTest {
    @Test
    @DisplayName("Форма входа отображается и принимает данные")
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
    @DisplayName("Администратор входит с верными данными")
    void shouldSignInToAdminPanel() {
        loginPage.loginAsAdmin()
                .shouldBeOpen();
    }

    @Test
    @DisplayName("При неверных данных появляется ошибка входа")
    void shouldRejectInvalidCredentials() {
        loginPage.enterUsername("wrong_username")
                .enterPassword("wrong_password")
                .clickLoginButton()
                .check()
                .shouldShowLoginError()
                .shouldShowLoginForm();
    }
}
