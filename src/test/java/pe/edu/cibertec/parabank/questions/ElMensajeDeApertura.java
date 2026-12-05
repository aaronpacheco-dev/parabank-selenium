package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaAperturaCuenta.PANEL_RESULTADO;

public class ElMensajeDeApertura {

    public static Question<String> es() {
        return Question.about("el mensaje de apertura de cuenta").answeredBy(actor -> {
            String texto = Text.of(PANEL_RESULTADO).answeredBy(actor).trim();
            String[] lineas = texto.split("\\r?\\n");
            return lineas.length > 0 ? lineas[0].trim() : texto;
        });
    }

    private ElMensajeDeApertura() {
    }
}
