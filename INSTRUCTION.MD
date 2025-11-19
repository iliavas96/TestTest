Инструкция по настройке тестового окружения и работы с автотестами
===================================================================

# Содержание:
- [1. Получение доступов](#1.-получение-доступов)
    * [Локальный администратор](#локальный-администратор)
    * [Доступ к репозиторию "Autotests"](#доступ-к-репозиторию-"AutoTests")
    * [Доступ к репозиторию автотестов проекта](#Доступ-к-репозиторию-автотестов-проекта)
- [2. Настройка окружения и инструментов для разработки](#2.-настройка-окружения-и-инструментов-для-разработки)
    * [Плагины для Intellij IDEA](#Плагины-для-Intellij-IDEA)
- [3. Работа с git](#3.-работа-с-git)
- [4. Знакомство с фреймворком Akita](#4.-Знакомство-с-фреймворком-Akita)
    * [Что такое и на чем основывается](#Что-такое-и-на-чем-основывается)
    * [Структура проекта автотестов](#Структура-проекта-автотестов)
    * [Cписок шагов](#Cписок-шагов)
    * [Правило написания feature файлов](#Правило-написания-feature-файлов)
    * [Начало работы](#Начало-работы) 
- [5. Запуск тестов](#6.-Запуск-тестов)
- [6. Тестирование верстки с Galen Framework](#Тестирование-верстки-с-Galen-Framework)
- [7. Отчет о тестировании](#7.-Отчет-о-тестировании)
    * [CucumberReport](#CucumberReport)
    * [ReportPortal](#ReportPortal)
- [8. Полезные ссылки](#8.-Полезные-ссылки)

## **1. Получение доступов** 

### **Локальный администратор**
Предварительно удостоверьтесь, что являетесь локальным администратором на своей машине (заявка на предоставление 01.02 ИТ с обоснованием "Установка разработческого ПО для работ по проекту...")

### **Доступ к репозиторию "AutoTests"**
Проверяем доступ к репозиторию шаблона автотестов: (естественно, предварительно нужно залогиниться в git под своей банковской учеткой). Путь: /git -> Projects -> AutoTests -> akita-testing-template. Если проект или репозиторий недоступен - нужно получить права для ваших проектов и к репозиторию akita-testing-template - завести заявку на доступ в stash (02.05.30).

### **Доступ к репозиторию автотестов проекта**
Если автотесты пишутся в рамках проекта, то под них должен быть создан репозиторий.
Про использования темплейта в своем проекте будет рассказано позже в пункте *[3. Работа с git](#работа-с-git)*


## **2. Настройка окружения и инструментов для разработки**

### **Плагины для Intellij IDEA:**
* Cucumber for Java
* Gherkin
* Lombok

#### Установка плагинов
Для плагина **Lombok** в настройках:
* в разделе **Build, Execution, Deployment -> Compiler -> Annotation Processors** требуется поставить галочку **Enable annotation processing**
* в разделе **Other settings -> Lombok plugin**
требуется поставить галочку **Enable lombok plugin for this project**


## **3. Работа с git**
Для работы с проектом и удаленным репозиторием понадобятся знания git.

#### Для скачивания проекта
Если в консоле: переходим на нужную директорию, куда хотим сохранить проект и выполняем следующую команду:
> `git clone ssh://git@git/{ваш проект}/{ваш репозиторий}.git`

Клонировать проект можно как по ssh, так и по http.   
Если через Intellij IDEA: File -> New -> Project from Version Control -> Git. 

#### Удаление связи с master веткой удаленного репозитория темплейта
Это необходимо сделать для того, чтобы не пушить в master-ветку удаленного репозитория свои изменения и создать ссылку
на свой репозиторий.

Выполняются следующие команды:
* посмотреть свои удаленные репозитории:
`git remote -v`
* просмотр детальной информации по удаленному репозиторию: 
`git remote show <remoteName>`
* удалить ссылку на удаленный репозиторий: 
`git remote remove <remoteName>`
* добавить ссылку на удаленный репозиторий: 
`git remote add <remoteName> *<https://github.com/exampleUser/exampleRepo*`

здесь `<remoteName>` -  название ссылки до удаленного репозитория

#### Для коммита и пушинга изменений в удаленный репозиторий
Через консоль: 
* взять все изменения из удаленной ветки для избежания конфликтов:
`git pull origin remoteBranchName`
* проверить что было изменено: 
`git status`
* добавить файлы в коммит:
`git add список_файлов_в_коммит`
* сделать коммит с изменениями в выбранных файлах:
`git commit -m "commit_message"`
* оправить в удаленную ветку удаленного репозитория:
`git push origin remoteBranchName`

Через Intellij IDEA:
Command/Control + K и далее по UI все очевидно: выбираем файлы для коммита, в правом нижнем углу всплывающего окна нажимаем commit или commit and push; в следующем всплывающем окне выбираем коммиты для паблишинга.


## **4. Знакомство с фреймворком Akita**

### **Что такое и на чем основывается**
Akita - BDD библиотека шагов для тестирования на основе cucumber и selenide. Тесты пишутся на русском языке и представляют собой пользовательские сценарии, которые могут выступать в качестве пользовательской документации на приложение.

Для написания тестового сценария достаточно подключить библиотеку и воспользоваться любым готовым шагом из ru.alfabank.ru.alfabank.steps

Например:  
```
Функционал: Страница депозитов  
  Сценарий: Открытие депозита  
    Допустим совершен переход на страницу "Депозиты" по ссылке "depositsUrl"  
    Когда выполнено нажатие на кнопку "Открыть депозит"  
    Тогда страница "Открытие депозита" загрузилась
```

### **Структура проекта автотестов**
* папка gradle содержит в себе все необходимое для работы градловых команд. Самое важное здесь: distributionUrl=http\://binary/artifactory/gradle-wrapper-remote/distributions/gradle-7.5.1-bin.zip

* файл build.gradle содержит информацию о всех подгружаемых библиотеках и плагинах для нашего тестового проекта.
 Плагины для запуска тестов и генерации отчета:   
   ```classpath 'ru.alfalab.gradle:cucumber-reporting-gradle-plugin:1.0.0' ```   
   ```classpath 'ru.alfabank.tests:cucumber-parallel-test-plugin:2.0.0' ```
    
    В данном файле указывается местоположение пакетов с шагами. 
    Для того, чтобы Cucumber смог сопоставить описание шагов в feature файлах с их реализацией, необходимо задать glue. в glue указываются каталоги, в которых лежат классы с шагами:
    ```
    generateRunner {
    glue = ["ru.alfabank.steps", "ru.alfabank.tests.alfasteps", "steps", "akita.steps"]
    plugin = ["com.epam.reportportal.cucumber.ScenarioReporter"]
    tags = tag 
  }
    ```
* параметры по умолчанию для gradle задач указываются в **gradle.properties**
* Немного подробнее про **gradle.properties**:
  * **remoteUrl** - по-умолчанию указана ссылка на наш банковский selenoid, если необходимо запустить тесты локально - оставляем пустым
  * **browser** - браузер в котором будут запущены тесты
  * **browserVersion** - версия браузера
  * **height** и **width** - высота и ширина окна браузера
  * **maximized** - развернуть браузер на весь экран
  * **tag** - тег по которому будут запущены тесты
  * **env** - признак окружения на котором будут запущены тесты (dev/int)
  * **selenoidSessionName** - имя которое будет отображаться при запуске тестов в Selenoid
  * **abortedNetworkRequestsList** - список запросов (через запятую) которые будут заблокированы при старте браузера (требует devtoolsEnabled=true)
  * **devtoolsEnabled** - флаг включения девтулз браузера в тестах, нужен для использования шагов с моками
  * **closeBrowserAfterTest** - флаг определяющий будет браузер закрыт после каждого тесты или будет выполнена очистка кук
  * **deviceName** - имя девайса под которым будут запущены mobileWeb тесты (требует browser=mobile)
  * **mobileHeight** и **mobileWidth** - если имя девайса не передано будет использоваться высота и ширина указанные в gradle.properties 
  * **pixelRatio** - отношение разрешения экрана к количеству пикселей (можно оставить пустым)
  * **userAgent** - userAgent)))
* файл **settings.gradle** содержит только название проекта
* папка **src** содержит все то,  что может потребоваться для написания тестов: тела запросов, страницы, блоки,  сущности, конвертеры и классы шагов
* раздел  **src/test** предназначен у нас только для хранения наших feature-файлов

Важно! Плагин, используемый для запуска тестов завязан на путь до feature-файлов
 src/test/resources/features. Не рекомендуется его изменять.

### **Cписок шагов**
Шаги описаны в [confluence](http://confluence.moscow.alfaintra.net/ru.alfabank.pages/viewpage.action?pageId=209071294).

### **Правило написания feature файлов**
Правила написания описаны в [confluence](http://confluence.moscow.alfaintra.net/ru.alfabank.pages/viewpage.action?pageId=215157038).

### **Начало работы**

####  Создание страницы/блока
Страница - это та базовая часть отображаемой страницы, которая несет для вас определенную смысловую нагрузку.
Т.е. Всплывающие окна, формы отображающиеся при заполнении определенных  полей или по нажатию на кнопки - это отдельная страница или блок, что в принципе ничем не отличается
от страницы.

**Пример странички:**
```
@Slf4j
@Name("Страница входа")
public class LoginPage extends AkitaPage {

    @FindBy(css = "div.authorization__login-input input:first-child")
    @Name("Логин")
    private SelenideElement login;

    @FindBy(css = "div.input-password input:first-child")
    @Name("Пароль")
    private SelenideElement password;

    @FindBy(xpath = "//span[text()='Войти']/parent::button")
    @Name("Войти")
    private SelenideElement enterButton;
}
```
Также, можно получать List<SelenideElement> - по селектору находится список элементов. 


#### Инициализация страницы
Страница создается каждый раз, когда вызываются команды page(<Имя класса страницы>.class) или open(<URL страницы>,<Имя класса страницы>.class).
```
AccountsPage page = (AccountsPage) getCurrentPage();
akitaScenario.setCurrentPage(page.initialize().appeared());
```
В шаге `И страница "Название_страницы" загрузилась` это уже реализовано. 

Так создается страничка "Счета и карты", кроме того для страницы инициализируется карта ее элементов - это те поля, что помечены аннотацией @Name.
Кроме того осуществляется проверка того, что загружена требуемая страница.
Страница считается загруженной корректно, если за отведенное по умолчанию время были загружены основные ее элементы.
Основными элементами являются поля класа страницы с аннотацией @Name, но без аннотации @Optional.

Реализована возможность управления временем ожидания появления элемента на странице.
Чтобы установить  timeout, отличный от базового, нужно добавить в **application.properties**
строку  
```waitingAppearTimeout=150000```  


#### Доступ к элементам страницы   
```akitaScenario.getCurrentPage().getElement(elemName)```  
```akitaScenario.getCurrentPage().getElementsList(elemName)```  

 Данные строки позволяют по имени элемента найти его в карте элементов текущей страницы.


#### Инициализация страницы
```
AccountsPage page = (AccountsPage) getCurrentPage();
akitaScenario.setCurrentPage(page.initialize().appeared());
```

#### Переменные: запись и чтение
Фреймворк позволяет заполнить хранилище переменных, существующее в рамках одного сценария, значениями и читать эти значения при необходимости.  
Само хранилище представялет из себя экземляр HashMap<String, Object>.

**Сохранение переменной в хранилище**:  
```akitaScenario.setVar(variable, <значение переменной>);```

**Получение значения переменной из хранилища**:  
```akitaScenario.getVar(<имя переменной>)```

#### Конвертеры из Json формата в cущности
Полезно работать не с обычным ответом от реста, а с объектом (сущностью) или списком этих объектов.
Для этого может быть использован следующий подход:
* классы-заготовки, на примере такой сущности, как кредит.
* метод конвертации json в список сущностей

Структура класса должна соответствовать  response body конкретного REST-запроса. Например, так выглядит класс Кредит:

```
@Builder
@Data
@EqualsAndHashCode(callSuper=false)
public class Credit extends Entity{
    private String type;
    private BigDecimal limit;
    private String name;
    private NextPayment nextPayment;
    private MonthlyPayment monthlyPayment;
    private Account account;
    private String docNumber;
    private BigDecimal penalty;
    private BigDecimal fullRepaymentAmount;
    private BigDecimal minRepaymentAmount;
}
```

Теперь можно создать конвертер, который превращает ответ от REST запроса:
```
{
  "credits": [
    {
      "type": "ANNUITY",
      "limit": "46100000",
      "name": "Кредит наличными",
      "nextPayment": { ...
      }
      }]
}
```
в список кредитов:
```
 public List<Credit> getListOfCreditsFromResponse(String response){
        JsonArray creditsList = getJsonArrayFromString(response,"credits");
        List<Credit> credits = new Gson().fromJson(creditsList,
                new TypeToken<List<Credit>>() {
                }.getType());
        return credits;
 }

 public static JsonArray getJsonArrayFromString(String initialString, String nameOfArray) {
            Gson gson = new Gson();
            JsonElement element = gson.fromJson(initialString, JsonElement.class);
            JsonObject jsonObj = element.getAsJsonObject();
            return jsonObj.get(nameOfArray).getAsJsonArray();
 }
```

#### Управление настройками драйвера
Ниже указаны два метода Hook, которые выполняются до запуска сценария.
Эти методы позволяют задать тестовое окружение, очистить куки, определить где мы будем запускать тесты,
способ загрузки страниц, настройки размера экрана и неявные ожидания.
```
    @Before(order = 10)
    public void setScenario(Scenario scenario) {
        akitaScenario.setEnvironment(new AkitaEnvironment(scenario));
    }

    @Before(order = 20)
    public static void setEnvironmentToTest() {
        if (!Strings.isNullOrEmpty(System.getProperty(REMOTE_URL))) {
            log.info("Тесты запущены на удаленной машине: " + System.getProperty(REMOTE_URL));
        } else
            log.info("Тесты будут запущены локально");
    }
```

#### Отображение в отчете справочной информации
Для того, чтобы в отчете появился блок  Output с информацией, полезной для анализа отчета, можно воспользоваться следующим методом  
``` akitaScenario.write("Текущий URL = " + currentUrl + " \nОжидаемый URL = " + expectedUrl);```  

#### Скриншот при падении теста
Данная возможность реализована средствами cucumber hook для сценария
```
    @After(order = 20)
    public void takeScreenshot(Scenario scenario) {
        if (scenario.isFailed() && hasWebDriverStarted()) {
            AkitaScenario.sleep(1);
            final byte[] screenshot = ((TakesScreenshot) getWebDriver()).getScreenshotAs(BYTES);
            scenario.attach(screenshot, "image/png", scenario.getName());
        }
    }
```

#### Закрытие браузера
Текущая реализация предусматривает очистку всех кук,localstorage и cache браузера после каждого сценария.
```
    @After(order = 10)
    public void deleteAllCookies() {
        if (hasWebDriverStarted()) {
            manageBrowserSteps.deleteCookiesAndLocalStorageAndCase();
        }
    }
```

#### Работа с REST запросами
В тестовом фреймворке реализована возможность отправки REST запросов и сохранения ответа в переменную.
Поддерживаются следующие типы запросов: **GET**, **POST**, **PUT**, **DELETE**.
```
 И вызван "POST" c URL "{creditsApi}credits/{docNumber}/repay", headers и parameters из таблицы. Полученный ответ сохранен в переменную "repayInfo"
       | type   | name          | value           |
       | header | applicationId | test            |
       | header | customerId    | <userCus>       |
       | body   | repayment     | <fileForCreate> |
```
В таблице переменных поддерживаются типы: header, parameter, body
Для body-параметра сейчас поддерживается как работа с телом запроса, хранящимся в папке restbodies, так и с указанием текста body в самом шаге в соответвующей ячейке

**Пример названия файла**: bodyForCreateRequestRepay.json

Важно помнить, что мы стараемся придерживаться BDD подхода и по возможности избегать использование технических шагов (как отправка REST запроса и сохранение ответа в переменную).
А сделать это просто - требуется лишь создать новый понятный шаг, который будет содержать базовый шаг отправки запроса.

Пример (основано на проекте "Кредиты"):  
**Было:**  
```
И вызван "GET" c URL "{creditsApi}credits", headers и parameters из таблицы. Полученный ответ сохранен в переменную "creditsInfo"  
       | type   | name          | value           |
       | header | applicationId | test            |
       | header | customerId    | <userCus>       |
Тогда сформирован список кредитов из данных переменной "creditsInfo"
```

**Можно сделать так:**  
Тогда сформирован список кредитов
```
@И("^сформирован список кредитов$")
    public void saveCredits() throws Exception {
        String apiUrl = loadProperty("creditsApi");
        StringBuilder urlBuilder = new StringBuilder();
        urlBuilder.append(apiUrl);
        urlBuilder.append("credits");
        Random random = new Random();
        String nameOfVar = "creditInfo" + random.nextInt(1000);
        List<RequestParam> params = new ArrayList<>();
        params.add(getApplicationId());
        params.add(getCustomerId());
        akitaScenario.write("api Url: " + urlBuilder.toString() + "\nparameters: " + params);
        defaultApiSteps.sendRequest("GET", urlBuilder.toString(), nameOfVar, params);
        accountsSteps.saveCreditsInVar(nameOfVar);
    }
```


## **5. Запуск тестов**
Скачанный проект с тестами нужно открыть как gradle-проект, далее можно запускать тесты одним
из удобных способов:
* gradle задачи:  **Clean**, **Test**
* контекстное меню для конкретного feature-файла, где следует не забывать про установку VM Properties (`-Dbrowser=chrome`, к примеру)
* из терминала:
```
> gradlew clean test -i
> gradlew clean generateCucumberReport --debug
> gradlew clean test -Dbrowser=chrome
> gradlew clean test -Ptag=@smoke [запустть все тесты с тегом @smoke]
> gradlew clean test -Ptag=~@smoke [запустить все тесты без тега @smoke]
```
Для проектов предусмотрен параллельный запуск всех feature-файлов,
запуск тестов на удаленной машине, смена бразера, глобальных настроек,
запуск тестов согласно выставленным на сценариях тегам. Дока в [confluence](http://confluence.moscow.alfaintra.net/ru.alfabank.pages/viewpage.action?pageId=133668400).

## **6. Тестирование верстки с Galen Framework**
В проектах можно настроить автоматизированое тестирование адаптивной верстки страницы. Подробная иструкция в [confluence](http://confluence.moscow.alfaintra.net/ru.alfabank.pages/viewpage.action?pageId=202412038).

## **7. Отчет о тестировании**
#### AllureReport
```
./gradlew allureReport
```
отчет будет лежать в директории `build/reports/allure-report/`. Можно открыть `index.html` в любом браузере.
*После выполнения ./gradlew clean отчет стирается*

## **8. Полезные ссылки**
[cucumber](https://docs.cucumber.io/)    
[gradle](https://docs.gradle.org/current/userguide/userguide.html)  
[hooks](http://toolsqa.com/selenium-cucumber-framework/how-to-use-hooks-in-selenium-cucumber-framework/)  
[git](https://githowto.com/ru)   
[pageObject](https://kreisfahrer.gitbooks.io/selenium-webdriver/content/page_object_pattern_arhitektura_testovogo_proekta/ispolzovanie_patterna_page_object.html)    
[cucumber+java](https://habr.com/post/332754/)  
[xpath selectors](https://www.w3schools.com/xml/xpath_intro.asp) 
[css selectors](https://www.w3schools.com/cssref/css_selectors.asp)   
[BDD в розовом цвете](https://www.youtube.com/watch?v=_8AE42DBVyg)  
[BDD — рабочий метод или TDD в модной обертке?](https://habr.com/company/jugru/blog/329468/)  

