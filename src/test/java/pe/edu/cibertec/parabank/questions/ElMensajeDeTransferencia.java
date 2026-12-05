package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.RESULTADO_TRANSFERENCIA;

public class ElMensajeDeTransferencia {

    public static Question<String> es() {
        return Question.about("el titulo/mensaje de transferencia").answeredBy(
                actor -> {
                    String texto = Text.of(RESULTADO_TRANSFERENCIA).answeredBy(actor).trim();
                    // El bloque contiene "Transfer Complete!" como h1 y mas texto; extraemos la primera linea
                    String[] lineas = texto.split("\\r?\\n");
                    return lineas.length > 0 ? lineas[0].trim() : texto;
                }
        );
    }

    private ElMensajeDeTransferencia() {
    }
}
