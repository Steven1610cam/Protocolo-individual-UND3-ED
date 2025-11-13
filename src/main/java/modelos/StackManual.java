package modelos;

/**
 * @author STEVEN AF
 * Implementación manual de una pila genérica (LIFO).
 * @param <T> tipo de dato a almacenar.
 */
public class StackManual<T> {
    private Object[] items;
    private int size;
    private int capacity;

    public StackManual(int capacity) {
        this.capacity = capacity;
        this.items = new Object[capacity];
        this.size = 0;
    }

    //Agrega un elemento al tope de la pila.
     
    public void push(T value) {
        if (size == capacity) {
            throw new RuntimeException("Pila llena");
        }
        items[size++] = value;
    }


    //Retira y devuelve el elemento del tope.

    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            throw new RuntimeException("Pila vacía");
        }
        return (T) items[--size];
    }


    //Devuelve el elemento en el tope sin eliminarlo.

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Pila vacía");
        }
        return (T) items[size - 1];
    }


    //Indica si la pila está vacía.

    public boolean isEmpty() {
        return size == 0;
    }


    //Devuelve el número de elementos en la pila.

    public int size() {
        return size;
    }


    //Limpia la pila.

    public void clear() {
        size = 0;
    }
}
