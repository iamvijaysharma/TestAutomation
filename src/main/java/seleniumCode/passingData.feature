Feature: Different way to pass data in cucumber
#using scenario outline
  Scenario Outline: Pass the data using scenario outline
    Given user login a page
    When user enter <username> and <password>
    Then user will loged in succesfully
    Examples:
    |username|password|
    |admin   |admin123|

    #using data table
  Scenario: pass data using data table
    Given user provide details
    |username|amin|
    |password|admin123|
    |role    |admin   |

    #using data table as list
  Scenario: pass data using data table as list
    Given user provide deatils
    |name |username |
    |Test1|test1@gmail.com|
    |Test2|test2@gmail.com|

    #using config file or properties file
    #Load in step definition using System.getProperty("key")
    #Or read from .properties file in @Before hook


  #using hooks or shared file (like pojo class)
  #Create a simple POJO or ScenarioContext class and store values there (e.g., username, ID) for use across steps.