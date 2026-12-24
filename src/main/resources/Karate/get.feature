Feature: Make an Api Call and Validate the status code
Background:
  * def baseUrl = 'http://api.weatherstack.com/current'
  * def api_key = '8632c8cdee6d7854c1321f9e8f127cc3'
  * def city = 'London'

  Scenario: Validate Status code
    Given url baseUrl
    And param access_key = api_key
    And param query = city
    When method GET
    Then status 200
    * print response
    * print response.status == 200

    And match response.location.name == city
    And match response.current contains { temperature: '#number', visibility: '#number' }

    * def location = response.location.name
    * def temperature = response.current.temperature
    * def visibility = response.current.visibility

    * print 'Location:', location
    * print 'Temperature:', temperature
    * print 'Visibility:', visibility

