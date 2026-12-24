Feature: Post API
  Background:
  * def baseUrl = 'https://reqres.in/api'
  Scenario: Create a user using Post
    Given url baseUrl + '/users'
    And request
    """
    {
      "name": "Tester",
      "job": "QA Engineer"
    }
    """
    When method post
    Then status 201
    And match response.name == "vijay"
    And resonse.job == "QA Engineer"
    And response.id != null