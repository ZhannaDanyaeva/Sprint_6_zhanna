package ru.yandex.praktikum.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConfirmationModal {
    private final WebDriver driver;

    public ConfirmationModal(WebDriver driver) {
        this.driver = driver;
    }

    private final By successModal = By.className("Order_ModalHeader__3FDaJ");

    public boolean isOrderConfirmed() {
        return driver.findElement(successModal).isDisplayed();
    }
}
