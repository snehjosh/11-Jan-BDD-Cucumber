Feature: Homepage Functionality

Scenario: Validate Title
Given user is at homepage
Then page title should contain "Your Store"

Scenario: Verify Shopping cart icon
Given user is at homepage
Then shopping cart icon should be displayed

Scenario: checkout Featured section
Given user is at homepage
When user clicks on iphone
Then User should able to see brandname "Apple"

Scenario Outline: Login to App
Given user is at homepage
When User click on My Account dropdown
And user click on Login option
And User enters "<Emailaddress>" and "<Password>"
And user clicks login button
Then user should be redirected to "My Account" page 

Examples:
| Emailaddress         | Password  |
| XYZs1234@gmail.com   | Isha@1234 |