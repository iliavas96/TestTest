package ru.alfabank.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;
import ru.alfabank.alfatest.cucumber.annotations.Name;
import ru.alfabank.alfatest.cucumber.annotations.Optional;
import ru.alfabank.alfatest.cucumber.api.AkitaPage;


@Name("Главная страница")
public class MainPage extends AkitaPage {

    @FindBy(id = "downshift-0-input")
    @Name("Создать чат")
    private SelenideElement createChat;

    /**
     * Optional - аннотация, позволяющая исключать поле
     * из обязательной проверки наличия на странице при загрузке страницы
     **/
    @Optional
    @FindBy(id = "downshift-0-item-1")
    @Name("Групповой чат")
    private SelenideElement createGroupChat;

    @Optional
    @FindBy(id = "downshift-0-item-0")
    @Name("Личный чат")
    private SelenideElement createPersonalChat;

    @FindBy(id = "PERSONAL")
    @Name("Личные")
    private SelenideElement PersonalButton;

    @FindBy(id = "GROUP")
    @Name("Групповые")
    private SelenideElement GroupButton;

    @FindBy(id = "ARCHIVED")
    @Name("Архив")
    private SelenideElement ArchiveButton;

    @FindBy(xpath = CommonXpathSelectors.ChatList.CHAT_CONTAINER)
    @Name("Контейнеры чатов")
    private ElementsCollection containerChat;

    @FindBy(xpath = "//span[contains(@data-test-id,'Chat:Preview:Name')]")
    @Name("Имена чатов")
    private ElementsCollection listChats;

    @Optional
    @FindBy(xpath = "//div[contains(@class,'picker-button__content_tozqn')]")
    @Name("Кнопка контекстного меню")
    private ElementsCollection contextMenuButton;

    @FindBy(xpath = CommonXpathSelectors.ChatList.RIGHT_ARROW)
    @Name("Кнопка вправо")
    private SelenideElement rightButton;

    @FindBy(xpath = CommonXpathSelectors.ChatList.LEFT_ARROW)
    @Name("Кнопка влево")
    private SelenideElement leftButton;

    @Optional
    @FindBy(xpath = CommonXpathSelectors.ChatList.PINE_ICON)
    @Name("Иконка закрепленного сообщения")
    private SelenideElement pinIcon;

}