package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaAperturaCuenta {

    public static final Target SELECTOR_TIPO_CUENTA = Target.the("selector tipo de cuenta")
            .locatedBy("#type");
    public static final Target SELECTOR_CUENTA_ORIGEN = Target.the("selector cuenta de origen")
            .locatedBy("#fromAccountId");
    public static final Target BOTON_ABRIR_CUENTA = Target.the("boton Open New Account")
            .locatedBy("//input[@value='Open New Account']");
    public static final Target PANEL_RESULTADO = Target.the("panel resultado apertura")
            .locatedBy("#openAccountResult");
    public static final Target MENSAJE_CUENTA_ABIERTA = Target.the("mensaje cuenta abierta")
            .locatedBy("#openAccountResult h1");
    public static final Target NUMERO_NUEVA_CUENTA = Target.the("numero de nueva cuenta")
            .locatedBy("#newAccountId");

    private PaginaAperturaCuenta() {
    }
}
