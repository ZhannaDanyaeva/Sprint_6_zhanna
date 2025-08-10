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

            // Массив индексов всех аккордеонов
            String[] accordionHeadings = {
                    "accordion__heading-0", "accordion__heading-1", "accordion__heading-2",
                    "accordion__heading-3", "accordion__heading-4", "accordion__heading-5",
                    "accordion__heading-6", "accordion__heading-7"
            };

            // Ожидаем и проверяем каждый элемент аккордеона
            for (String headingId : accordionHeadings) {
                // Находим элемент аккордеона и прокручиваем до него
                WebElement accordion = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(headingId)));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", accordion);

                // Кликаем по элементу аккордеона
                accordion.click();

                // Ожидаем появления текста в раскрытом элементе
                WebElement panel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(headingId.replace("heading", "panel"))));

                // Получаем текст
                String actualText = panel.getText().trim();

                // Ожидаем, что будет подходящий текст для каждого аккордеона (можно задать разные ожидания для каждого)
                String expectedText = getExpectedTextForAccordion(headingId);

                // Проверяем, совпадают ли тексты
                Assertions.assertEquals(expectedText, actualText, "Тексты не совпадают для " + headingId);
            }

        } finally {
            driver.quit();
        }
    }

    // Метод для получения ожидаемого текста в зависимости от ID аккордеона
    private static String getExpectedTextForAccordion(String headingId) {
        switch (headingId) {
            case "accordion__heading-0":
                return "Сутки — 400 рублей. Оплата курьеру — наличными или картой.";
            case "accordion__heading-1":
                return "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.";
            case "accordion__heading-2":
                return "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.";
            case "accordion__heading-3":
                return "Только начиная с завтрашнего дня. Но скоро станем расторопнее.";
            case "accordion__heading-4":
                return "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.";
            case "accordion__heading-5":
                return "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.";
            case "accordion__heading-6":
                return "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.";
            case "accordion__heading-7":
                return "Да, обязательно. Всем самокатов! И Москве, и Московской области.";
            default:
                return "Неизвестный текст.";
        }
    }
}
