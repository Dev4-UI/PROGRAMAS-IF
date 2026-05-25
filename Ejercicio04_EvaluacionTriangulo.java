import java.util.Scanner;

public class Ejercicio04_EvaluacionTriangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el lado A: ");
        double a = scanner.nextDouble();

        System.out.print("Ingrese el lado B: ");
        double b = scanner.nextDouble();

        System.out.print("Ingrese el lado C: ");
        double c = scanner.nextDouble();

        // Verificar si los lados son válidos (mayores a 0)
        if (a <= 0 || b <= 0 || c <= 0) {
            System.out.println("Los lados deben ser mayores a 0.");
        } else if (a + b > c && a + c > b && b + c > a) {
            // Sí forman triángulo
            System.out.println("Los lados SÍ forman un triángulo.");

            if (a == b && b == c) {
                System.out.println("Tipo: EQUILÁTERO (los tres lados son iguales).");
            } else if (a == b || a == c || b == c) {
                System.out.println("Tipo: ISÓSCELES (dos lados son iguales).");
            } else {
                System.out.println("Tipo: ESCALENO (todos los lados son diferentes).");
            }
        } else {
            System.out.println("Los lados NO forman un triángulo.");
        }

        scanner.close();
    }
}
