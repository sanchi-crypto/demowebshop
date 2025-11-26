package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.DriverFactory;

public class HomePage {

    WebDriver driver = DriverFactory.getDriver();

    By logoutLink = By.linkText("Log out");

    public boolean isUserLoggedIn() {
        return driver.findElement(logoutLink).isDisplayed();
    }
}