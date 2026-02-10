package A;

public class EstudianteEnLinea extends Estudiante {

    public EstudianteEnLinea(String nombres, String apellidos, String documento,
                             String direccion, String telefono, int semestre) {
        super(nombres, apellidos, documento, direccion, telefono, semestre);
    }

    @Override
    public double calcularMatricula() {
        double total = 1500;

        if (getSemestre() >= 5) {
            total += total * 0.05;
        }
        return total;
    }
}
