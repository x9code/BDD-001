Feature: MyAccount Login Feature
  This feature will test the login functionality

  #Scenario: Login with valid username and password
  #  Given open browser
  #  When Enter the url "http://practice.automationtesting.in/"
  #  And Click on My Account Menu
  # And Enter registered username "luffy67e@gmail.com" and password "hispeed009"
  # And Click on login button
  #  Then user must successfully login to the web page

  Scenario Outline: Login with valid username and password
    Given open browser
    When Enter the url "http://practice.automationtesting.in/"
    And Click on My Account Menu
    And Enter registered username "<username>" and password "<password>"
    And Click on login button
    Then user must successfully login to the web page
    Then verify login
Examples:
|username | password|
|deepak|pass0123|
|helloworld|d1223445|
|javaselenium|mind1633|
|luffy67e@gmail.com|hispeed009|