package principal;

import modelos.Venta;
import modelos.StackManual;
import modelos.QueueManual;

/**
 *
 * @author STEVEN AF
 */
public class SimuladorDeVentas {

    public static void ejecutar() {
        System.out.println("\n--- Proyecto: Simulador de Ventas ---");

        //Productos disponibles
        String[] productos = {"Bollo", "Suero", "Queso", "Yuca", "Chicha"};
        double[] precios = {1000, 2500, 25000, 2500, 1500};
        int[] cantidades = {10, 5, 2, 5, 12};

        //Crear cola de clientes (FIFO)
        QueueManual<String> colaClientes = new QueueManual<>(5);
        colaClientes.enqueue("Cliente 1");
        colaClientes.enqueue("Cliente 2");
        colaClientes.enqueue("Cliente 3");
        colaClientes.enqueue("Cliente 4");

        //Crear pila para el historial de ventas (LIFO)
        StackManual<Venta> historialVentas = new StackManual<>(10);

        System.out.println("\n--- Atendiendo clientes ---");

        //Procesar la cola de clientes
        while (!colaClientes.isEmpty()) {
            String cliente = colaClientes.dequeue(); //Retira al primer cliente en turno
            System.out.println("\nAtendiendo a: " + cliente);

            //Seleccionar producto aleatorio
            int indice = (int) (Math.random() * productos.length);
            int cantidad = 1 + (int) (Math.random() * 3); //Cantidad aleatoria de 1 a 3

            double total = precios[indice] * cantidad;

            //Crear y guardar la venta en la pila
            Venta venta = new Venta(productos[indice], cantidad, total);
            historialVentas.push(venta); //Guarda la venta en el historial

            System.out.println("Venta realizada: " + venta);
        }

        System.out.println("\n--- Historial de ventas (última a primera) ---");

        //Mostrar las ventas desde la última hacia la primera
        while (!historialVentas.isEmpty()) {
            Venta venta = historialVentas.pop(); //Retira la última venta
            System.out.println(venta);
        }

        System.out.println("\nFin de la simulación de ventas.");
    }

    public static void main(String[] args) {
        ejecutar();
    }
}
