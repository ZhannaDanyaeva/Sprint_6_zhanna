package ru.yandex.praktikum.pageobjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrderPage {
    private final WebDriver driver;

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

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
    private final By orderButton = By.xpath("//button[text()='Заказать']");
    private final By confirmButton = By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM");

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
        driver.findElement(orderButton).click();
        driver.findElement(confirmButton).click();
    }
}