package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.Transpose;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.ElErrorDeRegistro;
import pe.edu.cibertec.parabank.questions.ElMensajeDeRegistro;
import pe.edu.cibertec.parabank.questions.ElTituloDeBienvenida;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class RegistroStepDefinitions {

    private String usuarioGenerado;

    @When("completa el formulario de registro con datos validos")
    public void completaElFormularioConDatosValidos(@Transpose Cliente cliente) {
        usuarioGenerado = DatosDePrueba.usuarioAleatorio();
        Cliente clienteConUsuario = new Cliente(
                cliente.nombre(), cliente.apellido(), cliente.direccion(), cliente.ciudad(),
                cliente.estado(), cliente.codigoPostal(), cliente.telefono(), cliente.ssn(),
                usuarioGenerado, cliente.clave(), cliente.confirmacion()
        );
        theActorInTheSpotlight().remember(ClavesMemoria.USUARIO, usuarioGenerado);
        System.out.println("Usuario generado para registro: " + usuarioGenerado);
        theActorInTheSpotlight().attemptsTo(RegistrarCliente.conLosDatos(clienteConUsuario));
    }

    @When("intenta registrarse con los siguientes datos")
    public void intentaRegistrarseConLosSiguientesDatos(@Transpose Cliente cliente) {
        String usuario = cliente.usuario().isBlank() ? DatosDePrueba.usuarioAleatorio() : cliente.usuario();
        Cliente clienteConUsuario = new Cliente(
                cliente.nombre(), cliente.apellido(), cliente.direccion(), cliente.ciudad(),
                cliente.estado(), cliente.codigoPostal(), cliente.telefono(), cliente.ssn(),
                usuario, cliente.clave(), cliente.confirmacion()
        );
        theActorInTheSpotlight().attemptsTo(RegistrarCliente.conLosDatos(clienteConUsuario));
    }

    @Then("deberia ver el titulo de bienvenida con su usuario")
    public void deberiaVerElTituloDeBienvenidaConSuUsuario() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTituloDeBienvenida.es()).isEqualTo("Welcome " + usuarioGenerado)
        );
    }

    @Then("deberia ver el mensaje de registro exitoso")
    public void deberiaVerElMensajeDeRegistroExitoso() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElMensajeDeRegistro.es())
                        .isEqualTo("Your account was created successfully. You are now logged in.")
        );
    }

    @Then("deberia ver el mensaje de error de nombre {string}")
    public void deberiaVerElMensajeDeErrorDeNombre(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElErrorDeRegistro.paraElNombre()).isEqualTo(mensaje)
        );
    }

    @Then("deberia ver el mensaje de error de SSN {string}")
    public void deberiaVerElMensajeDeErrorDeSsn(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElErrorDeRegistro.paraElSsn()).isEqualTo(mensaje)
        );
    }

    @Then("deberia ver el mensaje de error de confirmacion {string}")
    public void deberiaVerElMensajeDeErrorDeConfirmacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElErrorDeRegistro.paraLaConfirmacion()).isEqualTo(mensaje)
        );
    }
}
