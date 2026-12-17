package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static final String BASE_URL = "https://automationexercise.com";

    @BeforeMethod(alwaysRun = true)
    public void setUp(){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--host-resolver-rules=MAP *.doubleclick.net 127.0.0.1, MAP *.googlesyndication.com 127.0.0.1, MAP *.googleadservices.com 127.0.0.1");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(){
        if(driver!=null){
            driver.quit();
        }
    }

    protected void login(String email, String password){
        WebElement signUpLink = driver.findElement(By.cssSelector("a[href='/login']"));
        signUpLink.click();
        WebElement emailInput = driver.findElement(By.cssSelector("input[data-qa='login-email']"));
        emailInput.sendKeys(email);
        WebElement passwordInput = driver.findElement(By.cssSelector("input[data-qa='login-password']"));
        passwordInput.sendKeys(password);
        WebElement loginBtn = driver.findElement(By.cssSelector("button[data-qa='login-button']"));
        loginBtn.click();
    }

}
