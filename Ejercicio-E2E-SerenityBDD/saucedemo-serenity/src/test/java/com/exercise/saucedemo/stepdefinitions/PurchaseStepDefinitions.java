package com.exercise.saucedemo.stepdefinitions;

import com.exercise.saucedemo.screenplay.questions.ConfirmationMessage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.Before;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.annotations.Managed;

import org.openqa.selenium.WebDriver;

import com.exercise.saucedemo.screenplay.tasks.AddTwoProducts;
import com.exercise.saucedemo.screenplay.tasks.FillCheckoutInfo;
import com.exercise.saucedemo.screenplay.tasks.FinishOrder;
import com.exercise.saucedemo.screenplay.tasks.GoToCheckout;
import com.exercise.saucedemo.screenplay.tasks.Login;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class PurchaseStepDefinitions {

    @Managed
    WebDriver driver;

    private Actor user;

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
        user = OnStage.theActorCalled("buyer");
        user.can(BrowseTheWeb.with(driver));
    }

    @Given("the user is logged in with {string} and {string}")
    public void user_logged_in(String username, String password) {
        user.attemptsTo(Login.withCredentials(username, password));
    }

    @When("the user adds two products to the cart")
    public void add_two_products() {
        user.attemptsTo(AddTwoProducts.toTheCart());
    }

    @And("the user proceeds to checkout")
    public void proceed_to_checkout() {
        user.attemptsTo(GoToCheckout.now());
    }

    @And("the user fills the checkout form with {string}, {string}, {string}")
    public void fill_checkout(String firstName, String lastName, String postalCode) {
        user.attemptsTo(FillCheckoutInfo.withData(firstName, lastName, postalCode));
    }

    @And("the user finishes the order")
    public void finish_order() {
        user.attemptsTo(FinishOrder.now());
    }

    @Then("the confirmation message should be {string}")
    public void verify_confirmation(String expected) {
        user.should(seeThat(ConfirmationMessage.value(), equalTo(expected)));
    }
}
