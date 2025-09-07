import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import main.setup.SetUp;
import main.page.LoginPage;
import main.page.MainPage;
import main.page.RegisterPage;
import org.junit.After;
import org.junit.Rule;
import org.junit.Test;
import main.client.Client;
import main.client.ClientAPI;
import main.client.ClientRandomizer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class RegistrationTest {

    private final static String wrongPasswordMessage = "Некорректный пароль";

    @Rule
    public SetUp setUp = new SetUp();

    ClientAPI clientAPI = new ClientAPI();
    Client client = ClientRandomizer.generateRandomClient();
    Client clientIncorrectPassword = ClientRandomizer.generateClientWithInvalidCredentials();

    @Test
    @DisplayName("Successful account registration process")
    @Description("Verification of successful account registration with valid credentials")
    public void registerUserSuccessfulTest() {
        MainPage mainPage = new MainPage(setUp.getWebDriver());
        LoginPage loginPage = new LoginPage(setUp.getWebDriver());
        RegisterPage registerPage = new RegisterPage(setUp.getWebDriver());
        mainPage.clickLoginButton();
        loginPage.navigateToRegistration();
        registerPage.fillEmail(client.getEmail());
        registerPage.fillName(client.getName());
        registerPage.fillPassword(client.getPassword());
        registerPage.clickRegisterButton();
        assertTrue(loginPage.verifyAuthenticationScreen());
    }

    @Test
    @DisplayName("Account registration failure scenario")
    @Description("Verification of error display during registration with invalid credentials")
    public void registerUserUnsuccessfulTest() {
        MainPage mainPage = new MainPage(setUp.getWebDriver());
        LoginPage loginPage = new LoginPage(setUp.getWebDriver());
        RegisterPage registerPage = new RegisterPage(setUp.getWebDriver());
        mainPage.clickLoginButton();
        loginPage.navigateToRegistration();
        registerPage.fillEmail(clientIncorrectPassword.getEmail());
        registerPage.fillName(clientIncorrectPassword.getName());
        registerPage.fillPassword(clientIncorrectPassword.getPassword());
        registerPage.clickRegisterButton();
        String errorMessageActual = registerPage.getErrorText();
        assertEquals(wrongPasswordMessage, errorMessageActual);
    }

    @After
    public void deleteUser() {
        try {
            clientAPI.executeAccountRemoval(client);
            clientAPI.executeAccountRemoval(clientIncorrectPassword);
        } catch (Exception e) {
            System.out.println("Ошибка при удалении пользователя: " + e.getMessage());
        }
    }
}
