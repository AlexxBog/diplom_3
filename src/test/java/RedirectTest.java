import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import main.setup.SetUp;
import main.page.LoginPage;
import main.page.MainPage;
import main.page.AccountPage;
import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import main.client.Client;
import main.client.ClientAPI;
import main.client.ClientRandomizer;

import static org.junit.Assert.assertTrue;

public class RedirectTest {

    @Rule
    public SetUp setUp = new SetUp();

    ClientAPI clientAPI = new ClientAPI();
    Client client = ClientRandomizer.generateRandomClient();

    @Before
    public void createUser(){
        clientAPI.executeAccountRegistration(client);
    }

    @Test
    @DisplayName("Navigation to profile section via user account access")
    @Description("Verification of redirection to user profile through account management navigation")
    public void redirectToUserProfileTest() {
        MainPage mainPage = new MainPage(setUp.getWebDriver());
        LoginPage loginPage = new LoginPage(setUp.getWebDriver());
        AccountPage accountPage = new AccountPage(setUp.getWebDriver());
        mainPage.clickLoginButton();
        loginPage.provideEmailCredentials(client.getEmail());
        loginPage.providePasswordCredentials(client.getPassword());
        loginPage.executeAuthentication();
        accountPage.navigateToUserProfile();
        assertTrue(accountPage.verifyProfileDetailsTab());
    }

    @Test
    @DisplayName("Navigation to application constructor via interface control")
    @Description("Verification of redirection to order constructor from user profile section")
    public void redirectToConstructorTest() {
        MainPage mainPage = new MainPage(setUp.getWebDriver());
        LoginPage loginPage = new LoginPage(setUp.getWebDriver());
        AccountPage accountPage = new AccountPage(setUp.getWebDriver());
        mainPage.clickLoginButton();
        loginPage.provideEmailCredentials(client.getEmail());
        loginPage.providePasswordCredentials(client.getPassword());
        loginPage.executeAuthentication();
        accountPage.navigateToUserProfile();
        mainPage.navigateToConstructor();
        assertTrue(accountPage.verifyOrderSubmissionButton());
    }

    @Test
    @DisplayName("Navigation to homepage via brand identity element")
    @Description("Verification of redirection to main interface through brand logo interaction")
    public void redirectToLogoTest() {
        MainPage mainPage = new MainPage(setUp.getWebDriver());
        LoginPage loginPage = new LoginPage(setUp.getWebDriver());
        AccountPage accountPage = new AccountPage(setUp.getWebDriver());
        mainPage.clickLoginButton();
        loginPage.provideEmailCredentials(client.getEmail());
        loginPage.providePasswordCredentials(client.getPassword());
        loginPage.executeAuthentication();
        accountPage.navigateToUserProfile();
        mainPage.returnToHomepage();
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
