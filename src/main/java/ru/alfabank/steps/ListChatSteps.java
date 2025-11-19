package ru.alfabank.steps;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import io.cucumber.java.ru.Тогда;
import org.openqa.selenium.By;
import ru.alfabank.alfatest.cucumber.api.AkitaScenario;

import static com.codeborne.selenide.Selenide.*;
import static org.junit.Assert.assertTrue;

import ru.alfabank.helpers.WaitHelpers;
import ru.alfabank.pages.CommonXpathSelectors;
import ru.alfabank.utils.VariableResolver;

import java.time.Duration;

public class ListChatSteps {
    private final AkitaScenario akitaScenario = AkitaScenario.getInstance();

    @Тогда("в видимом списке чатов присутствует чат с названием {string}")
    public void findChatByName(String expectedChat) {
        var chatName = VariableResolver.getPropertyOrVariable(expectedChat);
        akitaScenario.getCurrentPage();
        var chatElements = $$x("//span[contains(@data-test-id,'Chat:Preview:Name')]")
                .shouldBe(CollectionCondition.sizeGreaterThan(0),
                        Duration.ofSeconds(WaitHelpers.timeoutSec));

        var isChatFound = chatElements.stream().anyMatch(element -> chatName.equals(element.getText()));

        assertTrue("Чат '" + chatName + "' не найден. Доступные чаты: " + chatElements.texts(),
                isChatFound);

    }

    @Тогда("открываем контекстное меню чата с названием {string}")
    public void archiveChatByNameOnUi(String expectedChat) {
        expectedChat = VariableResolver.getPropertyOrVariable(expectedChat);
        try {
            akitaScenario.getCurrentPage()
                    .getElementsList("Имена чатов")
                    .filterBy(Condition.visible)
                    .findBy(Condition.exactOwnText(expectedChat))
                    .contextClick();
        } catch (Exception e) {
            throw new RuntimeException("Не открыть контекстное меню" + expectedChat, e);
        }
    }

    @Тогда("чат с названием {string} закреплён в списке чатов")
    public void chatIsPinned(String expectedChat) {
        expectedChat = VariableResolver.getPropertyOrVariable(expectedChat);
        var xpath = String.format(CommonXpathSelectors.ChatList.CHAT_CONTAINER_WITH_TEXT, expectedChat);
        var chatContainer = $(By.xpath(xpath))
                .shouldBe(Condition.visible, Duration.ofSeconds(WaitHelpers.timeoutSec));
        chatContainer.$x(CommonXpathSelectors.ChatList.PINE_ICON).shouldBe(Condition.visible);

    }
}
