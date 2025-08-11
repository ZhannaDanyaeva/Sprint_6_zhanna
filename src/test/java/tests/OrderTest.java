package tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.yandex.praktikum.pageobjects.*;
import utils.WebDriverFactory;

import java.time.Duration;

public class OrderTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private MainPage mainPage;
    private OrderPage orderPage;
    private ConfirmationModal confirmationModal;

    @BeforeEach
    public void setup() {
        String browser = System.getProperty("browser", "chrome");
        driver = WebDriverFactory.getDriver(browser);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://qa-scooter.praktikum-services.ru/");

        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
        confirmationModal = new ConfirmationModal(driver);

        // 💡 Закрываем баннер с cookies, если он есть
        dismissCookieBannerIfPresent();
    }

    @ParameterizedTest
    @CsvSource({
            "Иван, Иванов, Москва, Сокольники, 89999999999, 01.12.2025, Позвонить заранее, top",
            "Анна, Смирнова, Санкт-Петербург, Чернышевская, 89112223344, 02.12.2025, Без комментариев, bottom"
    })
    public void testOrderScooter(String name, String surname, String address, String metro, String phone, String date, String comment, String buttonPosition) {

        if (buttonPosition.equals("top")) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickBottomOrderButton();
        }

        orderPage.fillFirstStep(name, surname, address, metro, phone);
        orderPage.fillSecondStep(date, comment);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Хотите оформить заказ?']")));

        WebElement confirmYesBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[text()='Да']")
        ));
        confirmYesBtn.click();

        Assertions.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(@class, 'Order_ModalHeader') and contains(text(), 'Заказ оформлен')]")
                )).isDisplayed(),
                "Окно подтверждения об успешном заказе не отображается"
        );
    }

    @AfterEach
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
    private void dismissCookieBannerIfPresent() {
        try {
            WebElement cookieBanner = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.className("App_CookieConsent__1yUIN")));
            WebElement acceptBtn = cookieBanner.findElement(By.tagName("button"));
            acceptBtn.click();
            wait.until(ExpectedConditions.invisibilityOf(cookieBanner));
        } catch (Exception ignored) {
            System.out.println("Cookie banner not present");
        }
    }

}
