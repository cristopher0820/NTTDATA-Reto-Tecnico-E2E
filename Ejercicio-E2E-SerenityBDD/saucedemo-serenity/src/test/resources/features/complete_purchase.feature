Feature: Complete purchase flow

  Scenario Outline: User completes a purchase
    Given the user is logged in with "<username>" and "<password>"
    When the user adds two products to the cart
    And the user proceeds to checkout
    And the user fills the checkout form with "<firstName>", "<lastName>", "<postalCode>"
    And the user finishes the order
    Then the confirmation message should be "Thank you for your order!"

    Examples:
      | username      | password      | firstName   | lastName   | postalCode |
      | standard_user | secret_sauce  | Cristopher  | Cardenas   | 170000     |
      | standard_user | secret_sauce  | Ana         | Perez      | 08001      |
