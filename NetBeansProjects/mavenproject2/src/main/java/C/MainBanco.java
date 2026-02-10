import java.util.Scanner;

public class MainBanco {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Cuenta Ahorro");
        System.out.println("2. Cuenta Corriente");
        int opcion = sc.nextInt();

        System.out.print("Saldo inicial: ");
        double saldo = sc.nextDouble();

        Cuenta cuenta;

        if (opcion == 1) {
            cuenta = new CuentaAhorro(saldo);
            ((CuentaAhorro) cuenta).aplicarRendimientoAnual();
        } else {
            cuenta = new CuentaCorriente(saldo);
            ((CuentaCorriente) cuenta).aplicarMantenimientoMensual();
        }

        System.out.println("Saldo final: $" + cuenta.getSaldo());
    }
}
