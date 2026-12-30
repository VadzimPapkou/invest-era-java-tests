import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.BeforeTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import config.TestConfig;
import interfaces.IWithDriver;
import pages.LoginPage;

public class AuthExtension implements BeforeAllCallback, BeforeTestExecutionCallback {
    @Override
    public void beforeAll(ExtensionContext context) throws Exception {
        WebDriver authDriver = new ChromeDriver();
        LoginPage loginPage = new LoginPage(authDriver);
        loginPage.open();
    }

    @Override
    public void beforeTestExecution(ExtensionContext context) throws Exception {
        Object testInstance = context.getRequiredTestInstance();
        if (!(testInstance instanceof IWithDriver withDriver)) {
            throw new IllegalStateException("Test instance must implement IWithDriver");
        }
        // withDriver.getDriver()
    }
}