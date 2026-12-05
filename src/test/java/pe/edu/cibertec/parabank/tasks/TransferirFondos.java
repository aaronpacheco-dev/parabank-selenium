package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.userinterfaces.PaginaMenu;
import pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class TransferirFondos implements Task {

    private final String monto;

    public TransferirFondos(String monto) {
        this.monto = monto;
    }

    public static Performable deLaCuentaPrincipalALaNueva(String monto) {
        return instrumented(TransferirFondos.class, monto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String cuentaOrigen = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String cuentaDestino = actor.recall(ClavesMemoria.NUEVA_CUENTA);
        actor.attemptsTo(
                Click.on(PaginaMenu.ENLACE_TRANSFER_FUNDS),
                WaitUntil.the(PaginaTransferencia.CAMPO_MONTO, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                Enter.theValue(monto).into(PaginaTransferencia.CAMPO_MONTO),
                SelectFromOptions.byValue(cuentaOrigen).from(PaginaTransferencia.SELECTOR_CUENTA_ORIGEN),
                SelectFromOptions.byValue(cuentaDestino).from(PaginaTransferencia.SELECTOR_CUENTA_DESTINO),
                WaitUntil.the(PaginaTransferencia.BOTON_TRANSFERIR, isClickable()).forNoMoreThan(Duration.ofSeconds(10)),
                Click.on(PaginaTransferencia.BOTON_TRANSFERIR),
                WaitUntil.the(PaginaTransferencia.RESULTADO_TRANSFERENCIA, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }
}
