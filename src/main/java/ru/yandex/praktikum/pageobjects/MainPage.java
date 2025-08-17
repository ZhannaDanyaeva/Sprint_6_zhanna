//package ru.yandex.praktikum.pageobjects;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//
//public class MainPage {
//    private final WebDriver driver;
//
//    public MainPage (WebDriver driver) {
//        this.driver = driver;
//    }
//
//    public By pageTitle = By.className("Home_Header__iJKdX");
//
//    private final By topOrderButton = By.xpath("//button[text()='Заказать' and ancestor::div[contains(@class, 'Header')]]");
//
//    private final By bottomOrderButton = By.xpath("//button[text()='Заказать' and ancestor::div[contains(@class, 'Home_FinishButton')]]");
//
//    private final By accordionItems = By.className("accordion__panel");
//    private final By accordionAnswers = By.className("AccordionItemPanel");
//
//    public void clickTopOrderButton() {
//        driver.findElement(topOrderButton).click();
//    }
//
//    public void clickBottomOrderButton() {
//        driver.findElement(bottomOrderButton).click();
//    }
//
//    public void clickQuestionByIndex(int index) {
//        driver.findElements(accordionItems).get(index).click();
//    }
//
//    public String getAnswerTextByIndex(int index) {
//        return driver.findElements(accordionAnswers).get(index).getText();
//    }
//}
