Feature: Verifying login and invalid login steps on a ECom Website

Background: user is present on the valid website
Given user is on the ECom Website

Scenario Outline: user is logged in with valid credentials
Given user enters valid "<ValidUsername>" and "<ValidPassword>"
When user clicks on login button
Then user is logged in successfully

Examples:
| ValidUsername | ValidPassword |
| qatestertest112@gmail.com | Tester@123 |
| QATesterTest113@gmail.com | Tester@123 |


Scenario Outline: user is displayed with a error for invalid credentials
Given user enters "<InvalidUsername>" and "<InvalidPassword>"
When clicks on login button
Then user is presented with a login "<ErrorMessage>"

Examples:
| InvalidUsername | InvalidPassword | ErrorMessage |
| aada@gmail.com | adada | Warning: No match for E-Mail Address and/or Password |
| adad12@gmail.com | adwadad | Warning: No match for E-Mail Address and/or Password |
| adwqeqe@gmail.com | adawfaad | Warning: No match for E-Mail Address and/or Password |

Scenario: Navigating to Forgotten Password Page
When user clicks on the Forgotten Password button
Then user is redirected Forgotten Password Page


