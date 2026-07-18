Feature: POST API

Scenario: Verify POST API

Given User has POST API URL
When User sends POST request
Then Verify status code is 201
And Verify user name
And Verify job
And Print Response