package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import net.serenitybdd.screenplay.Actor;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.tasks.AbrirParaBank;
import pe.edu.cibertec.parabank.tasks.IrAlRegistro;
import pe.edu.cibertec.parabank.tasks.ObtenerCuentaPrincipal;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

public class ClienteRegistradoStepDefinitions {

    @Given("que {actor} es un cliente registrado en ParaBank")
    public void esUnClienteRegistrado(Actor actor) {
        String usuario = DatosDePrueba.usuarioAleatorio();
        Cliente cliente = new Cliente(
                "Ana", "Torres", "Av. Lima 123", "Lima", "Lima",
                "15001", "999888777", "123-45-6789",
                usuario, "clave123", "clave123"
        );
        actor.remember(ClavesMemoria.USUARIO, usuario);
        System.out.println("Usuario registrado (Background): " + usuario);

        actor.wasAbleTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal(),
                RegistrarCliente.conLosDatos(cliente),
                ObtenerCuentaPrincipal.desdeResumenDeCuentas()
        );
    }
}
