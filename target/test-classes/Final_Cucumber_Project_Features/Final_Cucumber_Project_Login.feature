Feature: This feature is for login functionality 


Scenario: Verify user can successfully log in with valid credentials.


    Given the user is on the login "<URL>" page
    When the user enters valid username and password
    Then the user should be in profile page

  
Scenario: Invalid login with incorrect credentials 

When User enters invalid username and password 
And  clicks on the login button 
Then User should see an error message 


Scenario: User resets password via email link 

When User clicks on the "Forgot Password?" link
And User enters a valid email "validemail@test.com"
And  User clicks on the recover button
Then a password reset link should be sent to the user's email 

   


   