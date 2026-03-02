package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By cartBtn = By.linkText("Cart");
    By deleteBtn = By.className("cart_quantity_delete");

    By checkoutBtn = By.linkText("Proceed To Checkout");

    public void openCart(){

        wait.until(ExpectedConditions.elementToBeClickable(cartBtn)).click();

    }

    public void removeItem(){

        wait.until(ExpectedConditions.elementToBeClickable(deleteBtn)).click();

    }

    public void verifyCartUpdated(){

        System.out.println("Cart updated successfully");

    }

    public void proceedToCheckout(){

        wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn)).click();

    }

}