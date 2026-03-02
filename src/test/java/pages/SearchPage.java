package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SearchPage {

    WebDriver driver;
    WebDriverWait wait;

    public SearchPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By productsMenu = By.xpath("//a[@href='/products']");
    By searchBox = By.id("search_product");
    By searchBtn = By.id("submit_search");

    By firstProduct = By.xpath("(//a[contains(text(),'Add to cart')])[1]");
    By secondProduct = By.xpath("(//a[contains(text(),'Add to cart')])[2]");

    By continueShopping = By.xpath("//button[text()='Continue Shopping']");

    public void openProductsPage(){

        wait.until(ExpectedConditions.elementToBeClickable(productsMenu)).click();

    }

    public void searchProduct(String product){

        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));

        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchBtn).click();

    }

    public void selectTwoProducts(){

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstProduct));

    }

    public void addProductsToCart(){

        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();

        wait.until(ExpectedConditions.elementToBeClickable(continueShopping)).click();

        wait.until(ExpectedConditions.elementToBeClickable(secondProduct)).click();

        wait.until(ExpectedConditions.elementToBeClickable(continueShopping)).click();

    }

}