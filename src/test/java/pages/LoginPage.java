package pages;

import io.qameta.allure.Step;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.SetValueOptions;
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

    @Step("Открыть страницу входа")
    public LoginPage openPage() {
        open(BASE_URL + "/login");
        return this;
    }

    @Step("Ввести логин")
    public LoginPage enterUsername(String username) {
        usernameInput.setValue(username);
        return this;
    }

    @Step("Ввести пароль")
    public LoginPage enterPassword(String password) {
        passwordInput.setValue(SetValueOptions.withText(password).sensitive());
        return this;
    }

    @Step("Клик по кнопке «Войти»")
    public LoginPage clickLoginButton() {
        loginButton.hover().click();
        return this;
    }

    @Step("Войти в админку")
    public AdminPage loginAsAdmin() {
        enterUsername(PROPS.UI_CONFIG.login())
                .enterAdminPassword()
                .clickLoginButton();
        return new AdminPage();
    }

    @Step("Ввести пароль администратора")
    private LoginPage enterAdminPassword() {
        passwordInput.setValue(SetValueOptions.withText(PROPS.UI_CONFIG.password()).sensitive());
        return this;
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
