Feature: place an order
  As a customer
  I want to place an order
  so that I receive my products

  Background:
    Given a registered customer

  Scenario: A valid order is confirmed
    Given an order with an amount of 25.00
    When the customer places the order
    Then the order is recorded
    And a confirmation email is sent to the customer

  Scenario Outline: An order with an invalid amount is rejected
    Given an order with an amount of <amount>
    When the customer places the order
    Then the order is rejected
    And the order is not recorded
    And no confirmation email is sent

    Examples:
      | amount |
      | 0      |
      | -25.0  |

