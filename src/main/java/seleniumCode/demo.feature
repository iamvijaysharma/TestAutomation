Feature: Validate 200 ok

  Background:
    param param = "https:google.com"
    def payloadFile = ""
    def
  Scenario Outline: Take <id> and <name> and <emergencyContactNumber>

    Examples:
    |id|name|emergencyContactNumber|
    |1|'test'|123|
    |2|'test2'|345|
    Given url param
    When method POST
    And header headerFile
    And payload payloadFile
    Then staus 200
    * print respnse
    * match respnse.satus == 200
#{ id: 1 , name : "test" , emgerncycontact : 4335}
