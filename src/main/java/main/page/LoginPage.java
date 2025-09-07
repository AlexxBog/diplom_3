package main.page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    public LoginPage (WebDriver driver) {
        this.driver = driver;
    }

    private By registerButton = By.xpath(".//a[text() = 'Зарегистрироваться']");

    private By recoverButton = By.xpath(".//a[text() = 'Восстановить пароль']");

    private By loginButton = By.xpath(".//button[text() = 'Войти']");

    private By emailField = By.xpath(".//label[text()='Email']/../..//input[@name = 'name']");

    private By passwordField = By.xpath(".//input[@name = 'Пароль']");

    @Step ("Execute authentication process")
    public void executeAuthentication() {
        driver.findElement(loginButton).click();
    }

    @Step("Navigate to account registration section")
    public void navigateToRegistration() {
        driver.findElement(registerButton).click();
    }

    @Step("Verify authentication screen availability")
    public Boolean verifyAuthenticationScreen() {
        return driver.findElement(loginButton).isDisplayed();
    }

    @Step("Provide user email credentials")
    public void provideEmailCredentials(String text) {
        driver.findElement(emailField).sendKeys(text);
    }

    @Step("Provide user password credentials")
    public void providePasswordCredentials(String text) {
        driver.findElement(passwordField).sendKeys(text);
    }

    @Step ("Access password recovery functionality")
    public void accessPasswordRecovery() {
        driver.findElement(recoverButton).click();
    }
}
