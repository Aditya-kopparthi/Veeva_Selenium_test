Feature: Ecommerce Order Flow

  Scenario: User purchases shirts successfully

    Given User launches the website
    When User logs into the application
    And User navigates to the Products page
    And User searches for "Shirt"
    And User selects two products from search results
    And User adds both products to the cart
    And User navigates to the cart page
    And User removes one product from the cart
    Then The cart should update dynamically
    When User proceeds to checkout
    And User enters shipping details
    And User confirms the order
    Then Order confirmation message should be displayed