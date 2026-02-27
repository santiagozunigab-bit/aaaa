import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        // Creamos un objeto Scanner para leer datos del teclado
        Scanner lector = new Scanner(System.in);

        System.out.print("Ingrese un número real: ");
        // Leemos un número decimal (double)
        double numero = lector.nextDouble();

        // Estructura lógica para identificar el tipo de número
        if (numero > 0) {
            System.out.println("El número es positivo.");
        } else if (numero < 0) {
            System.out.println("El número es negativo.");
        } else {
            System.out.println("El número es cero.");
        }

        // Cerramos el lector
        lector.close();
    }
}