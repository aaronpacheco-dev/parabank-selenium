package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.DataTableType;
import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import pe.edu.cibertec.parabank.models.Cliente;

import java.util.Map;

public class ParameterDefinitions {

    @ParameterType(".*")
    public Actor actor(String nombre) {
        return OnStage.theActorCalled(nombre);
    }

    @DataTableType
    public Cliente cliente(Map<String, String> datos) {
        return new Cliente(
                valor(datos, "nombre"),
                valor(datos, "apellido"),
                valor(datos, "direccion"),
                valor(datos, "ciudad"),
                valor(datos, "estado"),
                valor(datos, "codigoPostal"),
                valor(datos, "telefono"),
                valor(datos, "ssn"),
                valor(datos, "usuario"),
                valor(datos, "clave"),
                valor(datos, "confirmacion")
        );
    }

    private String valor(Map<String, String> datos, String clave) {
        String v = datos.get(clave);
        return v == null ? "" : v.trim();
    }
}
