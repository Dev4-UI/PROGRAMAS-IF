import java.util.Scanner;

public class Ejercicio08_SalarioBonificacion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el salario actual: ");
        double salario = scanner.nextDouble();

        System.out.print("Ingrese los años de trabajo: ");
        int anios = scanner.nextInt();

        double bono = 0;

        if (anios > 5 && salario < 2000) {
            bono = salario * 0.20;
            System.out.println("Cumple ambas condiciones → Bono del 20%.");
        } else if (anios > 5 || salario < 2000) {
            bono = salario * 0.10;
            System.out.println("Cumple una condición → Bono menor del 10%.");
        } else {
            System.out.println("No cumple ninguna condición → Sin bono.");
        }

        System.out.printf("Salario base:  %.2f%n", salario);
        System.out.printf("Bono:          %.2f%n", bono);
        System.out.printf("Salario total: %.2f%n", salario + bono);

        scanner.close();
    }
}
