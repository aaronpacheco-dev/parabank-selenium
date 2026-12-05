package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaTransferencia {

    public static final Target CAMPO_MONTO = Target.the("campo monto")
            .locatedBy("#amount");
    public static final Target SELECTOR_CUENTA_ORIGEN = Target.the("selector cuenta origen")
            .locatedBy("#fromAccountId");
    public static final Target SELECTOR_CUENTA_DESTINO = Target.the("selector cuenta destino")
            .locatedBy("#toAccountId");
    public static final Target BOTON_TRANSFERIR = Target.the("boton Transfer")
            .locatedBy("//input[@value='Transfer']");

    public static final Target RESULTADO_TRANSFERENCIA = Target.the("resultado de transferencia")
            .locatedBy("#showResult");
    public static final Target MONTO_TRANSFERIDO = Target.the("monto transferido")
            .locatedBy("#amountResult");
    public static final Target CUENTA_ORIGEN_RESULTADO = Target.the("cuenta origen resultado")
            .locatedBy("#fromAccountIdResult");
    public static final Target CUENTA_DESTINO_RESULTADO = Target.the("cuenta destino resultado")
            .locatedBy("#toAccountIdResult");

    private PaginaTransferencia() {
    }
}
