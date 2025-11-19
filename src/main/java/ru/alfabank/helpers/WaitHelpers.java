package ru.alfabank.helpers;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import org.awaitility.Awaitility;
import ru.alfabank.alfatest.cucumber.api.AkitaScenario;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Selenide.$$;
import static org.junit.Assert.assertEquals;
import static ru.alfabank.managers.PropertyManager.getPropertyValueByKey;

public class WaitHelpers {
    private static final AkitaScenario akitaScenario = AkitaScenario.getInstance();
    public final static int timeoutSec = Integer.parseInt(getPropertyValueByKey("UI_COMMON_TIMEOUT_SEC"));
    final static int pauseMillisec = Integer.parseInt(getPropertyValueByKey("UI_PAUSE_TIMEOUT_MILLISEC"));

    /**
     * Ожидает появления указанного количества элементов для указанного списка на странице и возвращает их текстовые значения.
     *
     * @param expectedSize ожидаемое количество элементов (должно быть положительным числом)
     * @param elementName  имя элемента из page object, по которому осуществляется поиск
     */
    public static List<String> getElementsTextsFromList(int expectedSize, String elementName) {
        ElementsCollection elements = $$(akitaScenario.getCurrentPage().getElementsList(elementName))
                .shouldHave(CollectionCondition.size(expectedSize), Duration.ofSeconds(timeoutSec));
        return elements.texts();
    }
}
