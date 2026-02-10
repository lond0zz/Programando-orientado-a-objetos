public class Client {
    private String nombre;
    private String apellido;
    private int edad;
    private String representante;

    public Client(String nombre, String apellido, int edad, String representante) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.representante = representante;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
}