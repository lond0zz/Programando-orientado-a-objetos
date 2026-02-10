
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Alquiler {

    private Cliente cliente;
    private Barco barco;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private int posicionAmarre;

    private static final double PRECIO_DIA = 25000;
    private static final double IMPUESTO = 0.19;

    public Alquiler(Cliente cliente, Barco barco, LocalDate fechaInicio,
                    LocalDate fechaFin, int posicionAmarre) {
        this.cliente = cliente;
        this.barco = barco;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.posicionAmarre = posicionAmarre;
    }

    public long calcularDias() {
        return ChronoUnit.DAYS.between(fechaInicio, fechaFin);
    }

    public double calcularTotal() {
        double subtotal = calcularDias() * PRECIO_DIA;
        return subtotal + (subtotal * IMPUESTO);
    }

    public void imprimirRecibo() {
        System.out.println("----- RECIBO DE ALQUILER -----");
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Matrícula del barco: " + barco.getMatricula());
        System.out.println("Eslora: " + barco.getEslora() + " metros");
        System.out.println("Año fabricación: " + barco.getAnioFabricacion());
        System.out.println("Posición del amarre: " + posicionAmarre);
        System.out.println("Días alquilados: " + calcularDias());
        System.out.println("Total a pagar: $" + calcularTotal());
        System.out.println("-----------------------------");
    }
}
