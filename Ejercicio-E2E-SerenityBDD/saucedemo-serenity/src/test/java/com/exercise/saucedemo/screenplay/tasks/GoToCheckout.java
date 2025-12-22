package com.exercise.saucedemo.screenplay.tasks;

import com.exercise.saucedemo.screenplay.ui.CartPageUI;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class GoToCheckout implements Task {

    public static GoToCheckout now() { return new GoToCheckout(); }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CartPageUI.CHECKOUT_BUTTON, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(CartPageUI.CHECKOUT_BUTTON)
        );
    }
}
