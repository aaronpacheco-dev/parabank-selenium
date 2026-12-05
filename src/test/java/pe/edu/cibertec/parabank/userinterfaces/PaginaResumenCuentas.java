package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaResumenCuentas {

    public static final Target ENLACE_PRIMERA_CUENTA = Target.the("enlace primera cuenta")
            .locatedBy("//table[@id='accountTable']/tbody/tr[1]/td[1]/a");
    public static final Target SALDO_PRIMERA_CUENTA = Target.the("saldo primera cuenta")
            .locatedBy("//table[@id='accountTable']/tbody/tr[1]/td[2]");

    public static Target saldoDeLaCuenta(String numeroCuenta) {
        return Target.the("saldo de la cuenta " + numeroCuenta)
                .locatedBy("//table[@id='accountTable']//a[normalize-space()='{0}']/ancestor::tr/td[2]")
                .of(numeroCuenta);
    }

    public static Target enlaceDeLaCuenta(String numeroCuenta) {
        return Target.the("enlace de la cuenta " + numeroCuenta)
                .locatedBy("//table[@id='accountTable']//a[normalize-space()='{0}']")
                .of(numeroCuenta);
    }

    private PaginaResumenCuentas() {
    }
}
