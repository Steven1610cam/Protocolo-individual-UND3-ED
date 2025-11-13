package principal;

/**
 *
 * @author STEVEN AF
 */
public class SimuladorDeVentas {
    public static void ejecutar() {
        System.out.println("\n--- Proyecto: Simulador de Ventas ---");

        // Productos
        String[] productos = {"Bollo", "Suero", "Queso", "Yuca", "Chicha"};
        double[] precios = {1000, 2500, 25000, 2500, 1500};
        int[] cantidades = {10, 5, 2, 5, 12};

        double totalGeneral = 0;
        int indiceMasVendido = 0;

        System.out.println("\nVentas realizadas:\n");
        for (int i = 0; i < productos.length; i++) {
            double total = precios[i] * cantidades[i];
            totalGeneral += total;

            if (cantidades[i] > cantidades[indiceMasVendido]) {
                indiceMasVendido = i;
            }

            System.out.printf("%-10s x%d  → $%.2f\n", productos[i], cantidades[i], total);
        }

        System.out.println("\nTotal general de ventas: $" + totalGeneral);
        System.out.println("Producto más vendido: " + productos[indiceMasVendido]);
    }

    public static void main(String[] args) {
        ejecutar();
        // test
        System.out.println("\n--- test clase Venta ---");
        modelos.Venta v1 = new modelos.Venta("Suero", 3, 3 * 2500);
        System.out.println(v1);
    }
}


