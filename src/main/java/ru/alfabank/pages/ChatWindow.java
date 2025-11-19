package ru.alfabank.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;
import ru.alfabank.alfatest.cucumber.annotations.Name;

@Name("Окно чата")
public class ChatWindow extends MainPage {

    @FindBy(xpath = "//div[contains(@class,'styles_HeaderChatDesktop')]//span[contains(@data-test-id,'ClientFirstName:Header:Text')]")
    @Name("Название чата")
    private SelenideElement chatName;
}
