package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.yandex.praktikum.pageobjects.MainPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AccordionTest {

    private DriverFactory factory = new DriverFactory();

    private WebDriverWait wait;


    @RegisterExtension
    private DriverExtension extension = new DriverExtension();

    @Test
    public void testAccordionOpensCorrectAnswer() {

        WebDriver driver = extension.getDriver();
        var mainPage = new MainPage(driver);
        mainPage.openMainPage();

        mainPage.closeCookieBannerIfPresent();

        mainPage.findAccordionButton();

        mainPage.choseAccordionElement();

        mainPage.checkTexts();

        mainPage.closeCookieBannerIfPresent();

    }
}