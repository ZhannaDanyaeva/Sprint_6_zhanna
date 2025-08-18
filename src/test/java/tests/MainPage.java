package tests;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainPage {
    private final WebDriver driver;
    protected final By goButton = By.cssSelector(".Header_Button__28dPO");
    protected final By orderIdInput = By.cssSelector(".Input_Input__1iN_Z");
    protected final By orderStatus = By.className("Header_Link__1TAG7");
    protected final By cookieBanner = By.className("App_CookieConsent__1yUIN");
    protected final By accordionButton = By.id("accordion__heading-0");
    protected final By panel = By.id("accordion__panel-0");
    protected final By questionOrder = By.xpath("//*[text()='Хотите оформить заказ?']");
    protected final By topOrderButton = By.cssSelector(".Header_Nav__AGCXC .Button_Button__ra12g");
    protected final By bottomOrderButton = By.cssSelector(".Home_FinishButton__1_cWm .Button_Button__ra12g.Button_Middle__1CSJM");


    private final By nameInput = By.xpath("//input[@placeholder='* Имя']");
    private final By surnameInput = By.xpath("//input[@placeholder='* Фамилия']");
    private final By addressInput = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroInput = By.xpath("//input[contains(@class, 'select-search__input') and @placeholder='* Станция метро']");
    private final By phoneInput = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By nextButton = By.xpath("//button[contains(@class, 'Button_Button__ra12g') and contains(@class, 'Button_Middle__1CSJM')]");


    private final By dateInput = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private final By rentalPeriodDropdown = By.className("Dropdown-placeholder");
    private final By rentalOption = By.xpath("//div[contains(@class,'Dropdown-option') and text()='сутки']");
    private final By scooterColorCheckbox = By.id("black");
    private final By commentInput = By.xpath("//input[@placeholder='Комментарий для курьера']");
    private final By orderButton = By.xpath("//button[contains(@class,'Button_Button__ra12g') and contains(@class,'Button_Middle__1CSJM') and text()='Заказать']");
    private final By confirmButton = By.xpath("//*[text()='Да']");



    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openMainPage () {
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }

    public void clickOnOrderStatus () {
        driver.findElement(orderStatus).click();
    }

    public void typeOrderId (String orderId) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(orderIdInput));
        driver.findElement(orderIdInput).sendKeys(orderId);
    }

    public StatusPage clickOnGoButton () {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(goButton));
        driver.findElement(goButton).click();
        return new StatusPage(driver);
    }

    public void closeCookieBannerIfPresent() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement cookieBanner = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("App_CookieConsent__1yUIN")));

            WebElement closeButton = driver.findElement(By.className("App_CookieButton__3cvqF"));
            closeButton.click();
        } catch (TimeoutException ignored) {
        }
    }


    public void findAccordionButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(accordionButton));
        driver.findElement(accordionButton).isDisplayed();

    }

    public void choseAccordionElement() {
        driver.findElement(accordionButton).click();
    }

    public void checkTexts() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(panel));
        String actualText = driver.findElement(panel).getText().trim();
        String expectedText = "Сутки — 400 рублей. Оплата курьеру — наличными или картой.";

        Assertions.assertEquals(expectedText, actualText, "Тексты не совпадают для accordion__panel-0");
    }

    public void clickTopOrderButton() {
        driver.findElement(topOrderButton).click();
    }

    public void clickBottomOrderButton() {
        driver.findElement(bottomOrderButton).click();
    }


    public void answerQuestionOrder() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(questionOrder));
        driver.findElement(bottomOrderButton).isDisplayed();

    }

    public void confirmOrder() {
        By confirmYesBtn = By.xpath("//button[text()='Да']");
        driver.findElement(confirmYesBtn).click();
    }

    public void successOrder() {
        By successOrder = By.className("Order_Modal__YZ-d3");
        driver.findElement(successOrder).isDisplayed();

    }



    // Открывает аккордеон по индексу
    public void openAccordionByIndex(int index) {
        By question = By.id("accordion__heading-" + index);
        driver.findElement(question).click();
    }

    // Проверяет текст по индексу
    public void checkAccordionTextByIndex(int index, String expectedText) {
        By answer = By.id("accordion__panel-" + index);
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(answer));
        String actualText = driver.findElement(answer).getText().trim();
        Assertions.assertEquals(expectedText, actualText, "Тексты не совпадают для элемента #" + index);
    }

    public void fillFirstStep(String name, String surname, String address, String metro, String phone) {
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(surnameInput).sendKeys(surname);
        driver.findElement(addressInput).sendKeys(address);
        driver.findElement(metroInput).click();

        WebElement element = driver.findElement(By.cssSelector("li.select-search__row[data-value='1']"));
        element.click();

        driver.findElement(phoneInput).sendKeys(phone);
        driver.findElement(nextButton).click();
    }

    public void fillSecondStep(String date, String comment) {

        driver.findElement(dateInput).sendKeys(date);

        WebElement day30 = driver.findElement(By.xpath(
                "//div[contains(@class, 'react-datepicker__day') and text()='30']"
        ));
        day30.click();

        driver.findElement(rentalPeriodDropdown).click();
        driver.findElement(rentalOption).click();
        driver.findElement(scooterColorCheckbox).click();
        driver.findElement(commentInput).sendKeys(comment);
        closeCookieBannerIfPresent();
        driver.findElement(orderButton).click();
        driver.findElement(confirmButton).click();
    }
}

