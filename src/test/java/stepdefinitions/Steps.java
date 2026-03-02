package stepdefinitions;

import base.BaseClass;
import io.cucumber.java.en.*;
import pages.*;

public class Steps extends BaseClass {

    LoginPage login;
    SearchPage search;
    CartPage cart;
    CheckoutPage checkout;

    @Given("User launches the website")
    public void launchWebsite() {

        setup();

    }

    @When("User logs into the application")
    public void loginApplication() {

        login = new LoginPage(driver);
        login.login("adityakopparthi5@gmail.com","aditya143");

    }

    @When("User navigates to the Products page")
    public void openProducts() {

        search = new SearchPage(driver);
        search.openProductsPage();

    }

    @When("User searches for {string}")
    public void searchProduct(String product) {

        search.searchProduct(product);

    }

    @When("User selects two products from search results")
    public void selectProducts() {

        search.selectTwoProducts();

    }

    @When("User adds both products to the cart")
    public void addProducts() {

        search.addProductsToCart();

    }

    @When("User navigates to the cart page")
    public void openCart() {

        cart = new CartPage(driver);
        cart.openCart();

    }

    @When("User removes one product from the cart")
    public void removeProduct() {

        cart.removeItem();

    }

    @Then("The cart should update dynamically")
    public void verifyCart() {

        cart.verifyCartUpdated();

    }

    @When("User proceeds to checkout")
    public void checkout() {

        cart.proceedToCheckout();

    }

    @When("User enters shipping details")
    public void shipping() {

        checkout = new CheckoutPage(driver);
        checkout.enterDetails();

    }

    @When("User confirms the order")
    public void placeOrder() {

        checkout.placeOrder();

    }

    @Then("Order confirmation message should be displayed")
    public void confirmation() {

        checkout.verifyOrder();

        driver.quit();

    }

}