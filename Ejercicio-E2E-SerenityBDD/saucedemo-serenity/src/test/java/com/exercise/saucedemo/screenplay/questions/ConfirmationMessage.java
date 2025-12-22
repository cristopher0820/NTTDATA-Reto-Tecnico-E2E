package com.exercise.saucedemo.screenplay.questions;

import com.exercise.saucedemo.screenplay.ui.CheckoutPageUI;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ConfirmationMessage implements Question<String> {

    public static ConfirmationMessage value() { return new ConfirmationMessage(); }

    @Override
    public String answeredBy(Actor actor) {
        return CheckoutPageUI.COMPLETE_HEADER.resolveFor(actor).getText();
    }
}
