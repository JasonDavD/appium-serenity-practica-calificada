package edu.pe.cibertec.tasks;

import edu.pe.cibertec.userinterface.ApiDemosScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class ActivarCasilla implements Task {
    private final String casilla;

    public ActivarCasilla(String casilla) {
        this.casilla = casilla;
    }

    public static ActivarCasilla llamada(String casilla) {
        return new ActivarCasilla(casilla);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ApiDemosScreen.opcionMenu(casilla))
        );
    }
}
