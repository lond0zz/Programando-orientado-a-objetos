package A;

public class EstudiantePresencial extends Estudiante {

    private int materias;
    private int creditos;

    public EstudiantePresencial(String nombres, String apellidos, String documento,
                                String direccion, String telefono, int semestre,
                                int materias, int creditos) {
        super(nombres, apellidos, documento, direccion, telefono, semestre);
        this.materias = materias;
        this.creditos = creditos;
    }

    
    public double calcularMatricula() {
        int valorCredito;

        if (getSemestre() <= 3)
            valorCredito = 20;
        else if (getSemestre() <= 6)
            valorCredito = 25;
        else
            valorCredito = 30;

        return materias * creditos * valorCredito;
    }
}
