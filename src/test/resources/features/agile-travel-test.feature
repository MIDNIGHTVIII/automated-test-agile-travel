Feature: Agile Travel Test
    Feature for Agile Travel Test
#LOGIN PAGE
#TC-001
    Scenario: user log in with valid username and password
        Given user entered log in page
        When user log in with valid "agileway" and "test$W1se"
        Then user should log in successfully
#TC-002
    Scenario: user log in with valid username password and check remember me
        Given user entered log in page
        When user log in with valid "agileway" "test$W1se" and check remember me
        Then user should log in successfully
#TC-003
    Scenario Outline: user log in with invalid information
        Given user entered log in page
        When user log in with invalid "<username>" "<password>" information
        Then display should show error messages
        Examples:
        | username | password |
        | user | word |
        | | test$W1se |
        | agileway |  |
        |  |  |

# SELECT FLIGHT
#TC-004
    Scenario: user booking return flight and click continue
        Given user entered log in page
        And user logged in successfully
        When user booking return flight and click continue
        Then user should navigate to passenger page
#TC-005
    Scenario: user booking return flight without destination and click continue
        Given user entered log in page
        And user logged in successfully
        When user booking return flight without destination
        Then display should not show select option flight number
#TC-006
    Scenario: user booking one way flight and click continue
        Given user entered log in page
        And user logged in successfully
        When user booking one way flight and click continue
        Then user should navigate to passenger page
#TC-007
    Scenario: user booking one way flight without destination and click continue
        Given user entered log in page
        And user logged in successfully
        When user booking one way flight without destination
        Then display should not show select option flight number

# PASSENGER DETAILS
#TC-008
    Scenario: user check travel date
        Given user entered log in page
        And user logged in successfully
        And user selected travel flight
        Then travel date origin and destination should correctly
#TC-009
    Scenario: user field valid passenger details and click next
        Given user entered log in page
        And user logged in successfully
        And user selected travel flight
        When user field valid passenger "test" "user" details and click next
        Then user should navigate to payment page
#TC-010
    Scenario Outline: user field invalid passenger details and click next
        Given user entered log in page
        And user logged in successfully
        And user selected travel flight
        When user field some passenger "<firstname>" "<lastname>" details and click next
        Then display should show invalid passenger details
        Examples:
            | firstname | lastname |
            | 1234 | 4321 |
            | **** | @@@@ |
            | test |  |
            |  | user |
            |  |  |

#PAYMENT PAGE
#TC-011
    Scenario: user pay with visacard and field valid card information
        Given user entered log in page
        And user logged in successfully
        And user selected travel flight
        And user field valid passenger details
        When user pay with visacard and field valid card "4563 0274 2673 7155" information
        Then display should show confirmation details
#TC-012
    Scenario: user pay with mastercard and field valid card information
        Given user entered log in page
        And user logged in successfully
        And user selected travel flight
        And user field valid passenger details
        When user pay with mastercard and field valid card "5325 9519 2018 7839" information
        Then display should show confirmation details
#TC-013
    Scenario: user pay with visacard and field invalid card information
        Given user entered log in page
        And user logged in successfully
        And user selected travel flight
        And user field valid passenger details
        When user pay with visacard and field invalid card "<visacard>" information
        Then display should not show confirmation details
        Examples:
            | visacard |
            | visacard1 |
            | ##**%% |
            |  |
#TC-014
    Scenario: user pay with mastercard and field invalid card information
        Given user entered log in page
        And user logged in successfully
        And user selected travel flight
        And user field valid passenger details
        When user pay with mastercard and field invalid card "<mastercard>" information
        Then display should not show confirmation details
        Examples:
        | mastercard |
        | mastercard1 |
        | ##**%% |
        |  |
#TC-015
    Scenario: user pay with master card and field invalid card information
        Given user entered log in page
        And user logged in successfully
        And user selected travel flight
        And user field valid passenger details
        And user booked flight successfully
        When user click sign out button
        Then user should navigate to log in page