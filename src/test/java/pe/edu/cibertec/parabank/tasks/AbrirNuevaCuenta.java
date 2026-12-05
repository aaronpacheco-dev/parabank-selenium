package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.PaginaAperturaCuenta;
import pe.edu.cibertec.parabank.userinterfaces.PaginaMenu;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AbrirNuevaCuenta implements Task {

    private final String tipoCuenta;

    public AbrirNuevaCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public static Performable deTipo(String tipoCuenta) {
        return instrumented(AbrirNuevaCuenta.class, tipoCuenta);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String cuentaOrigen = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        actor.attemptsTo(
                Click.on(PaginaMenu.ENLACE_OPEN_NEW_ACCOUNT),
                WaitUntil.the(PaginaAperturaCuenta.SELECTOR_TIPO_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                SelectFromOptions.byVisibleText(tipoCuenta).from(PaginaAperturaCuenta.SELECTOR_TIPO_CUENTA),
                SelectFromOptions.byValue(cuentaOrigen).from(PaginaAperturaCuenta.SELECTOR_CUENTA_ORIGEN),
                WaitUntil.the(PaginaAperturaCuenta.BOTON_ABRIR_CUENTA, isClickable()).forNoMoreThan(Duration.ofSeconds(10)),
                Click.on(PaginaAperturaCuenta.BOTON_ABRIR_CUENTA),
                WaitUntil.the(PaginaAperturaCuenta.NUMERO_NUEVA_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                WaitUntil.the(PaginaAperturaCuenta.MENSAJE_CUENTA_ABIERTA, isVisible()).forNoMoreThan(Duration.ofSeconds(10))
        );
        String nuevaCuenta = PaginaAperturaCuenta.NUMERO_NUEVA_CUENTA.resolveFor(actor).getText().trim();
        actor.remember(ClavesMemoria.NUEVA_CUENTA, nuevaCuenta);
        System.out.println("Nueva cuenta (" + tipoCuenta + "): " + nuevaCuenta);
    }
}
