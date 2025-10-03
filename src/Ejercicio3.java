import java.util.Scanner;
public class Ejercicio3 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        int edad;
        double altura;
        do {
            System.out.print("Ingrese su edad: ");
            edad = entrada.nextInt();
            if (edad <= 0) {
                System.out.println("Edad inválida. Debe ser positiva.");
            }
        } while (edad <= 0);

        do {
            System.out.print("Ingrese la altura: ");
            altura = entrada.nextDouble();
            if (altura <= 0) {
                System.out.println("Altura inválida. Debe ser positiva.");
            }
        } while (altura <= 0);

        if (edad >= 18 && altura >= 1.60){
            System.out.println("Cumple");
        }
        else{
            System.out.println("No cumple");
        }
    }
}
