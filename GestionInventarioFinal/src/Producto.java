/**
 * Clase Producto.
 * Representa un producto dentro del inventario de la tienda.
 * Esta clase será utilizada como nodo dentro del ArbolProductos.
 */
public class Producto {

    private String nombre;
    private double precio;
    private String categoria;
    private String fechaVencimiento;
    private int cantidad;

    private Producto izquierda;  // Nodo hijo izquierdo en el árbol
    private Producto derecha;    // Nodo hijo derecho en el árbol

    /**
     * Constructor de Producto.
     */
    public Producto(String nombre, double precio, String categoria, String fechaVencimiento, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.fechaVencimiento = fechaVencimiento;
        this.cantidad = cantidad;
        this.izquierda = null;
        this.derecha = null;
    }

    // =======================
    // Getters y Setters
    // =======================

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(String fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public Producto getIzquierda() { return izquierda; }
    public void setIzquierda(Producto izquierda) { this.izquierda = izquierda; }

    public Producto getDerecha() { return derecha; }
    public void setDerecha(Producto derecha) { this.derecha = derecha; }

    @Override
    public String toString() {
        return "Nombre: " + nombre +
                "\nPrecio: " + precio +
                "\nCategoria: " + categoria +
                "\nFecha de vencimiento: " + (fechaVencimiento != null ? fechaVencimiento : "No aplica") +
                "\nCantidad: " + cantidad;
    }
}
