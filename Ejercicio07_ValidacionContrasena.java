import java.util.Scanner;

public class Ejercicio07_ValidacionContrasena {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese una contraseña numérica: ");
        int contrasena = scanner.nextInt();

        if (contrasena > 1000 && contrasena < 9999) {
            System.out.println("✔ Contraseña VÁLIDA.");
        } else {
            System.out.println("✘ Contraseña INVÁLIDA. Debe ser mayor a 1000 y menor a 9999.");
        }

        scanner.close();
    }
}
