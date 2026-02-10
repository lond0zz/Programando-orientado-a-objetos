package A;

public class Estudiante {

    private String nombres;
    private String apellidos;
    private String documento;
    private String direccion;
    private String telefono;
    private int semestre;

    public Estudiante(String nombres, String apellidos, String documento,
                      String direccion, String telefono, int semestre) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.documento = documento;
        this.direccion = direccion;
        this.telefono = telefono;
        this.semestre = semestre;
    }

  
    public int getSemestre() {
        return semestre;
    }

    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }

    
    public double calcularMatricula() {
        return 0;
    }
}
