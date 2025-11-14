
Feature: Remember Me Option

As a frequent user i want to stay logged in on my device
so that i dont need to re-enter credentials every time 

Scenario: Verify Remember me checkbox functionality 

Given User is on the login page 
When User enters valid email and password 
And User clicks on the "Remember Me" checkbox 
And User clicks on the Login button 
Then User should be logged in successfully 
And Session should persist even after closing and reopening the browser 