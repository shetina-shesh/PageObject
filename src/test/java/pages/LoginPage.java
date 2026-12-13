package pages;

import com.codeborne.selenide.SelenideElement;
import config.PROPS;
import assertions.LoginPageAssert;

import static com.codeborne.selenide.Selenide.*;

public class LoginPage {

    private static final String BASE_URL = PROPS.UI_CONFIG.url();

    private final SelenideElement usernameInput =
            $x("//*[@id='username']").as("Поле «Логин»");

    private final SelenideElement passwordInput =
            $x("//*[@id='password']").as("Поле «Пароль»");

    private final SelenideElement loginButton =
            $x("//button[@type='submit']").as("Кнопка «Войти»");

    private final SelenideElement loginError =
            $x("//div[contains(@class, 'alert-danger')]").as("Сообщение об ошибке входа");

    public LoginPage openPage() {
        open(BASE_URL + "/login");
        return this;
    }

    public LoginPage enterUsername(String username) {
        usernameInput.setValue(username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        passwordInput.setValue(password);
        return this;
    }

    public LoginPage clickLoginButton() {
        loginButton.hover().click();
        return this;
    }

    public AdminPage loginAsAdmin() {
        enterUsername(PROPS.UI_CONFIG.login())
                .enterPassword(PROPS.UI_CONFIG.password())
                .clickLoginButton();
        return new AdminPage();
    }

    public LoginPageAssert check() {
        return new LoginPageAssert(this);
    }

    public SelenideElement getUsernameInput() {
        return usernameInput;
    }

    public SelenideElement getPasswordInput() {
        return passwordInput;
    }

    public SelenideElement getLoginButton() {
        return loginButton;
    }

    public SelenideElement getLoginError() {
        return loginError;
    }
}
