package edu.pe.cibertec.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public class RegresarAPantallaAnterior implements Task {

    public static RegresarAPantallaAnterior llamada() {
        return new RegresarAPantallaAnterior();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Appium mapea driver.navigate().back() al boton "atras" nativo de Android.
        BrowseTheWeb.as(actor).getDriver().navigate().back();
    }
}
