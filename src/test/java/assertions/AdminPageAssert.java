package assertions;

import io.qameta.allure.Step;
import org.assertj.core.api.AbstractAssert;
import pages.AdminPage;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.matchText;
import static com.codeborne.selenide.Condition.visible;

public final class AdminPageAssert extends AbstractAssert<AdminPageAssert, AdminPage> {
    public AdminPageAssert(AdminPage page) {
        super(page, AdminPageAssert.class);
    }

    public AdminPage page() {
        return actual;
    }

    @Step("Проверить уведомление о создании товара")
    public AdminPageAssert shouldShowProductAdded() {
        actual.getNotifications().findBy(exactText("Товар успешно добавлен!")).shouldBe(visible);
        return this;
    }

    @Step("Проверить уведомление об обновлении товара")
    public AdminPageAssert shouldShowProductUpdated() {
        actual.getNotifications().findBy(matchText("^Товар #\\d+ обновлен$")).shouldBe(visible);
        return this;
    }

    @Step("Проверить, что товар «{name}» виден в таблице админки")
    public AdminPageAssert shouldShowProductInTable(String name) {
        actual.productNameInput(name).shouldBe(visible);
        return this;
    }
}
