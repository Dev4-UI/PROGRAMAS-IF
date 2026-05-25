import java.util.Scanner;

public class Ejercicio01_ClasificacionNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un número entero: ");
        int numero = scanner.nextInt();

        // Verificar si es positivo, negativo o cero
        if (numero > 0) {
            System.out.println("El número es POSITIVO.");
        } else if (numero < 0) {
            System.out.println("El número es NEGATIVO.");
        } else {
            System.out.println("El número es CERO.");
        }

        // Verificar si es par o impar (solo si no es cero)
        if (numero != 0) {
            if (numero % 2 == 0) {
                System.out.println("Además, el número es PAR.");
            } else {
                System.out.println("Además, el número es IMPAR.");
            }
        }

        scanner.close();
    }
}
