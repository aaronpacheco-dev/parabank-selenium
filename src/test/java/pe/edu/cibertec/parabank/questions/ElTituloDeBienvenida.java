package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.TITULO_BIENVENIDA;

public class ElTituloDeBienvenida {

    public static Question<String> es() {
        return Question.about("el titulo de bienvenida").answeredBy(
                actor -> Text.of(TITULO_BIENVENIDA).answeredBy(actor).trim()
        );
    }

    private ElTituloDeBienvenida() {
    }
}
