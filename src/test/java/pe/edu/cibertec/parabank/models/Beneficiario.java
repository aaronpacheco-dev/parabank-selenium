package pe.edu.cibertec.parabank.models;

import static java.util.Objects.requireNonNullElse;

public record Beneficiario(String nombre, String direccion, String ciudad, String estado,
                           String codigoPostal, String telefono, String cuenta, String cuentaVerificacion) {

    public Beneficiario {
        nombre = requireNonNullElse(nombre, "");
        direccion = requireNonNullElse(direccion, "");
        ciudad = requireNonNullElse(ciudad, "");
        estado = requireNonNullElse(estado, "");
        codigoPostal = requireNonNullElse(codigoPostal, "");
        telefono = requireNonNullElse(telefono, "");
        cuenta = requireNonNullElse(cuenta, "");
        cuentaVerificacion = requireNonNullElse(cuentaVerificacion, "");
    }

    public static Beneficiario deDatosBasicos(String nombre, String cuenta) {
        return new Beneficiario(nombre, "Av. Principal 123", "Lima", "Lima", "15001", "999888777", cuenta, cuenta);
    }

    public Beneficiario conCuentaVerificacion(String otraCuenta) {
        return new Beneficiario(nombre, direccion, ciudad, estado, codigoPostal, telefono, cuenta, otraCuenta);
    }
}
