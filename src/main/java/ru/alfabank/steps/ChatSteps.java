package ru.alfabank.steps;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import io.cucumber.java.bg.И;
import ru.alfabank.AllureLogger;
import ru.alfabank.alfatest.cucumber.api.AkitaScenario;
import ru.alfabank.utils.VariableResolver;

import java.time.Duration;
import static ru.alfabank.managers.PropertyManager.getPropertyValueByKey;


public class ChatSteps {
    private final AkitaScenario akitaScenario = AkitaScenario.getInstance();
    private final int timeoutSec = Integer.parseInt(getPropertyValueByKey("UI_COMMON_TIMEOUT_SEC"));

    @И("пользователь выбирает участника группового чата по имени или должности {string}")
    public void selectParticipantsGroupByName(String managerName) {
        ElementsCollection participants = akitaScenario
                .getCurrentPage()
                .getElementsList("Список КМ и Клиентов")
                .shouldBe(CollectionCondition.sizeGreaterThan(0), Duration.ofSeconds(timeoutSec));
        var participant = participants.filterBy(Condition.matchText(".*" + managerName + ".*")).first();

        if (participant.exists()) {
            participant.$("label").click();
            AllureLogger.info("Участник выбран: " + managerName);
        } else {
            AllureLogger.error("Участник не найден: " + managerName + "\nСписок участников: " + participants.texts());
            throw new AssertionError("Участник не найден: " + managerName + "\nСписок участников: " + participants.texts());
        }
    }

    @И("пользователь выбирает участника личного чата по имени или должности {string}")
    public void selectParticipantsPersonalByName(String clientName) {
        clientName = VariableResolver.getPropertyOrVariable(clientName);
        ElementsCollection participants = akitaScenario
                .getCurrentPage()
                .getElementsList("Список Клиентов")
                .shouldBe(CollectionCondition.sizeGreaterThan(0), Duration.ofSeconds(timeoutSec));
        var participant = participants.filterBy(Condition.matchText(".*" + clientName + ".*")).first();
        if (participant.exists()) {
            participant.click();
            AllureLogger.info("Участник выбран: " + clientName);
        } else {
            AllureLogger.error("Участник не найден: " + clientName + "\nСписок участников: " + participants.texts());
            throw new AssertionError("Участник не найден: " + clientName + "\nСписок участников: " + participants.texts());
        }
    }
}
