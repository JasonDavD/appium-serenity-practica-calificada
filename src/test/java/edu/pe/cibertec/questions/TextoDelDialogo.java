package edu.pe.cibertec.questions;

import edu.pe.cibertec.userinterface.ApiDemosScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class TextoDelDialogo implements Question<String> {

    public static TextoDelDialogo actual() {
        return new TextoDelDialogo();
    }

    @Override
    public String answeredBy(Actor actor) {
        return ApiDemosScreen.campoDialogo()
                .resolveFor(actor)
                .getText();
    }
}
