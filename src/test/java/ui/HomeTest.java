package ui;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.TestDataUtil;

public class HomeTest extends BaseTest {
    @Test(groups = {"ui", "regression"})
    public void verifySubscription(){
        WebElement subscriptionEmailInput = driver.findElement(By.id("susbscribe_email"));
        Actions actions = new Actions(driver).scrollToElement(subscriptionEmailInput);
        actions.perform();
        subscriptionEmailInput.sendKeys(TestDataUtil.generateUniqueEmail());
        WebElement subscribeBtn = driver.findElement(By.id("subscribe"));
        subscribeBtn.click();
        WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("success-subscribe")));
        Assert.assertEquals(successMessage.getText(),"You have been successfully subscribed!", "The subscription message is not as expected");

    }
}
