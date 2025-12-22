package com.exercise.saucedemo.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;

public class InventoryPageUI {

    public static Target ADD_BACKPACK = Target.the("add backpack").locatedBy("#add-to-cart-sauce-labs-backpack");
    public static Target ADD_BIKE_LIGHT = Target.the("add bike light").locatedBy("#add-to-cart-sauce-labs-bike-light");
    public static Target CART_LINK = Target.the("cart link").locatedBy(".shopping_cart_link");

}
