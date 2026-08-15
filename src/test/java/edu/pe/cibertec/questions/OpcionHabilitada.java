package edu.pe.cibertec.questions;

import edu.pe.cibertec.userinterface.ApiDemosScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class OpcionHabilitada implements Question<Boolean> {

    private final String nombre;

    public OpcionHabilitada(String nombre) {
        this.nombre = nombre;
    }

    public static OpcionHabilitada llamada(String nombre) {
        return new OpcionHabilitada(nombre);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return ApiDemosScreen.opcionMenu(nombre)
                .resolveFor(actor)
                .isEnabled();
    }
}
