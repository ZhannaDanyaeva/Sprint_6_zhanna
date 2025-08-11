package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccordionTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void initDriver() {
        String browser = System.getProperty("browser", "chrome");
        if (browser.equalsIgnoreCase("firefox")) {
            setUpFirefox();
        } else {
            setUpChrome();
        }
    }

    public void setUpChrome() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void setUpFirefox() {
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testAccordionOpensCorrectAnswer() {
        driver.get("https://qa-scooter.praktikum-services.ru/");

        closeCookieBannerIfPresent();

        WebElement accordionButton = driver.findElement(By.id("accordion__heading-0"));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", accordionButton);

        try {
            accordionButton.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", accordionButton);
        }

        WebElement panel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("accordion__panel-0")));
        String actualText = panel.getText().trim();
        String expectedText = "Сутки — 400 рублей. Оплата курьеру — наличными или картой.";

        Assertions.assertEquals(expectedText, actualText, "Тексты не совпадают для accordion__panel-0");
    }

    private void closeCookieBannerIfPresent() {
        try {
            WebElement cookieBanner = driver.findElement(By.className("App_CookieConsent__1yUIN"));
            WebElement acceptButton = cookieBanner.findElement(By.tagName("button"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", acceptButton);
        } catch (NoSuchElementException | ElementClickInterceptedException ignored) {
        }
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
