package principal;

import modelos.StackManual;
import modelos.QueueManual;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

/**
 *
 * @author STEVEN AF
 */
public class ComparacionVersiones {

    public static void main(String[] args) {
        System.out.println("\n--- Comparación de estructuras: Manual vs Nativa ---");

        int n = 100000; //Número de operaciones de prueba.

        //Pila manual
        StackManual<Integer> pilaManual = new StackManual<>(n);
        long inicioPilaManual = System.currentTimeMillis();
        for (int i = 0; i < n; i++) pilaManual.push(i); //Inserta n elementos
        while (!pilaManual.isEmpty()) pilaManual.pop(); //Elimina todos
        long finPilaManual = System.currentTimeMillis();

        //Pila nativa (ArrayDeque)
        Deque<Integer> pilaNativa = new ArrayDeque<>();
        long inicioPilaNativa = System.currentTimeMillis();
        for (int i = 0; i < n; i++) pilaNativa.push(i); //Inserta n elementos
        while (!pilaNativa.isEmpty()) pilaNativa.pop(); //Elimina todos
        long finPilaNativa = System.currentTimeMillis();

        //Cola manual
        QueueManual<Integer> colaManual = new QueueManual<>(n);
        long inicioColaManual = System.currentTimeMillis();
        for (int i = 0; i < n; i++) colaManual.enqueue(i); //Encola n elementos
        while (!colaManual.isEmpty()) colaManual.dequeue(); //Desencola todos
        long finColaManual = System.currentTimeMillis();

        //Cola nativa (ArrayDeque)
        Queue<Integer> colaNativa = new ArrayDeque<>();
        long inicioColaNativa = System.currentTimeMillis();
        for (int i = 0; i < n; i++) colaNativa.add(i); //Encola n elementos
        while (!colaNativa.isEmpty()) colaNativa.remove(); //Desencola todos
        long finColaNativa = System.currentTimeMillis();

        //Resultados
        System.out.println("\nResultados de rendimiento (en milisegundos):");
        System.out.println("Pila Manual: " + (finPilaManual - inicioPilaManual) + " ms");
        System.out.println("Pila Nativa: " + (finPilaNativa - inicioPilaNativa) + " ms");
        System.out.println("Cola Manual: " + (finColaManual - inicioColaManual) + " ms");
        System.out.println("Cola Nativa: " + (finColaNativa - inicioColaNativa) + " ms");

        System.out.println("\nConclusión: ambas estructuras mantienen complejidad O(1) amortizada en operaciones básicas, pero las nativas de Java presentan mejor rendimiento y menor riesgo de errores de implementación.");
    }
}
