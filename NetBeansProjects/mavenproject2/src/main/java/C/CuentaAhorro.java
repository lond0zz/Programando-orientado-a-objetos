public class CuentaAhorro extends Cuenta {

    public CuentaAhorro(double saldoInicial) {
        super(saldoInicial);
    }

    public void aplicarRendimientoAnual() {
        saldo += saldo * 0.022;
    }
}
