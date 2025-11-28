Feature: Search Functionality

Scenario: Search Product
Given user is at homepage
When user seraches "MacBook"
Then User should be able to see "MacBook", "MacBook Air" and "MacBook Pro"
