package ru.alfabank.pages.personal_chat;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;
import ru.alfabank.alfatest.cucumber.annotations.Name;
import ru.alfabank.alfatest.cucumber.annotations.Optional;
import ru.alfabank.alfatest.cucumber.api.AkitaPage;

@Name("Новый личный чат")
public class NewPersonalChat extends AkitaPage {

    @Optional
    @FindBy(xpath = "//div[contains(@class,'style_ClientPreview')]")
    @Name("Список Клиентов")
    private ElementsCollection clientsAndKmList;

    @Optional
    @FindBy(xpath = "//button/span[contains(text(),'Перейти')]")
    @Name("Перейти")
    private SelenideElement goOver;
}
