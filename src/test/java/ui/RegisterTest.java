package ui;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.TestDataUtil;

public class RegisterTest extends BaseTest {
    @Test(groups = {"ui", "smoke"})
    public void verifyUserRegistration(){
        String name = "Fidan";
        String password = "password321";
        String lastName = "Ibrahimova";
        String address = "123 Main Street";
        String country = "United States";
        String state = "California";
        String city = "Los Angeles";
        String zipcode = "90001";
        String mobileNumber = "5551234567";
        WebElement signUpLink = driver.findElement(By.cssSelector("a[href='/login']"));
        signUpLink.click();
        WebElement nameInput = driver.findElement(By.cssSelector("input[data-qa='signup-name']"));
        nameInput.sendKeys(name);
        WebElement emailInput = driver.findElement(By.cssSelector("input[data-qa='signup-email']"));
        emailInput.sendKeys(TestDataUtil.generateUniqueEmail());
        WebElement signupBtn = driver.findElement(By.cssSelector("button[data-qa='signup-button']"));
        signupBtn.click();
        WebElement titleMrsRadio = wait.until(ExpectedConditions.elementToBeClickable(By.id("id_gender2")));
        titleMrsRadio.click();
        Assert.assertTrue(titleMrsRadio.isSelected(), "Mrs title is not selected");
        WebElement passwordInput = driver.findElement(By.cssSelector("input[data-qa='password']"));
        passwordInput.sendKeys(password);
        WebElement daysDropdown = driver.findElement(By.cssSelector("select[data-qa='days']"));
        Select daysSelect = new Select(daysDropdown);
        daysSelect.selectByValue("22");
        WebElement monthsDropdown = driver.findElement(By.cssSelector("select[data-qa='months']"));
        Select monthsSelect = new Select(monthsDropdown);
        monthsSelect.selectByVisibleText("June");
        WebElement yearsDropdown = driver.findElement(By.cssSelector("select[data-qa='years']"));
        Select yearsSelect = new Select(yearsDropdown);
        yearsSelect.selectByValue("2004");
        WebElement firstNameInput = driver.findElement(By.cssSelector("input[data-qa='first_name']"));
        firstNameInput.sendKeys(name);
        WebElement lastNameInput = driver.findElement(By.cssSelector("input[data-qa='last_name']"));
        lastNameInput.sendKeys(lastName);
        WebElement addressInput = driver.findElement(By.cssSelector("input[data-qa='address']"));
        addressInput.sendKeys(address);
        WebElement countryDropdown = driver.findElement(By.cssSelector("select[data-qa='country']"));
        Select countrySelect = new Select(countryDropdown);
        countrySelect.selectByValue(country);
        WebElement stateInput = driver.findElement(By.cssSelector("input[data-qa='state']"));
        stateInput.sendKeys(state);
        WebElement cityInput = driver.findElement(By.cssSelector("input[data-qa='city']"));
        cityInput.sendKeys(city);
        WebElement zipcodeInput = driver.findElement(By.cssSelector("input[data-qa='zipcode']"));
        zipcodeInput.sendKeys(zipcode);
        WebElement mobileNumberInput = driver.findElement(By.cssSelector("input[data-qa='mobile_number']"));
        mobileNumberInput.sendKeys(mobileNumber);
        WebElement createAccountBtn = driver.findElement(By.cssSelector("button[data-qa='create-account']"));
        createAccountBtn.submit();
        WebElement accountCreatedMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h2[data-qa='account-created']")));
        Assert.assertEquals(accountCreatedMessage.getText(),"ACCOUNT CREATED!", "Account created message is not as expected");
        driver.get(BASE_URL);
        WebElement loggedInMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(), 'Logged')]")));
        Assert.assertEquals(loggedInMessage.getText(),"Logged in as " + name, "Logged in message is not as expected");

    }

    @Test(groups = {"ui", "regression"})
    public void verifyRegistrationWithExistingEmail(){
        WebElement signUpLink = driver.findElement(By.cssSelector("a[href='/login']"));
        signUpLink.click();
        WebElement nameInput = driver.findElement(By.cssSelector("input[data-qa='signup-name']"));
        nameInput.sendKeys(TestDataUtil.VALID_NAME);
        WebElement emailInput = driver.findElement(By.cssSelector("input[data-qa='signup-email']"));
        emailInput.sendKeys(TestDataUtil.VALID_EMAIL);
        WebElement signupBtn = driver.findElement(By.cssSelector("button[data-qa='signup-button']"));
        signupBtn.click();
        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(), 'exist')]")));
        Assert.assertEquals(errorMessage.getText(), "Email Address already exist!", "The error message is not as expected");

    }

}
