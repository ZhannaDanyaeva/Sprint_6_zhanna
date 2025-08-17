package tests;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SampleWebTest {
    @RegisterExtension
    private DriverExtension extension = new DriverExtension();

    @Test
    public void openMainPage() throws Exception {
        WebDriver driver = extension.getDriver();

        var mainPage = new MainPage(driver);
        mainPage.openMainPage();
        mainPage.clickOnOrderStatus();

        String invalidId = "a223";
        mainPage.typeOrderId(invalidId);

        StatusPage statusPage = mainPage.clickOnGoButton();
        statusPage.checkNotFoundMessage();

    }

}


