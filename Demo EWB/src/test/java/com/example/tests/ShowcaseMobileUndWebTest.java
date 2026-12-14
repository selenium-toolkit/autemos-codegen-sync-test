// @autemos workflow=411 generator=2
package com.example.tests;

import io.appium.java_client.MobileElement;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.net.URL;
import static org.junit.jupiter.api.Assertions.*;
import com.example.tests.pages.LoginPage;
import com.example.tests.pages.HomePage;
import com.example.tests.pages.PaymentPage;
import com.example.tests.pages.CountryListPage;
import com.example.tests.pages.PaymentConfirmationDialog;
import com.example.tests.pages.DashboardPage;

public class ShowcaseMobileUndWebTest {

    private AppiumDriver<MobileElement> driver;

    @BeforeEach
    public void setUp() throws Exception {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability("deviceName", "emulator-5554");
        caps.setCapability("app", "/path/to/app.apk");
        driver = new AndroidDriver<>(new URL("http://localhost:4723/wd/hub"), caps);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testShowcaseMobileUndWeb() throws Exception {
        // @autemos node=trigger-1 type=webhookTrigger
        // webhookTrigger: Ausloeser – der Test startet ueber JUnit
        // @autemos end
        // @autemos node=node-1 type=openBrowser
        // Browser setup (handled by test framework)
        // @autemos end
        // @autemos node=node-4 type=type
        LoginPage loginPage = new LoginPage(driver);
        loginPage.typeUsernameField("company");
        // @autemos end
        // @autemos node=node-5 type=type
        loginPage.typePasswordField("company");
        // @autemos end
        // @autemos node=node-6 type=click
        loginPage.clickLoginButton();
        // @autemos end
        // @autemos node=node-7 type=click
        HomePage homePage = new HomePage(driver);
        homePage.clickMakePaymentButton();
        // @autemos end
        // @autemos node=node-8 type=type
        PaymentPage paymentPage = new PaymentPage(driver);
        paymentPage.typePhoneField("+41791234567");
        // @autemos end
        // @autemos node=node-9 type=type
        paymentPage.typeNameField("John");
        // @autemos end
        // @autemos node=node-10 type=type
        paymentPage.typeAmountField("100");
        // @autemos end
        // @autemos node=node-11 type=click
        paymentPage.clickCountrySelectButton();
        // @autemos end
        // @autemos node=node-12 type=click
        CountryListPage countryListPage = new CountryListPage(driver);
        countryListPage.clickSwitzerlandOption();
        // @autemos end
        // @autemos node=node-13 type=click
        paymentPage.clickSendPaymentButton();
        // @autemos end
        // @autemos node=node-14 type=click
        PaymentConfirmationDialog paymentConfirmationDialog = new PaymentConfirmationDialog(driver);
        paymentConfirmationDialog.clickYesButton();
        // @autemos end
        // @autemos node=node-15 type=openBrowser
        // Browser setup (handled by test framework)
        // @autemos end
        // @autemos node=node-16 type=navigate
        driver.get("https://eribank.replit.app/login");
        // @autemos end
        // @autemos node=node-17 type=type
        loginPage.typeUsernameInput("company");
        // @autemos end
        // @autemos node=node-18 type=type
        loginPage.typePasswordInput("company");
        // @autemos end
        // @autemos node=node-19 type=click
        loginPage.clickSignInButton();
        // @autemos end
        // @autemos node=node-21 type=assert
        assertEquals("$0.00", "TODO: availableBalanceCard aus der Seite auslesen");
        // @autemos end
        // @autemos node=node-22 type=closeBrowser
        // Browser teardown (handled by test framework)
        // @autemos end
        // @autemos node=node-23 type=closeBrowser
        // Browser teardown (handled by test framework)
        // @autemos end
    }
}