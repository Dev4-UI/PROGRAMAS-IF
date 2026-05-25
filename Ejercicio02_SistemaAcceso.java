import java.util.Scanner;

public class Ejercicio02_SistemaAcceso {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el usuario: ");
        String usuario = scanner.next();

        System.out.print("Ingrese la contraseña: ");
        int contrasena = scanner.nextInt();

        if (usuario.equals("admin") && contrasena == 1234) {
            System.out.println("✔ Acceso CORRECTO. Bienvenido, " + usuario + ".");
        } else {
            System.out.println("✘ Acceso DENEGADO. Usuario o contraseña incorrectos.");
        }

        scanner.close();
    }
}
