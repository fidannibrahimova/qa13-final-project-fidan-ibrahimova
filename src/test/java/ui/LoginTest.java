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
        WebElement signUpLink = driver.findElement(By.cssSelector("a[href='/login']"));
        signUpLink.click();
        WebElement emailInput = driver.findElement(By.cssSelector("input[data-qa='login-email']"));
        emailInput.sendKeys("wrongemail@gmail.com");
        WebElement passwordInput = driver.findElement(By.cssSelector("input[data-qa='login-password']"));
        passwordInput.sendKeys("wrongpassword");
        WebElement loginBtn = driver.findElement(By.cssSelector("button[data-qa='login-button']"));
        loginBtn.click();
        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(), 'incorrect')]")));
        Assert.assertEquals(errorMessage.getText(),"Your email or password is incorrect!", "Error message is not as expected");

    }

}
