package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.MENSAJE_REGISTRO_EXITOSO;

public class ElMensajeDeRegistro {

    public static Question<String> es() {
        return Question.about("el mensaje de registro exitoso").answeredBy(
                actor -> Text.of(MENSAJE_REGISTRO_EXITOSO).answeredBy(actor).trim()
        );
    }

    private ElMensajeDeRegistro() {
    }
}
