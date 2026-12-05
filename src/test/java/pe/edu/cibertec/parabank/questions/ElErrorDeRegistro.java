package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.*;

public class ElErrorDeRegistro {

    public static Question<String> paraElNombre() {
        return para(MENSAJE_ERROR_NOMBRE);
    }

    public static Question<String> paraElSsn() {
        return para(MENSAJE_ERROR_SSN);
    }

    public static Question<String> paraLaConfirmacion() {
        return para(MENSAJE_ERROR_CONFIRMACION);
    }

    private static Question<String> para(Target campo) {
        return Question.about("el mensaje de error de " + campo.getName()).answeredBy(
                actor -> Text.of(campo).answeredBy(actor).trim()
        );
    }

    private ElErrorDeRegistro() {
    }
}
