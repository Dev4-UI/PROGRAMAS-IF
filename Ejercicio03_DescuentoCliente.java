import java.util.Scanner;

public class Ejercicio03_DescuentoCliente {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el monto de compra: ");
        double monto = scanner.nextDouble();

        System.out.print("¿Es cliente VIP? (si/no): ");
        String tipoCliente = scanner.next();

        double descuento = 0;
        double montoFinal = monto;

        if (monto > 500 && tipoCliente.equalsIgnoreCase("si")) {
            descuento = monto * 0.20;
            System.out.println("Cliente VIP con compra mayor a 500 → Descuento del 20%.");
        } else if (monto > 500) {
            descuento = monto * 0.10;
            System.out.println("Compra mayor a 500 → Descuento del 10%.");
        } else {
            System.out.println("No aplica descuento.");
        }

        montoFinal = monto - descuento;
        System.out.printf("Monto original: %.2f%n", monto);
        System.out.printf("Descuento aplicado: %.2f%n", descuento);
        System.out.printf("Monto final a pagar: %.2f%n", montoFinal);

        scanner.close();
    }
}
