package main.page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage {

    private WebDriver driver;

    public AccountPage(WebDriver driver) {
        this.driver = driver;
    }

    private By orderButton = By.xpath(".//button[text() = 'Оформить заказ']");

    private By clientProfileButton = By.xpath(".//p[text() = 'Личный Кабинет']");

    private By profileButton = By.xpath(".//a[text() = 'Профиль']");

    private By logoutButton = By.xpath(".//button[text() = 'Выход']");

    @Step("Verify order submission button visibility")
    public Boolean verifyOrderSubmissionButton() {
        return driver.findElement(orderButton).isDisplayed();
    }

    @Step("Navigate to user profile section")
    public void navigateToUserProfile() {
        driver.findElement(clientProfileButton).click();
    }

    @Step("Verify profile details tab availability")
    public Boolean verifyProfileDetailsTab() {
        return driver.findElement(profileButton).isDisplayed();
    }

    @Step("Terminate user session")
    public void clickLogoutButton() {
        driver.findElement(logoutButton).click();
    }
}
