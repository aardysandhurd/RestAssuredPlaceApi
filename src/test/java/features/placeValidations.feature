Feature: Validating Place API's
  @AddPlace @Regression
  Scenario Outline: Verify if place is being successFully added using AddPlaceApi
    Given Add Place Payload with "<name>" "<language>" "<address>"
    When user calls "ADD_PLACE" with "Post" http request
    Then Api call got success with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"
    And verify place_id created is mapped to "<name>" using "getPlaceAPI"
    Examples:
    |name| language| address|
    |ABC house| English| tr 3 road|

  @DeletePlace @Regression
    Scenario: Verify if Delete place functionality is working
      Given DeletePlace Payload
      When user calls "deletePlaceAPI" with "POST" http request
      Then Api call got success with status code 200
      And "status" in response body is "OK"
