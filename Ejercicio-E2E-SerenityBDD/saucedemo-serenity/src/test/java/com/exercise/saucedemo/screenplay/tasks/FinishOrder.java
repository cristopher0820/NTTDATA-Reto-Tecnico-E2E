package com.exercise.saucedemo.screenplay.tasks;

import com.exercise.saucedemo.screenplay.ui.CheckoutPageUI;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class FinishOrder implements Task {

    public static FinishOrder now() { return new FinishOrder(); }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(CheckoutPageUI.FINISH_BUTTON));
    }
}
