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

public class LogoutTest {

    @Rule
    public SetUp setUp = new SetUp();

    ClientAPI clientAPI = new ClientAPI();
    Client client = ClientRandomizer.generateRandomClient();

    @Before
    public void createUser(){
        clientAPI.executeAccountRegistration(client);
    }

    @Test
    @DisplayName("Session termination via profile management interface")
    @Description("Verification of user logout process through session termination control in personal account section")
    public void logoutTest() {
        MainPage mainPage = new MainPage(setUp.getWebDriver());
        LoginPage loginPage = new LoginPage(setUp.getWebDriver());
        AccountPage accountPage = new AccountPage(setUp.getWebDriver());
        mainPage.clickLoginButton();
        loginPage.provideEmailCredentials(client.getEmail());
        loginPage.providePasswordCredentials(client.getPassword());
        loginPage.executeAuthentication();
        accountPage.navigateToUserProfile();
        accountPage.clickLogoutButton();
        assertTrue(loginPage.verifyAuthenticationScreen());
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
