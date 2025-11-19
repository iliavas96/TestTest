package ru.alfabank.pages.group_chat;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;
import ru.alfabank.alfatest.cucumber.annotations.Name;
import ru.alfabank.alfatest.cucumber.api.AkitaPage;

@Name("Создать групповой чат")
public class CreateGroupChat extends AkitaPage {

@FindBy(xpath = "//div[contains(@class,'inputWrapper')]//textarea")
@Name("Название")
private SelenideElement nameChatInput;

@FindBy(xpath = "//span[text()='Сотрудники банка']/parent::div/following-sibling::div//span[contains(@data-test-id,'Client.Preview.Name.ByClient')]")
@Name("Участники")
private ElementsCollection participantsList;

@FindBy(xpath = "//span[text()='Создать чат']/parent::button ")
@Name("Создать чат")
private SelenideElement createChatButton;

}