package principal;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;
import modelos.Venta;

/**
 *
 * @author STEVEN AF
 */
public class SimuladorDeVentasNativo {
    
    public static void ejecutar() {
        System.out.println("\n--- Proyecto: Simulador de Ventas (Versión Nativa con ArrayDeque) ---");

        //Productos disponibles
        String[] productos = {"Bollo", "Suero", "Queso", "Yuca", "Chicha"};
        double[] precios = {1000, 2500, 25000, 2500, 1500};

        //Cola de clientes usando estructura nativa FIFO
        Queue<String> colaClientes = new ArrayDeque<>();
        colaClientes.add("Cliente 1");
        colaClientes.add("Cliente 2");
        colaClientes.add("Cliente 3");
        colaClientes.add("Cliente 4");

        //Pila de historial de ventas usando estructura nativa LIFO
        Deque<Venta> pilaHistorial = new ArrayDeque<>();

        System.out.println("\n--- Atendiendo clientes ---");

        while (!colaClientes.isEmpty()) {
            String cliente = colaClientes.remove(); //Retira y devuelve el cliente del frente de la cola.
            System.out.println("\nAtendiendo a: " + cliente);

            int indice = (int) (Math.random() * productos.length);
            int cantidad = 1 + (int) (Math.random() * 3); //Genera cantidad aleatoria entre 1 y 3.
            double total = precios[indice] * cantidad;

            Venta venta = new Venta(productos[indice], cantidad, total);
            pilaHistorial.push(venta); //Agrega la venta al tope de la pila.

            System.out.println("Venta realizada: " + venta);
        }

        System.out.println("\n--- Historial de ventas (última a primera) ---");

        while (!pilaHistorial.isEmpty()) {
            Venta venta = pilaHistorial.pop(); //Retira y devuelve la última venta del historial.
            System.out.println(venta);
        }

        System.out.println("\nFin de la simulación (versión nativa).");
    }

    public static void main(String[] args) {
        ejecutar();
    }
}