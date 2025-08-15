Feature: Shopping Cart

  @successful
  Scenario: Add two courses
    Given Open the browser
    When add two course from the cart
    And delete a course from the cart
    Then validate price is less than 400

