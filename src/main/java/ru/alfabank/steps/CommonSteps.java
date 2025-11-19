package ru.alfabank.steps;

import com.codeborne.selenide.Condition;
import io.cucumber.java.ru.И;
import io.cucumber.java.ru.Тогда;
import org.openqa.selenium.By;
import ru.alfabank.alfatest.cucumber.api.AkitaScenario;
import ru.alfabank.utils.VariableResolver;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static org.bouncycastle.oer.its.ieee1609dot2.basetypes.Duration.seconds;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static ru.alfabank.helpers.WaitHelpers.getElementsTextsFromList;
import static ru.alfabank.tests.core.helpers.PropertyLoader.getPropertyOrValue;


/*
 * Общие шаги, за пределами тестового сценария.
 */
public class CommonSteps {
    private final AkitaScenario akitaScenario = AkitaScenario.getInstance();

    @Тогда("выполнили аутентификацию в keycloak пользователем с логином {string} и паролем {string}")
    public void authKeycloak(String login, String password) {
        $(new By.ById("username")).setValue(getPropertyOrValue(login));
        $(new By.ById("password")).setValue(getPropertyOrValue(password));
        $(new By.ById("kc-login")).click();
    }

    @Тогда("список {string} содержит значения:")
    public void checkListContains(String listName, List<String> expectedElementValues) {
        final var expectedSize = expectedElementValues.size();
        var actualElementValues = getElementsTextsFromList(expectedSize, listName);

        for (String value : expectedElementValues) {
            assertTrue(actualElementValues.contains(value), "Значение " + value + " не найдено в списке " + actualElementValues);
        }
    }

    @Тогда("список {string} равен:")
    public void checkListEquals(String listName, List<String> expectedElementValues) {
        var actualElementValues = getElementsTextsFromList(expectedElementValues.size(), listName);

        assertEquals(expectedElementValues, actualElementValues,
                "Список '" + listName + "' не совпадает.\nОжидался: " + expectedElementValues.toString() +
                        "\nФактический: " + actualElementValues.toString());
    }

    @И("выполнено нажатие на элемент {string} с текстом {string}")
    public void clickOnElementWithText(String elementName, String text) {
        text = VariableResolver.getPropertyOrVariable(text);
        try {
            akitaScenario.getCurrentPage()
                    .getElementsList(elementName)
                    .filterBy(Condition.exactTextCaseSensitive(text))
                    .first()
                    .click();
        } catch (Exception e) {
            throw new RuntimeException("Не удалось нажать на элемент '" + elementName + "' с текстом '" + text + "'", e);
        }
    }

    @И("выполнено нажатие на элемент {string} с текстом {string} через js")
    public void clickOnElementWithTextJS(String elementName, String text) {
        text = VariableResolver.getPropertyOrVariable(text);

            var element = akitaScenario.getCurrentPage()
                    .getElementsList(elementName)
                    .filterBy(Condition.exactTextCaseSensitive(text))
                    .first();
            executeJavaScript("arguments[0].click()",element);

    }

    @И("нажимаем на элемент {string} через js")
    public void pressButtonIfEnabled(String elementName) {
        var currentElement = akitaScenario.getCurrentPage()
                .getElement(elementName);

        executeJavaScript("arguments[0].click();", currentElement);
    }

    @И("ожидаем что элемент {string} активен, в течении {int} секунд")
    public void waitElementIsClickableWithTimeout(String elementName, int second) {
        var currentElement = akitaScenario.getCurrentPage()
                .getElement(elementName);

        currentElement.shouldBe(Condition.interactable, Duration.ofSeconds(seconds));

    }
}
