package com.exercise.saucedemo.screenplay.tasks;

import com.exercise.saucedemo.screenplay.ui.InventoryPageUI;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class AddTwoProducts implements Task {

    public static AddTwoProducts toTheCart() { return new AddTwoProducts(); }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(InventoryPageUI.ADD_BACKPACK),
                Click.on(InventoryPageUI.ADD_BIKE_LIGHT),
                Click.on(InventoryPageUI.CART_LINK)
        );
    }
}
