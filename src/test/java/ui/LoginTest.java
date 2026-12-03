package ui;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(groups = {"ui", "smoke"})
    public void verifyLoginWithInvalidCredentials(){
        login("wrongemail@gmail.com", "wrongpassword");
        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(), 'incorrect')]")));
        Assert.assertEquals(errorMessage.getText(),"Your email or password is incorrect!", "Error message is not as expected");

    }

}
