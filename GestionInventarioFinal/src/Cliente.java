/**
 * Clase Cliente.
 * Representa un cliente de la tienda.
 * Cada cliente tiene un carrito (ListaProductos), prioridad de atención y ubicación.
 */
public class Cliente {

    private String nombre;
    private int prioridad;      // 1 = básico, 2 = afiliado, 3 = premium
    private String ubicacion;   // Ubicación del cliente (vértice en el Grafo)
    private ListaProductos carrito;

    /**
     * Constructor de Cliente.
     *
     * @param nombre    Nombre del cliente.
     * @param prioridad Prioridad de atención (1=básico, 2=afiliado, 3=premium).
     * @param ubicacion Ubicación del cliente, usada para calcular ruta de entrega.
     */
    public Cliente(String nombre, int prioridad, String ubicacion) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.ubicacion = ubicacion;
        this.carrito = new ListaProductos(); // cada cliente tiene su propio carrito
    }

    public String getNombre()      { return nombre; }
    public int getPrioridad()      { return prioridad; }
    public String getUbicacion()   { return ubicacion; }
    public ListaProductos getCarrito() { return carrito; }

    @Override
    public String toString() {
        return "Cliente: " + nombre +
                " | Prioridad: " + prioridad +
                " | Ubicación: " + ubicacion;
    }
}
