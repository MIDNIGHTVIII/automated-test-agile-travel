import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.Assert.assertEquals;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Keyboard.TypeOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDifinitions {
    private static Browser browser;
    private static Page page;
    private String flightOrigin;
    private String flightDestination;
    private String firstname;
    private String lastname;

    String loginPageURL = "https://travel.agileway.net/login";
    String selectFlightPageURL = "https://travel.agileway.net/flights/start";

    @BeforeAll
    public static void beforeAll() {
        Playwright playwright = Playwright.create();
        LaunchOptions LaunchOptions = new BrowserType.LaunchOptions().setHeadless(false);
        browser = playwright.chromium().launch(LaunchOptions);
    }

    @Before
    public void before() {
        page =  browser.newPage();
    }

    @After
    public void after() {
        page.close();
    }

    @Given("user entered log in page")
    public void user_entered_log_in_page() {
        page.navigate(loginPageURL);
    }

    @And("user logged in successfully")
    public void user_logged_in_successfully() {
        user_log_in_with_valid_username_and_password("agileway","test$W1se");
    }

    @And("user selected travel flight")
    public void user_selected_travel_flight() {
        user_booking_one_way_flight_and_click_continue();
    }

    @And("user field valid passenger details")
    public void user_field_valid_passenger_details() {
        user_field_valid_passenger_details_and_click_next("test","user");
    }

    @And("user booked flight successfully")
    public void user_booked_flight_successfully() {
        user_pay_with_visacard_and_field_valid_card_information("4563 0274 2673 7155");
    }

    @When("user log in with valid {string} and {string}")
    public void user_log_in_with_valid_username_and_password(String username, String password) {
        page.locator("input#username").click();
        page.keyboard().type(username, new TypeOptions().setDelay(50));
        page.locator("input#password").click();
        page.keyboard().type(password, new TypeOptions().setDelay(50));
        page.locator("input").nth(4).click();
    }

    @When("user log in with valid {string} {string} and check remember me")
    public void user_log_in_with_valid_username_and_password_and_check_remember_me(String username, String password) {
        page.locator("input#username").click();
        page.keyboard().type(username, new TypeOptions().setDelay(50));
        page.locator("input#password").click();
        page.keyboard().type(password, new TypeOptions().setDelay(50));
        page.locator("input#remember_me").check();
        page.locator("input").nth(4).click();
    }

    @When("user log in with invalid {string} {string} information")
    public void user_log_in_with_invalid_informationd(String username, String password) {
        page.locator("input#username").click();
        page.keyboard().type(username, new TypeOptions().setDelay(50));
        page.locator("input#password").click();
        page.keyboard().type(password, new TypeOptions().setDelay(50));
        page.locator("input").nth(4).click();
    }

    @When("user booking return flight and click continue")
    public void user_booking_return_flight_and_click_continue() {
        //trip type:
        page.locator("input").nth(0).check();
        //From:
        page.locator("select").nth(0).selectOption("New York");
        //To:
        page.locator("select").nth(1).selectOption("Sydney");
        //Departing:
        page.locator("select#departDay").selectOption("17");
        page.locator("select#departMonth").selectOption("April 2026");
        //Returning:
        page.locator("select#returnDay").selectOption("22");
        page.locator("select#returnMonth").selectOption("April 2026");
        //Airline Qantas
        page.locator("input").nth(4).check();
        //continue button
        page.locator("input").nth(5).click();
    }

    @When("user booking return flight without destination")
    public void user_booking_return_flight_without_destination() {
        //trip type:
        page.locator("input").nth(0).check();
        //From:
        page.locator("select").nth(0).selectOption("New York");
        //Departing:
        page.locator("select#departDay").selectOption("17");
        page.locator("select#departMonth").selectOption("April 2026");
        //Returning:
        page.locator("select#returnDay").selectOption("22");
        page.locator("select#returnMonth").selectOption("April 2026");
    }

    @When("user booking one way flight and click continue")
    public void user_booking_one_way_flight_and_click_continue() {
        //trip type:
        page.locator("input").nth(1).check();
        //From:
        page.locator("select").nth(0).selectOption("New York");
        this.flightOrigin = page.locator("select").nth(0).selectOption("New York").toString();
        //To:
        page.locator("select").nth(1).selectOption("Sydney");
        this.flightDestination = page.locator("select").nth(1).selectOption("Sydney").toString();
        //Departing:
        page.locator("select#departDay").selectOption("17");
        page.locator("select#departMonth").selectOption("April 2026");
        //Airline Qantas
        page.locator("input").nth(4).check();
        //continue button
        page.locator("input").nth(5).click();
    }

    @When("user booking one way flight without destination")
    public void user_booking_one_way_flight_without_destination() {
        //trip type:
        page.locator("input").nth(1).check();
        //From:
        page.locator("select").nth(0).selectOption("New York");
        //Departing:
        page.locator("select#departDay").selectOption("17");
        page.locator("select#departMonth").selectOption("April 2026");
    }

    @When("user field valid passenger {string} {string} details and click next")
    public void user_field_valid_passenger_details_and_click_next(String firstname, String lastname) {
        //fill first name
        page.locator("[name=\"passengerFirstName\"]").click();
        page.keyboard().type(firstname);
        this.firstname = page.locator("[name=\"passengerFirstName\"]").inputValue();
        //fill first name
        page.locator("[name=\"passengerLastName\"]").click();
        page.keyboard().type(lastname);
        this.lastname = page.locator("[name=\"passengerLastName\"]").inputValue();
        //next button
        page.locator("input[value='Next']").click();
    }

    @When("user field some passenger {string} {string} details and click next")
    public void user_field_some_passenger_details_and_click_next(String firstname, String lastname) {
        //fill first name
        page.locator("[name=\"passengerFirstName\"]").click();
        page.keyboard().type(firstname);
        //fill first name
        page.locator("[name=\"passengerLastName\"]").click();
        page.keyboard().type(lastname);
        //next button
        page.locator("input[value=\"Next\"]").click();
    }

    @When("user pay with visacard and field valid card {string} information")
    public void user_pay_with_visacard_and_field_valid_card_information(String visacard) {
        //visa check box
        page.locator("input[value=\"visa\"]").check();
        //card number fill
        page.locator("input[name=\"card_number\"]").click();
        page.keyboard().type(visacard);
        //Expiry in:
        page.locator("select[name=\"expiry_month\"]").selectOption("11");
        page.locator("select[name=\"expiry_year\"]").selectOption("2029");
        page.locator("input[value=\"Pay now\"]").click();
        page.waitForTimeout(5000);
    }

    @When("user pay with mastercard and field valid card {string} information")
    public void user_pay_with_mastercard_and_field_valid_card_information(String mastercard) {
        //visa check box
        page.locator("input[value=\"master\"]").check();
        //card number fill
        page.locator("input[name=\"card_number\"]").click();
        page.keyboard().type(mastercard);
        //Expiry in:
        page.locator("select[name=\"expiry_month\"]").selectOption("11");
        page.locator("select[name=\"expiry_year\"]").selectOption("2029");
        page.locator("input[value=\"Pay now\"]").click();
        page.waitForTimeout(5000);
    }

    @When("user pay with visacard and field invalid card {string} information")
    public void user_pay_with_visacard_and_field_invalid_card_information(String visacard) {
        //visa check box
        page.locator("input[value=\"visa\"]").check();
        //card number fill
        page.locator("input[name=\"card_number\"]").click();
        page.keyboard().type(visacard);
        //Expiry in:
        page.locator("select[name=\"expiry_month\"]").selectOption("11");
        page.locator("select[name=\"expiry_year\"]").selectOption("2029");
        page.locator("input[value=\"Pay now\"]").click();
        page.waitForTimeout(5000);
    }

    @When("user pay with mastercard and field invalid card {string} information")
    public void user_pay_with_mastercard_and_field_invalid_card_information(String mastercard) {
        //visa check box
        page.locator("input[value=\"visa\"]").check();
        //card number fill
        page.locator("input[name=\"card_number\"]").click();
        page.keyboard().type(mastercard);
        //Expiry in:
        page.locator("select[name=\"expiry_month\"]").selectOption("11");
        page.locator("select[name=\"expiry_year\"]").selectOption("2029");
        page.locator("input[value=\"Pay now\"]").click();
        page.waitForTimeout(5000);
    }

    @When("user click sign out button")
    public void user_click_sign_out_button() {
        page.getByText("Sign off (agileway)").click();
    }

    @Then("user should log in successfully")
    public void user_should_log_in_successfully() {
        assertThat(page).hasURL(selectFlightPageURL);
    }

    @Then("display should show error messages")
    public void display_should_show_error_messages() {
        assertThat(page.locator("div#flash_alert")).isVisible();
    }

    @Then("user should navigate to passenger page")
    public void user_should_navigate_to_passenger_page() {
        assertThat(page.getByText("Passenger Details").nth(0)).isVisible();
    }

    @Then("display should not show select option flight number")
    public void display_should_not_show_select_option_flight_number() {
        assertThat(page.locator("table#flights.table.striped")).isHidden();
    }

    @Then("travel date origin and destination should correctly")
    public void travel_date_origin_and_destination_should_correctly() {
        String actualOrigin = page.locator("b").nth(1).textContent();
        String actualDestination = page.locator("b").nth(2).textContent();
        this.flightOrigin.replace("[", "");
        this.flightDestination.replace("[", "");
        // System.out.println(actualOrigin);
        // System.out.println(actualDestination);
        // System.out.println(this.flightOrigin.replace("[", "").replace("]", ""));
        // System.out.println(this.flightDestination.replace("[", "").replace("]", ""));
        assertEquals(this.flightOrigin.replace("[", "").replace("]", ""), actualOrigin);
        assertEquals(this.flightDestination.replace("[", "").replace("]", ""), actualDestination);
    }

    @Then("user should navigate to payment page")
    public void user_should_navigate_to_payment_page() {
        assertThat(page.getByText("Pay by Credit Card")).isVisible();
    }

    @Then("display should show invalid passenger details")
    public void display_should_show_invalid_passenger_details() {
        assertThat(page.locator("div#flash_alert")).isVisible();
    }

    @Then("display should show confirmation details")
    public void display_should_show_confirmation_details() {
        String customername = this.firstname + this.lastname;
        String actualcustomername = page.locator("label").textContent().replace("Passenger Details: ", "");
        assertThat(page.locator("div#confirmation")).isVisible();
        assertEquals(customername.replace("u", " u"), actualcustomername);
        // System.out.println(customername.replace("u", " u"));
    }

    @Then("display should not show confirmation details")
    public void display_should_not_show_confirmation_details() {
        assertThat(page.getByText("Confirmation")).isHidden();
    }

    @Then("user should navigate to log in page")
    public void user_should_navigate_to_log_in_page() {
        assertThat(page).hasURL(loginPageURL);
    }
}
