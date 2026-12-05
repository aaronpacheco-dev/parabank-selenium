package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.questions.ElResultadoDelPago;
import pe.edu.cibertec.parabank.tasks.RealizarPago;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;
import java.util.Locale;
import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios.MENSAJE_ERROR_CUENTA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios.TITULO_RESULTADO;

public class PagosStepDefinitions {

    @When("realiza un pago de servicio con los siguientes datos")
    public void realizaUnPagoDeServicioConLosSiguientesDatos(Map<String, String> datos) {
        String cuentaOrigen = theActorInTheSpotlight().recall(ClavesMemoria.CUENTA_PRINCIPAL);
        Beneficiario beneficiario = new Beneficiario(
                datos.getOrDefault("nombre", ""),
                datos.getOrDefault("direccion", "Av. Principal 1"),
                datos.getOrDefault("ciudad", "Lima"),
                datos.getOrDefault("estado", "Lima"),
                datos.getOrDefault("codigoPostal", "15001"),
                datos.getOrDefault("telefono", "999888777"),
                datos.getOrDefault("cuenta", "123456789"),
                datos.getOrDefault("cuenta", "123456789")
        );
        String monto = datos.getOrDefault("monto", "0");
        theActorInTheSpotlight().attemptsTo(
                RealizarPago.conDatos(beneficiario, monto, cuentaOrigen),
                WaitUntil.the(TITULO_RESULTADO, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }

    @When("intenta realizar un pago con cuentas que no coinciden")
    public void intentaRealizarUnPagoConCuentasQueNoCoinciden(Map<String, String> datos) {
        String cuentaOrigen = theActorInTheSpotlight().recall(ClavesMemoria.CUENTA_PRINCIPAL);
        Beneficiario beneficiario = new Beneficiario(
                datos.getOrDefault("nombre", ""),
                datos.getOrDefault("direccion", "Av. Principal 1"),
                datos.getOrDefault("ciudad", "Lima"),
                datos.getOrDefault("estado", "Lima"),
                datos.getOrDefault("codigoPostal", "15001"),
                datos.getOrDefault("telefono", "999888777"),
                datos.getOrDefault("cuenta", "123456789"),
                datos.getOrDefault("cuentaDiferente", "000000000")
        );
        String monto = datos.getOrDefault("monto", "0");
        theActorInTheSpotlight().attemptsTo(
                RealizarPago.conDatos(beneficiario, monto, cuentaOrigen),
                WaitUntil.the(MENSAJE_ERROR_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }

    @Then("deberia ver el titulo de pago {string}")
    public void deberiaVerElTituloDePago(String titulo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElResultadoDelPago.titulo()).isEqualTo(titulo)
        );
    }

    @Then("deberia ver el mensaje de pago exitoso para {string} por {string}")
    public void deberiaVerElMensajeDePagoExitosoParaPor(String beneficiario, String monto) {
        String cuentaOrigen = theActorInTheSpotlight().recall(ClavesMemoria.CUENTA_PRINCIPAL);
        double valor = Double.parseDouble(monto);
        String montoFormateado = String.format(Locale.US, "%.2f", valor);
        String mensajeEsperado = String.format(
                "Bill Payment to %s in the amount of $%s from account %s was successful.",
                beneficiario, montoFormateado, cuentaOrigen
        );
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElResultadoDelPago.mensaje()).isEqualTo(mensajeEsperado)
        );
    }

    @Then("deberia ver el mensaje de error de cuenta {string}")
    public void deberiaVerElMensajeDeErrorDeCuenta(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElResultadoDelPago.errorCuenta()).isEqualTo(mensaje)
        );
    }
}
