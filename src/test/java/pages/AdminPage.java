package pages;

import com.codeborne.selenide.SelenideElement;
import config.PROPS;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.url;

public class AdminPage {
    private final SelenideElement nameInput =
            $x("//*[@id='n-name']").as("Поле «Название»");
    private final SelenideElement priceInput =
            $x("//*[@id='n-price']").as("Поле «Цена»");
    private final SelenideElement addButton =
            $x("//*[@id='add-btn']").as("Кнопка «Создать»");
    private final SelenideElement successMessage =
            $x("//*[@id='toast-container']//*[normalize-space(.)='Товар успешно добавлен!']")
                    .as("Сообщение об успешном добавлении товара");

    public AdminPage shouldBeOpen() {
        webdriver().shouldHave(url(PROPS.UI_CONFIG.url() + "/admin"));
        nameInput.shouldBe(visible);
        return this;
    }

    public void addGood(String name, String price) {
        nameInput.setValue(name);
        priceInput.setValue(price);
        addButton.hover().click();
        successMessage.shouldBe(visible);
    }
}
