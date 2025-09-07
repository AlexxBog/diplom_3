import io.qameta.allure.junit4.DisplayName;
import main.setup.SetUp;
import main.page.MainPage;
import org.junit.Rule;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class SwitchConstructorTest {

    @Rule
    public SetUp setUp = new SetUp();

    @Test
    @DisplayName("Navigation to bread products section in order constructor")
    public void switchToBunsTest() {
        MainPage mainPage = new MainPage(setUp.getWebDriver());
        mainPage.clickSauceButton();
        mainPage.clickBunsButton();
        assertEquals("Булки",mainPage.getActiveTabName());
    }

    @Test
    @DisplayName("Navigation to condiments section in order assembly interface")
    public void switchToSauceTest() {
        MainPage mainPage = new MainPage(setUp.getWebDriver());
        mainPage.clickSauceButton();
        assertEquals("Соусы",mainPage.getActiveTabName());
    }

    @Test
    @DisplayName("Navigation to additional ingredients section in construction module")
    public void switchToFillingsTest() {
        MainPage mainPage = new MainPage(setUp.getWebDriver());
        mainPage.clickFillingButton();
        assertEquals("Начинки",mainPage.getActiveTabName());
    }


}
