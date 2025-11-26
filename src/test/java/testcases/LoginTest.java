package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLogin() {

        LoginPage login = new LoginPage();
        HomePage home = new HomePage();

        login.openLoginPage();
        login.login("test123@gmail.com", "Test@123");

        Assert.assertTrue(home.isUserLoggedIn(), "Login Failed!");
    }
}