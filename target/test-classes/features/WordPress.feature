Feature: WordPress Website Validation
Scenario: Verify WordPress functionalities
 Given User launches WordPress website
 Then Verify page title
 When User clicks Get WordPress
 Then Verify middle text as "Get WordPress"
 When User clicks on Community and Photo Directory
 And User searches for "nature"
 Then Verify pictures are displayed