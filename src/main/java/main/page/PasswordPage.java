package main.page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PasswordPage {

    private WebDriver driver;

    public PasswordPage(WebDriver driver) {
        this.driver = driver;
    }

    private By loginButton = By.xpath(".//a[text()='Войти']");

    @Step("Navigate to authentication from registration section")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

}
