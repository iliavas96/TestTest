package ru.alfabank.pages.group_chat;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import lombok.Data;
import lombok.Getter;
import org.openqa.selenium.support.FindBy;
import ru.alfabank.alfatest.cucumber.annotations.Name;
import ru.alfabank.alfatest.cucumber.annotations.Optional;
import ru.alfabank.alfatest.cucumber.api.AkitaPage;

@Name("Выбрать участников группового чата")
public class SelectParticipantsGroupChat extends AkitaPage {

    @FindBy(xpath = "//input[@data-test-id='members.Search.Input']")
    @Name("Поиск")
    private SelenideElement searchInput;

    @Optional
    @FindBy(xpath = "//div[contains(@class, 'style_GroupMemberItem')]")
    @Name("Список КМ и Клиентов")
    private ElementsCollection clientsAndKmList;

    @FindBy(id = "operators")
    @Name("Вкладка Сотрудники банка")
    private SelenideElement operators;

    @FindBy(id = "clients")
    @Name("Вкладка Клиенты")
    private SelenideElement clients;

    @FindBy(xpath = "//span[text()='Далее']/..")
    @Name("Далее")
    private SelenideElement fartherButton;

    @Optional
    @FindBy(xpath = "//*[@data-test-id='Transfer:Chat:Info']")
    @Name("Ошибка при создании пустого чата")
    private SelenideElement errorCreateGroupChat;
}
