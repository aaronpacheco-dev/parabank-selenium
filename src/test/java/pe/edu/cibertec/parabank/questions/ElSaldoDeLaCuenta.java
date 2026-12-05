package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.PaginaMenu;
import pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.tasks.ObtenerSaldoDeNuevaCuenta.parsearMonto;

public class ElSaldoDeLaCuenta implements Question<Double> {

    private final String numeroCuenta;

    public ElSaldoDeLaCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public static ElSaldoDeLaCuenta numero(String numeroCuenta) {
        return new ElSaldoDeLaCuenta(numeroCuenta);
    }

    @Override
    public Double answeredBy(Actor actor) {
        actor.attemptsTo(
                Click.on(PaginaMenu.ENLACE_ACCOUNTS_OVERVIEW),
                WaitUntil.the(PaginaResumenCuentas.enlaceDeLaCuenta(numeroCuenta), isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15))
        );
        String saldoTexto = PaginaResumenCuentas.saldoDeLaCuenta(numeroCuenta)
                .resolveFor(actor).getText().trim();
        return parsearMonto(saldoTexto);
    }
}
