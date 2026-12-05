package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.*;

public class ElDetalleDeTransferencia {

    public static Question<String> monto() {
        return Question.about("el monto transferido").answeredBy(
                actor -> Text.of(MONTO_TRANSFERIDO).answeredBy(actor).trim()
        );
    }

    public static Question<String> cuentaOrigen() {
        return Question.about("la cuenta origen de la transferencia").answeredBy(
                actor -> Text.of(CUENTA_ORIGEN_RESULTADO).answeredBy(actor).trim()
        );
    }

    public static Question<String> cuentaDestino() {
        return Question.about("la cuenta destino de la transferencia").answeredBy(
                actor -> Text.of(CUENTA_DESTINO_RESULTADO).answeredBy(actor).trim()
        );
    }

    private ElDetalleDeTransferencia() {
    }
}
