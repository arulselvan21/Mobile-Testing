Feature: Login function

Scenario: Verify login function

Given user launches the app
When user clicks the side menu
And user clicks the login option
And user enters the username in username field
And user enters the password in password field
And user clicks the login button
Then login should be successful