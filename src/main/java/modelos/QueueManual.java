package modelos;

/**
 * @author STEVEN AF
 * Implementación manual de una cola genérica (FIFO).
 * @param <T> tipo de dato a almacenar.
 */
public class QueueManual<T> {
    private Object[] items;
    private int head;
    private int tail;
    private int size;
    private int capacity;

    public QueueManual(int capacity) {
        this.capacity = capacity;
        this.items = new Object[capacity];
        this.head = 0;
        this.tail = 0;
        this.size = 0;
    }

    //Agrega un elemento al final de la cola.

    public void enqueue(T value) {
        if (size == capacity) {
            throw new RuntimeException("Cola llena");
        }
        items[tail] = value;
        tail = (tail + 1) % capacity; // uso circular
        size++;
    }


    //Retira y devuelve el elemento del frente de la cola.

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Cola vacía");
        }
        T value = (T) items[head];
        head = (head + 1) % capacity;
        size--;
        return value;
    }


    //Devuelve el elemento en el frente sin retirarlo.

    @SuppressWarnings("unchecked")
    public T front() {
        if (isEmpty()) {
            throw new RuntimeException("Cola vacía");
        }
        return (T) items[head];
    }


    //Indica si la cola está vacía.

    public boolean isEmpty() {
        return size == 0;
    }


    //Devuelve el número de elementos actuales en la cola.

    public int size() {
        return size;
    }


    //Limpia la cola.

    public void clear() {
        head = 0;
        tail = 0;
        size = 0;
    }
}
