package com.exercise.saucedemo.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;

public class LoginPageUI {

    public static Target USERNAME = Target.the("username field").locatedBy("#user-name");
    public static Target PASSWORD = Target.the("password field").locatedBy("#password");
    public static Target LOGIN_BUTTON = Target.the("login button").locatedBy("#login-button");

}
