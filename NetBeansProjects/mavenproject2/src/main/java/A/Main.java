package A;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nombres: ");
        String nombres = sc.nextLine();

        System.out.print("Apellidos: ");
        String apellidos = sc.nextLine();

        System.out.print("Documento: ");
        String documento = sc.nextLine();

        System.out.print("Direccion: ");
        String direccion = sc.nextLine();

        System.out.print("Telefono: ");
        String telefono = sc.nextLine();

        System.out.print("Semestre: ");
        int semestre = sc.nextInt();

        System.out.print("¿En linea sin materias aplazadas? (1=SI / 2=NO): ");
        int opcion = sc.nextInt();

        Estudiante estudiante;

        if (opcion == 1) {
            estudiante = new EstudianteEnLinea(
                    nombres, apellidos, documento, direccion, telefono, semestre);
        } else {
            System.out.print("Materias perdidas: ");
            int materias = sc.nextInt();

            System.out.print("Creditos por materia: ");
            int creditos = sc.nextInt();

            estudiante = new EstudiantePresencial(
                    nombres, apellidos, documento, direccion, telefono,
                    semestre, materias, creditos);
        }

        System.out.println("\n----- RECIBO -----");
        System.out.println("Estudiante: " + estudiante.getNombreCompleto());
        System.out.println("Total a pagar: $" + estudiante.calcularMatricula());
    }
}
