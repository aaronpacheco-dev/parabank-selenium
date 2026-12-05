package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaRegistro {

    public static final Target CAMPO_NOMBRE = Target.the("campo nombre")
            .locatedBy("#customer\\.firstName");
    public static final Target CAMPO_APELLIDO = Target.the("campo apellido")
            .locatedBy("#customer\\.lastName");
    public static final Target CAMPO_DIRECCION = Target.the("campo direccion")
            .locatedBy("#customer\\.address\\.street");
    public static final Target CAMPO_CIUDAD = Target.the("campo ciudad")
            .locatedBy("#customer\\.address\\.city");
    public static final Target CAMPO_ESTADO = Target.the("campo estado")
            .locatedBy("#customer\\.address\\.state");
    public static final Target CAMPO_CODIGO_POSTAL = Target.the("campo codigo postal")
            .locatedBy("#customer\\.address\\.zipCode");
    public static final Target CAMPO_TELEFONO = Target.the("campo telefono")
            .locatedBy("#customer\\.phoneNumber");
    public static final Target CAMPO_SSN = Target.the("campo SSN")
            .locatedBy("#customer\\.ssn");
    public static final Target CAMPO_USUARIO = Target.the("campo usuario")
            .locatedBy("#customer\\.username");
    public static final Target CAMPO_CLAVE = Target.the("campo contrasena")
            .locatedBy("#customer\\.password");
    public static final Target CAMPO_CONFIRMACION = Target.the("campo confirmacion de contrasena")
            .locatedBy("#repeatedPassword");
    public static final Target BOTON_REGISTRAR = Target.the("boton Register")
            .locatedBy("//input[@value='Register']");

    public static final Target TITULO_BIENVENIDA = Target.the("titulo de bienvenida")
            .locatedBy("//div[@id='rightPanel']/h1");
    public static final Target MENSAJE_REGISTRO_EXITOSO = Target.the("mensaje de registro exitoso")
            .locatedBy("//div[@id='rightPanel']/p");

    public static final Target MENSAJE_ERROR_NOMBRE = Target.the("mensaje de error nombre")
            .locatedBy("#customer\\.firstName\\.errors");
    public static final Target MENSAJE_ERROR_SSN = Target.the("mensaje de error SSN")
            .locatedBy("#customer\\.ssn\\.errors");
    public static final Target MENSAJE_ERROR_CONFIRMACION = Target.the("mensaje de error confirmacion")
            .locatedBy("#repeatedPassword\\.errors");

    private PaginaRegistro() {
    }
}
