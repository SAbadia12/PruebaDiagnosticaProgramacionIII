import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        double total;
        double valorPropina;
        Scanner sc = new Scanner(System.in);

        // Entrada de datos
        System.out.print("Ingrese el valor base del consumo: ");
        double consumoBase = sc.nextDouble();

        System.out.println(
                "La propina es voluntario con un valor del 5% de lo consumido, desea pagar propina? ( 1. si/ 2. no)");
        int opc = sc.nextInt();

        // Cálculos
        double valorImpuesto = consumoBase * 0.08;

        if (opc == 1) {
            valorPropina = consumoBase * 0.05;
            total = consumoBase + valorImpuesto + valorPropina;
            System.out.println("\n--- Detalle de la cuenta ---");
            System.out.println("Consumo base: $" + consumoBase);
            System.out.println("Impuesto (8%): $" + valorImpuesto);
            System.out.println("Propina (5%): $" + valorPropina);
            System.out.println("TOTAL A PAGAR: $" + total);
        }else{
            valorPropina = 0.0;
            total = consumoBase + valorImpuesto;
            System.out.println("\n--- Detalle de la cuenta ---");
            System.out.println("Consumo base: $" + consumoBase);
            System.out.println("Impuesto (8%): $" + valorImpuesto);
            System.out.println("Propina (5%): $" + valorPropina);
            System.out.println("TOTAL A PAGAR: $" + total);
        }

        // Salida

        sc.close();
    }
}
