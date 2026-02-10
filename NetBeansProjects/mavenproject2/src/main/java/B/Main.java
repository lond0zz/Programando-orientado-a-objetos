import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Cliente cliente1 = new Cliente("Juan Jose Londoño");

        Barco barco1 = new Barco("ABC-123", 15.5, 2018);

        Alquiler alquiler1 = new Alquiler(
                cliente1,
                barco1,
                LocalDate.of(2026, 2, 1),
                LocalDate.of(2026, 2, 10),
                7
        );

        alquiler1.imprimirRecibo();
    }
}