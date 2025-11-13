package modelos;

/**
 *
 * @author STEVEN AF
 */
public class Venta {
    
    private String producto;
    private int cantidad;
    private double total;

    public Venta(String producto, int cantidad, double total) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.total = total;
    }

    public String getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return String.format("%s x%d → $%.2f", producto, cantidad, total);
    }
}

