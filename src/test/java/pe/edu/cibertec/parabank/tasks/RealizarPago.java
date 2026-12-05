package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.userinterfaces.PaginaMenu;
import pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RealizarPago implements Task {

    private final Beneficiario beneficiario;
    private final String monto;
    private final String cuentaOrigen;

    public RealizarPago(Beneficiario beneficiario, String monto, String cuentaOrigen) {
        this.beneficiario = beneficiario;
        this.monto = monto;
        this.cuentaOrigen = cuentaOrigen;
    }

    public static Performable conDatos(Beneficiario beneficiario, String monto, String cuentaOrigen) {
        return instrumented(RealizarPago.class, beneficiario, monto, cuentaOrigen);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(PaginaMenu.ENLACE_BILL_PAY),
                WaitUntil.the(PaginaPagoServicios.CAMPO_NOMBRE_BENEFICIARIO, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                Enter.theValue(beneficiario.nombre()).into(PaginaPagoServicios.CAMPO_NOMBRE_BENEFICIARIO),
                Enter.theValue(beneficiario.direccion()).into(PaginaPagoServicios.CAMPO_DIRECCION),
                Enter.theValue(beneficiario.ciudad()).into(PaginaPagoServicios.CAMPO_CIUDAD),
                Enter.theValue(beneficiario.estado()).into(PaginaPagoServicios.CAMPO_ESTADO),
                Enter.theValue(beneficiario.codigoPostal()).into(PaginaPagoServicios.CAMPO_CODIGO_POSTAL),
                Enter.theValue(beneficiario.telefono()).into(PaginaPagoServicios.CAMPO_TELEFONO),
                Enter.theValue(beneficiario.cuenta()).into(PaginaPagoServicios.CAMPO_CUENTA),
                Enter.theValue(beneficiario.cuentaVerificacion()).into(PaginaPagoServicios.CAMPO_VERIFICAR_CUENTA),
                Enter.theValue(monto).into(PaginaPagoServicios.CAMPO_MONTO),
                SelectFromOptions.byValue(cuentaOrigen).from(PaginaPagoServicios.SELECTOR_CUENTA_ORIGEN),
                WaitUntil.the(PaginaPagoServicios.BOTON_ENVIAR_PAGO, isClickable()).forNoMoreThan(Duration.ofSeconds(10)),
                Click.on(PaginaPagoServicios.BOTON_ENVIAR_PAGO)
        );
    }
}
