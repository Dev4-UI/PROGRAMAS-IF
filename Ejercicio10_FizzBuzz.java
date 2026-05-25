import java.util.Scanner;

public class Ejercicio10_FizzBuzz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un número entero: ");
        int numero = scanner.nextInt();

        if (numero % 3 == 0 && numero % 5 == 0) {
            System.out.println("FizzBuzz (múltiplo de 3 y de 5).");
        } else if (numero % 3 == 0) {
            System.out.println("Fizz (múltiplo de 3).");
        } else if (numero % 5 == 0) {
            System.out.println("Buzz (múltiplo de 5).");
        } else {
            System.out.println("El número " + numero + " no es múltiplo de 3 ni de 5.");
        }

        scanner.close();
    }
}
