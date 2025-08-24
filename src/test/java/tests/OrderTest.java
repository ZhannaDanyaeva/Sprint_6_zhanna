package tests;

import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.yandex.praktikum.pageobjects.MainPage;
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


    @RegisterExtension
    private DriverExtension extension = new DriverExtension();

    @ParameterizedTest
    @CsvSource({
            "Иван, Иванов, Москва, Сокольники, 89999999999, 01.12.2025, Позвонить заранее, top",
            "Анна, Смирнова, Санкт-Петербург, Чернышевская, 89112223344, 02.12.2025, Без комментариев, bottom"
    })

    public void testOrderScooter
            (String name, String surname, String address, String metro, String phone, String date, String comment)
                    {

        WebDriver driver = extension.getDriver();


        MainPage mainPage = new MainPage(driver);
        OrderPage orderPage = new OrderPage(driver);
        mainPage.openMainPage();
        orderPage.clickTopOrderButton();
        orderPage.closeCookieBannerIfPresent();


                        orderPage.fillFirstStep(name, surname, address, metro, phone);
                        orderPage.fillSecondStep(date, comment);
                        orderPage.successOrder();
                        orderPage.checkStatusOrder();
                        orderPage.checkRedirectToTrackingPage();

    }
}
