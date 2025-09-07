import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import main.page.*;
import main.setup.SetUp;
import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import main.client.Client;
import main.client.ClientAPI;
import main.client.ClientRandomizer;

import static org.junit.Assert.assertTrue;

public class LoginTest {

    @Rule
    public SetUp setUp = new SetUp();

    ClientAPI clientAPI = new ClientAPI();
    Client client = ClientRandomizer.generateRandomClient();


    @Before
    public void createUser(){
        clientAPI.executeAccountRegistration(client);
    }

    @Test
    @DisplayName("Authentication through primary entry point on dashboard")
    @Description("Verification of user authentication via main access button on homepage interface")
    public void loginUserByLoginButtonTest() {
        MainPage mainPage = new MainPage(setUp.getWebDriver());
        LoginPage loginPage = new LoginPage(setUp.getWebDriver());
        AccountPage accountPage = new AccountPage(setUp.getWebDriver());
        mainPage.clickLoginButton();
        loginPage.provideEmailCredentials(client.getEmail());
        loginPage.providePasswordCredentials(client.getPassword());
        loginPage.executeAuthentication();
        assertTrue(accountPage.verifyOrderSubmissionButton());
    }

    @Test
    @DisplayName("Authentication via profile navigation access")
    @Description("Verification of user authentication through profile section navigation element on main interface")
    public void loginUserByPersonalAccountButtonTest() {
        MainPage mainPage = new MainPage(setUp.getWebDriver());
        LoginPage loginPage = new LoginPage(setUp.getWebDriver());
        AccountPage accountPage = new AccountPage(setUp.getWebDriver());
        mainPage.accessClientProfile();
        loginPage.provideEmailCredentials(client.getEmail());
        loginPage.providePasswordCredentials(client.getPassword());
        loginPage.executeAuthentication();
        assertTrue(accountPage.verifyOrderSubmissionButton());
    }

    @Test
    @DisplayName("Authentication via registration form access point")
    @Description("Verification of user authentication through login gateway within registration interface")
    public void loginUserByButtonOnRegistrationFormTest() {
        MainPage mainPage = new MainPage(setUp.getWebDriver());
        LoginPage loginPage = new LoginPage(setUp.getWebDriver());
        AccountPage accountPage = new AccountPage(setUp.getWebDriver());
        RegisterPage registerPage = new RegisterPage(setUp.getWebDriver());
        mainPage.clickLoginButton();
        loginPage.navigateToRegistration();
        registerPage.clickLoginButton();
        loginPage.provideEmailCredentials(client.getEmail());
        loginPage.providePasswordCredentials(client.getPassword());
        loginPage.executeAuthentication();
        assertTrue(accountPage.verifyOrderSubmissionButton());
    }

    @Test
    @DisplayName("Authentication via password recovery interface gateway")
    @Description("Verification of user authentication through login access point within password restoration form")
    public void loginUserByButtonOnRecoverPasswordFormTest() {
        MainPage mainPage = new MainPage(setUp.getWebDriver());
        LoginPage loginPage = new LoginPage(setUp.getWebDriver());
        AccountPage accountPage = new AccountPage(setUp.getWebDriver());
        PasswordPage passwordPage = new PasswordPage(setUp.getWebDriver());
        mainPage.clickLoginButton();
        loginPage.accessPasswordRecovery();
        passwordPage.clickLoginButton();
        loginPage.provideEmailCredentials(client.getEmail());
        loginPage.providePasswordCredentials(client.getPassword());
        loginPage.executeAuthentication();
        assertTrue(accountPage.verifyOrderSubmissionButton());
    }

    @After
    public void deleteUser() {
        try {
            clientAPI.executeAccountRemoval(client);
        } catch (Exception e) {
            System.out.println("Ошибка при удалении пользователя: " + e.getMessage());
        }
    }
}
