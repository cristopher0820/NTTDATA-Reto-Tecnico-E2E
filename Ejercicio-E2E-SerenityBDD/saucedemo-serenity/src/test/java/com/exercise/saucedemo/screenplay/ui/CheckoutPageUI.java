package com.exercise.saucedemo.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;

public class CheckoutPageUI {

    public static Target FIRST_NAME = Target.the("first name field").locatedBy("#first-name");
    public static Target LAST_NAME = Target.the("last name field").locatedBy("#last-name");
    public static Target POSTAL_CODE = Target.the("postal code field").locatedBy("#postal-code");
    public static Target CONTINUE_BUTTON = Target.the("continue button").locatedBy("#continue");
    public static Target FINISH_BUTTON = Target.the("finish button").locatedBy("#finish");
    public static Target COMPLETE_HEADER = Target.the("complete header").locatedBy(".complete-header");

}
