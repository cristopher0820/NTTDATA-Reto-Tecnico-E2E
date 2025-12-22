package com.exercise.saucedemo.screenplay.tasks;

import com.exercise.saucedemo.screenplay.ui.LoginPageUI;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;

public class Login implements Task {

    private final String username;
    private final String password;

    public Login(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public static Login withCredentials(String username, String password) {
        return new Login(username, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url("https://www.saucedemo.com"),
                Enter.theValue(username).into(LoginPageUI.USERNAME),
                Enter.theValue(password).into(LoginPageUI.PASSWORD),
                Click.on(LoginPageUI.LOGIN_BUTTON)
        );
    }
}
