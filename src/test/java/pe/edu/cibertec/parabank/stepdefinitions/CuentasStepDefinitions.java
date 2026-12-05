package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.questions.ElDetalleDeTransferencia;
import pe.edu.cibertec.parabank.questions.ElMensajeDeApertura;
import pe.edu.cibertec.parabank.questions.ElMensajeDeTransferencia;
import pe.edu.cibertec.parabank.questions.ElSaldoDeLaCuenta;
import pe.edu.cibertec.parabank.tasks.AbrirNuevaCuenta;
import pe.edu.cibertec.parabank.tasks.ObtenerSaldoDeNuevaCuenta;
import pe.edu.cibertec.parabank.tasks.TransferirFondos;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CuentasStepDefinitions {

    @When("abre una nueva cuenta de tipo {string}")
    public void abreUnaNuevaCuentaDeTipo(String tipoCuenta) {
        theActorInTheSpotlight().attemptsTo(
                AbrirNuevaCuenta.deTipo(tipoCuenta)
        );
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensaje) {
        if ("Account Opened!".equals(mensaje)) {
            theActorInTheSpotlight().attemptsTo(
                    Ensure.that(ElMensajeDeApertura.es()).isEqualTo(mensaje)
            );
        } else {
            theActorInTheSpotlight().attemptsTo(
                    Ensure.that(ElMensajeDeTransferencia.es()).isEqualTo(mensaje)
            );
        }
    }

    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transfiereDolares(String monto) {
        theActorInTheSpotlight().attemptsTo(
                ObtenerSaldoDeNuevaCuenta.antesDeLaTransferencia(),
                TransferirFondos.deLaCuentaPrincipalALaNueva(monto)
        );
    }

    @Then("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void deberiaVerQueSeTransfirieron(String monto) {
        String cuentaOrigen = theActorInTheSpotlight().recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String cuentaDestino = theActorInTheSpotlight().recall(ClavesMemoria.NUEVA_CUENTA);
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElDetalleDeTransferencia.monto()).isEqualTo(monto),
                Ensure.that(ElDetalleDeTransferencia.cuentaOrigen()).isEqualTo(cuentaOrigen),
                Ensure.that(ElDetalleDeTransferencia.cuentaDestino()).isEqualTo(cuentaDestino)
        );
    }

    @Then("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void elSaldoDeLaNuevaCuentaDeberiaAumentarEn(String monto) {
        String nuevaCuenta = theActorInTheSpotlight().recall(ClavesMemoria.NUEVA_CUENTA);
        Double saldoInicial = theActorInTheSpotlight().recall(ClavesMemoria.SALDO_INICIAL);
        double incremento = ObtenerSaldoDeNuevaCuenta.parsearMonto(monto);
        double esperado = saldoInicial + incremento;

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElSaldoDeLaCuenta.numero(nuevaCuenta)).isEqualTo(esperado)
        );
    }
}
