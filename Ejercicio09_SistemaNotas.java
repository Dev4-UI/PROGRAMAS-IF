import java.util.Scanner;

public class Ejercicio09_SistemaNotas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la nota 1: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Ingrese la nota 2: ");
        double nota2 = scanner.nextDouble();

        System.out.print("Ingrese la nota 3: ");
        double nota3 = scanner.nextDouble();

        double promedio = (nota1 + nota2 + nota3) / 3;

        System.out.printf("Promedio: %.2f%n", promedio);

        if (promedio >= 11) {
            System.out.println("Estado: APROBADO ✔");
        } else if (promedio > 8) {
            System.out.println("Estado: RECUPERACIÓN ⚠ (Promedio entre 8 y 11)");
        } else {
            System.out.println("Estado: DESAPROBADO ✘");
        }

        scanner.close();
    }
}
