public class CuentaCorriente extends Cuenta {

    public CuentaCorriente(double saldoInicial) {
        super(saldoInicial);
    }

    public void aplicarMantenimientoMensual() {
        saldo -= saldo * 0.015;
    }
}