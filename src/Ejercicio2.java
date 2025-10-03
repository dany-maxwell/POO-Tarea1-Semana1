import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String cedula, nombres, telefono, email;

        do {
            System.out.print("Ingrese cédula: ");
            cedula = entrada.nextLine();
        } while (cedula.isEmpty());

        do {
            System.out.print("Ingrese nombres: ");
            nombres = entrada.nextLine();
        } while (nombres.isEmpty());

        do {
            System.out.print("Ingrese teléfono: ");
            telefono = entrada.nextLine();
        } while (telefono.isEmpty());

        do {
            System.out.print("Ingrese email: ");
            email = entrada.nextLine();
        } while (email.isEmpty());

        System.out.println("Cédula: " + cedula+
                "\nNombres: " + nombres+
                "\nTeléfono: " + telefono+
                "\nEmail: " + email);
    }
}