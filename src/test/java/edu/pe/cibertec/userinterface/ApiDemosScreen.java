package edu.pe.cibertec.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ApiDemosScreen {
    private ApiDemosScreen() {
    }

    public static Target opcionMenu(String nombre) {
        // En ApiDemos los items del menu son TextView que exponen el rotulo en @text;
        // se acepta tambien @content-desc por si la vista lo define.
        return Target.the("opcion de menu '" + nombre + "'")
                .located(By.xpath("//android.widget.TextView[@text='" + nombre + "' or @content-desc='" + nombre + "']"));

    }

    public static Target campoDialogo() {
        // EditTextPreference de Android usa el id de sistema "android:id/edit"
        // para el campo de texto dentro del dialogo (AlertDialog nativo).
        return Target.the("campo de texto del dialogo")
                .located(By.id("android:id/edit"));
    }

    public static Target botonConfirmarDialogo() {
        // "android:id/button1" es el boton positivo (OK) estandar de los
        // AlertDialog de Android; "button2" seria Cancelar.
        return Target.the("boton OK del dialogo")
                .located(By.id("android:id/button1"));
    }
}
