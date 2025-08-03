Feature: User API validations

  Background: Add Employee test data
    Given clean initial state
    Given Load test data in "employee" table


    @regression
  Scenario Outline: Validate employee details for salary greater than 68800
    Given User is employed at organization
    When I query for employees with salary greater than 68900
    Then The record for "<FIRST_NAME>" "<LAST_NAME>" should exist with salary "<SALARY>"

    Examples:
      | FIRST_NAME | LAST_NAME | SALARY   |
      | Dev        | Prajapati | 70100.00 |
      | Sahil      | Gill      | 69450.00 |
      | Vijay      | Shukla    | 69400.00 |
      | Neeraj     | Chauhan   | 69000.00 |


