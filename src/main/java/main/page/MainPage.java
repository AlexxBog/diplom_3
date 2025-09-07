package main.page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage {
    private final WebDriver driver;
    private final By loginButton = By.xpath(".//button[text() = 'Войти в аккаунт']");
    private final By personalAccountButton = By.xpath(".//p[text() = 'Личный Кабинет']");
    private final By constructorButton = By.xpath(".//p[text() = 'Конструктор']");
    private final By logo = By.xpath(".//div[contains(@class, 'logo')]");
    private final By activeTab = By.xpath(".//div[contains(@class, 'tab_type_current')]");
    private final By bunsButton = By.xpath(".//span[text()='Булки']/..");
    private final By sauceButton = By.xpath(".//span[text()='Соусы']/..");
    private final By fillingButton = By.xpath(".//span[text()='Начинки']/..");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Initiate authentication process from dashboard")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    @Step("Navigate to application constructor section")
    public void navigateToConstructor() {
        driver.findElement(constructorButton).click();
    }

    @Step("Access user profile from dashboard")
    public void accessClientProfile() {
        driver.findElement(personalAccountButton).click();
    }

    @Step("Return to application homepage via logo")
    public void returnToHomepage() {
        driver.findElement(logo).click();
    }

    @Step("Select bread products category")
    public void clickBunsButton() {
        driver.findElement(bunsButton).click();
    }

    @Step("Select sauces")
    public void clickSauceButton() {
        driver.findElement(sauceButton).click();
    }

    @Step("Select additional toppings category")
    public void clickFillingButton() {
        driver.findElement(fillingButton).click();
    }

    @Step("Retrieve currently active category name")
    public String getActiveTabName() {
        return driver.findElement(activeTab).getText();
    }
}