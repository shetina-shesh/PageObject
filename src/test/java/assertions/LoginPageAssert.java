package assertions;

import io.qameta.allure.Step;
import org.assertj.core.api.AbstractAssert;
import pages.LoginPage;

import static com.codeborne.selenide.Condition.*;

public final class LoginPageAssert extends AbstractAssert<LoginPageAssert, LoginPage> {
    public LoginPageAssert(LoginPage page) {
        super(page, LoginPageAssert.class);
    }

    public LoginPage page() {
        return actual;
    }

    @Step("Проверить, что форма входа видна и доступна")
    public LoginPageAssert shouldShowLoginForm() {
        actual.getUsernameInput().shouldBe(visible, enabled);
        actual.getPasswordInput().shouldBe(visible, enabled);
        actual.getLoginButton().shouldBe(visible, enabled);
        return this;
    }

    @Step("Проверить значения полей логина и пароля")
    public LoginPageAssert shouldShowEnteredCredentials(String username, String password) {
        actual.getUsernameInput().shouldHave(exactValue(username));
        actual.getPasswordInput().shouldHave(exactValue(password));
        return this;
    }

    @Step("Проверить, что появилось сообщение об ошибке входа")
    public LoginPageAssert shouldShowLoginError() {
        actual.getLoginError().shouldBe(visible);
        return this;
    }
}
