Feature: View an order
  As a customer
  I want to view one of my orders
  So that I can check its amount

  Background:
    Given a registered customer

  Scenario: The customer views an existing order
    Given there is an order number 1 with an amount of 25.00
    When the customer views the amount of order 1
    Then the customer sees an amount of 25.00

  Scenario: The customer views an order that does not exist
    Given there is no order number 99
    When the customer views the amount of order 99
    Then the order is not found