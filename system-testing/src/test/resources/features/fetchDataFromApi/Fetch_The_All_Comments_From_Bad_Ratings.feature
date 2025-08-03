Feature: Product API validations

#    validate if all links of thumbnails are working
  @smoke
  Scenario: Validate thumbnail links are valid
    Given I request product details for all products
    When Product 30 details are received
    Then Validate all thumbnail link are working


#    compare json docs
  @regression
  Scenario: Validate product details
    Given I request product details for id 12
    When Product 1 details are received
    Then Validate expected product details
