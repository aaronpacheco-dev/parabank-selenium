package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios.*;

public class ElResultadoDelPago {

    public static Question<String> titulo() {
        return Question.about("el titulo del resultado de pago").answeredBy(
                actor -> Text.of(TITULO_RESULTADO).answeredBy(actor).trim()
        );
    }

    public static Question<String> mensaje() {
        return Question.about("el mensaje del resultado de pago").answeredBy(
                actor -> Text.of(MENSAJE_RESULTADO).answeredBy(actor).trim()
        );
    }

    public static Question<String> errorCuenta() {
        return Question.about("el error de cuenta no coincidente").answeredBy(
                actor -> Text.of(MENSAJE_ERROR_CUENTA).answeredBy(actor).trim()
        );
    }

    private ElResultadoDelPago() {
    }
}
