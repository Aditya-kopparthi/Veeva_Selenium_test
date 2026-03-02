package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    public CheckoutPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By placeOrder = By.linkText("Place Order");

    By name = By.name("name_on_card");
    By card = By.name("card_number");
    By cvc = By.name("cvc");
    By month = By.name("expiry_month");
    By year = By.name("expiry_year");

    By payBtn = By.id("submit");

    By confirmationMsg = By.xpath("//h2[contains(text(),'Order Placed')]");

    public void enterDetails(){

        wait.until(ExpectedConditions.elementToBeClickable(placeOrder)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(name));

        driver.findElement(name).sendKeys("Aditya");
        driver.findElement(card).sendKeys("123412341234");
        driver.findElement(cvc).sendKeys("123");
        driver.findElement(month).sendKeys("12");
        driver.findElement(year).sendKeys("2028");

    }

    public void placeOrder(){

        driver.findElement(payBtn).click();

    }

    By orderPlaced = By.cssSelector("[data-qa='order-placed']");

    public void verifyOrder(){

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.urlContains("payment_done"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(orderPlaced));

        System.out.println("Order placed successfully");

    }

}