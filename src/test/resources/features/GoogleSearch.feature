Feature:Google Search Functionality
  Agile story : As a user , when i am in google search page, i should be able to make search about anything,
  and see the relevant result

  @regression @smoke
  Scenario: Search page default title verification
    When user on the google search page
    Then user should see title is Google

@regression
    Scenario: Search title verification
      Given user on the google search page
      When user search for apple
      Then user should see apple in the title