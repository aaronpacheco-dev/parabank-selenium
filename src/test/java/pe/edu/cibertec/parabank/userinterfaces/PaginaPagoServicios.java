package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaPagoServicios {

    public static final Target CAMPO_NOMBRE_BENEFICIARIO = Target.the("campo nombre beneficiario")
            .locatedBy("//input[@name='payee.name']");
    public static final Target CAMPO_DIRECCION = Target.the("campo direccion beneficiario")
            .locatedBy("//input[@name='payee.address.street']");
    public static final Target CAMPO_CIUDAD = Target.the("campo ciudad beneficiario")
            .locatedBy("//input[@name='payee.address.city']");
    public static final Target CAMPO_ESTADO = Target.the("campo estado beneficiario")
            .locatedBy("//input[@name='payee.address.state']");
    public static final Target CAMPO_CODIGO_POSTAL = Target.the("campo codigo postal beneficiario")
            .locatedBy("//input[@name='payee.address.zipCode']");
    public static final Target CAMPO_TELEFONO = Target.the("campo telefono beneficiario")
            .locatedBy("//input[@name='payee.phoneNumber']");
    public static final Target CAMPO_CUENTA = Target.the("campo cuenta beneficiario")
            .locatedBy("//input[@name='payee.accountNumber']");
    public static final Target CAMPO_VERIFICAR_CUENTA = Target.the("campo verificar cuenta")
            .locatedBy("//input[@name='verifyAccount']");
    public static final Target CAMPO_MONTO = Target.the("campo monto")
            .locatedBy("//input[@name='amount']");
    public static final Target SELECTOR_CUENTA_ORIGEN = Target.the("selector cuenta origen")
            .locatedBy("//select[@name='fromAccountId']");
    public static final Target BOTON_ENVIAR_PAGO = Target.the("boton Send Payment")
            .locatedBy("//input[@value='Send Payment']");

    public static final Target TITULO_RESULTADO = Target.the("titulo resultado pago")
            .locatedBy("#billpayResult h1.title");
    public static final Target MENSAJE_RESULTADO = Target.the("mensaje resultado pago")
            .locatedBy("#billpayResult p");
    public static final Target NOMBRE_BENEFICIARIO_RESULTADO = Target.the("nombre beneficiario resultado")
            .locatedBy("#payeeName");
    public static final Target MONTO_RESULTADO = Target.the("monto resultado")
            .locatedBy("#amountResult");
    public static final Target CUENTA_ORIGEN_RESULTADO = Target.the("cuenta origen resultado pago")
            .locatedBy("#fromAccountIdResult");

    public static final Target MENSAJE_ERROR_CUENTA = Target.the("mensaje error cuenta no coincide")
            .locatedBy("#validationModel-verifyAccount-mismatch");

    private PaginaPagoServicios() {
    }
}
