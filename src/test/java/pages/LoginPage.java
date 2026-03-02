package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By loginMenu = By.linkText("Signup / Login");

    By email = By.xpath("//input[@data-qa='login-email']");
    By password = By.xpath("//input[@data-qa='login-password']");
    By loginBtn = By.xpath("//button[@data-qa='login-button']");

    public void login(String user,String pass){

        wait.until(ExpectedConditions.elementToBeClickable(loginMenu)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(email));

        driver.findElement(email).sendKeys(user);
        driver.findElement(password).sendKeys(pass);

        driver.findElement(loginBtn).click();

    }

}