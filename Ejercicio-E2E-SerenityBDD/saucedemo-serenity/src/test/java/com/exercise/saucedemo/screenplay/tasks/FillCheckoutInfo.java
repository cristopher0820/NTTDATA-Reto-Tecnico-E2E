package com.exercise.saucedemo.screenplay.tasks;

import com.exercise.saucedemo.screenplay.ui.CheckoutPageUI;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class FillCheckoutInfo implements Task {

    private final String firstName;
    private final String lastName;
    private final String postalCode;

    public FillCheckoutInfo(String firstName, String lastName, String postalCode) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.postalCode = postalCode;
    }

    public static FillCheckoutInfo withData(String firstName, String lastName, String postalCode) {
        return new FillCheckoutInfo(firstName, lastName, postalCode);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(firstName).into(CheckoutPageUI.FIRST_NAME),
                Enter.theValue(lastName).into(CheckoutPageUI.LAST_NAME),
                Enter.theValue(postalCode).into(CheckoutPageUI.POSTAL_CODE),
                Click.on(CheckoutPageUI.CONTINUE_BUTTON)
        );
    }
}
