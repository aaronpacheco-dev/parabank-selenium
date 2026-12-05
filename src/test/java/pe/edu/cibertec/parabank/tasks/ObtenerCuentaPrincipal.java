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

public class ObtenerCuentaPrincipal implements Task {

    public static Performable desdeResumenDeCuentas() {
        return instrumented(ObtenerCuentaPrincipal.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaMenu.ENLACE_ACCOUNTS_OVERVIEW),
                WaitUntil.the(PaginaResumenCuentas.ENLACE_PRIMERA_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
        String cuenta = PaginaResumenCuentas.ENLACE_PRIMERA_CUENTA.resolveFor(actor).getText().trim();
        actor.remember(ClavesMemoria.CUENTA_PRINCIPAL, cuenta);
        System.out.println("Cuenta principal: " + cuenta);
    }
}
