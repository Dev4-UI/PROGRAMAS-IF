import java.util.Scanner;

public class Ejercicio06_EdadCategoria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();

        if (edad < 0) {
            System.out.println("La edad no puede ser negativa.");
        }

        if (edad >= 0 && edad <= 12) {
            System.out.println("Categoría: NIÑO (0–12 años).");
        }

        if (edad >= 13 && edad <= 17) {
            System.out.println("Categoría: ADOLESCENTE (13–17 años).");
        }

        if (edad >= 18 && edad <= 64) {
            System.out.println("Categoría: ADULTO (18–64 años).");
        }

        if (edad >= 65) {
            System.out.println("Categoría: ADULTO MAYOR (65+ años).");
        }

        scanner.close();
    }
}
