package tests;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccordionTest {

    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        WebDriver driver = new ChromeDriver(options);

        try {
            driver.get("https://qa-scooter.praktikum-services.ru/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement firstAccordion = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("accordion__heading-0")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", firstAccordion);
            firstAccordion.click();

            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("accordion__panel-0")));

            String actualText = element.getText().trim();

            String expectedText = "Сутки — 400 рублей. Оплата курьеру — наличными или картой.";

            Assertions.assertEquals(expectedText, actualText, "Тексты не совпадают!");

        } finally {
            driver.quit();
        }
    }
}
