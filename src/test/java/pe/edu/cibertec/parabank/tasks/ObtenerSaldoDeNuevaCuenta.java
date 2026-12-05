package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.PaginaMenu;
import pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ObtenerSaldoDeNuevaCuenta implements Task {

    public static Performable antesDeLaTransferencia() {
        return instrumented(ObtenerSaldoDeNuevaCuenta.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);
        actor.attemptsTo(
                Click.on(PaginaMenu.ENLACE_ACCOUNTS_OVERVIEW),
                WaitUntil.the(PaginaResumenCuentas.enlaceDeLaCuenta(nuevaCuenta), isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15))
        );
        String saldoTexto = PaginaResumenCuentas.saldoDeLaCuenta(nuevaCuenta)
                .resolveFor(actor).getText().trim();
        double saldo = parsearMonto(saldoTexto);
        actor.remember(ClavesMemoria.SALDO_INICIAL, saldo);
        System.out.println("Saldo inicial nueva cuenta (" + nuevaCuenta + "): " + saldoTexto);
    }

    public static double parsearMonto(String texto) {
        String limpio = texto.replace("$", "").replace(",", "").trim();
        return Double.parseDouble(limpio);
    }
}
