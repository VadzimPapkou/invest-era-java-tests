package pages;

import org.openqa.selenium.WebDriver;

import config.TestConfig;

public class LoginPage {
    public static final String PATH = "/authorization";

    private final WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage open() {
        driver.get(TestConfig.BASE_URL + PATH);
        return this;
    }
}
