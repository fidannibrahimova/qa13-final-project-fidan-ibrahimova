package ui;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.TestDataUtil;


public class LoginTest extends BaseTest {

    @Test(groups = {"ui", "smoke"})
    public void verifyLoginWithInvalidCredentials(){
        login("wrongemail@gmail.com", "wrongpassword");
        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(), 'incorrect')]")));
        Assert.assertEquals(errorMessage.getText(),"Your email or password is incorrect!", "Error message is not as expected");

    }

    @Test(groups = {"ui", "smoke"})
    public void verifyLoginWithValidCredentials(){
        login(TestDataUtil.VALID_EMAIL, TestDataUtil.VALID_PASSWORD);
        WebElement loggedInMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(), 'Logged')]")));
        Assert.assertEquals(loggedInMessage.getText(),"Logged in as " + TestDataUtil.VALID_NAME, "Logged in message is not as expected");
    }

    @Test(groups = {"ui", "smoke"})
    public void verifyLogoutRedirectsToLoginPage(){
        login(TestDataUtil.VALID_EMAIL, TestDataUtil.VALID_PASSWORD);
        WebElement logoutLink = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/logout']")));
        logoutLink.click();
        String expectedUrl = BASE_URL + "/login";
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl, "User was not redirected to login page after logout");
    }

}
