/**
 * Clase Tienda.
 * Representa la tienda con su inventario, cola de clientes,
 * ubicación propia y el grafo de rutas de entrega.
 */
public class Tienda {

    private ArbolProductos inventario;
    private ColaClientes colaClientes;
    private Grafo grafo;
    private String ubicacion; // Ubicación fija de la tienda en el grafo

    /**
     * Constructor de Tienda.
     * Inicializa el inventario, la cola de clientes y el grafo de rutas.
     * La tienda se ubica en "Tienda Central" por defecto, vértice predefinido en el grafo.
     */
    public Tienda() {
        inventario    = new ArbolProductos();
        colaClientes  = new ColaClientes();
        grafo         = new Grafo();          // el grafo ya carga el mapa base
        ubicacion     = "Tienda Central";     // ubicación fija de la tienda
    }

    public ArbolProductos getInventario()   { return inventario; }
    public ColaClientes getColaClientes()   { return colaClientes; }
    public Grafo getGrafo()                 { return grafo; }
    public String getUbicacion()            { return ubicacion; }

    /**
     * Atiende al siguiente cliente de la cola.
     * Imprime la factura de su carrito y calcula el camino más corto
     * entre su ubicación y la de la tienda mediante el algoritmo de Dijkstra.
     *
     * Verifica que la ubicación del cliente esté conectada al grafo antes de proceder.
     * Si la ubicación está aislada, rechaza la operación y mantiene al cliente en cola.
     */
    public void atenderCliente() {
        if (colaClientes.estaVacia()) {
            System.out.println("No hay clientes en la cola.");
            return;
        }

        // Ver al siguiente cliente sin sacarlo aún para verificar conectividad
        Cliente cliente = colaClientes.verSiguiente();

        // Verificar que la ubicación del cliente esté conectada en el grafo
        if (!grafo.estaConectado(cliente.getUbicacion())) {
            System.out.println("\n[ERROR] No se puede atender a '" + cliente.getNombre() +
                    "' porque su ubicación '" + cliente.getUbicacion() +
                    "' está desconectada del mapa de entregas.");
            System.out.println("Agregue aristas a esa ubicación antes de continuar.");
            return;
        }

        // Si la ubicación está conectada, proceder a atender
        cliente = colaClientes.atenderSiguiente();

        System.out.println("\n========================================");
        System.out.println("       FACTURA - " + cliente.getNombre());
        System.out.println("========================================");
        cliente.getCarrito().imprimirLista();

        // Calcular y mostrar total
        double total = 0;
        NodoProducto actual = cliente.getCarrito().getCabeza();

        System.out.println("\n-- Actualizando inventario --");
        while (actual != null) {
            total += actual.getPrecio() * actual.getCantidad();
            inventario.descontarOEliminar(actual.getNombre(), actual.getCantidad());
            actual = actual.getSiguiente();
        }

        System.out.println("\nTotal a pagar: $" + String.format("%.2f", total));

        // Calcular ruta de entrega con Dijkstra
        System.out.println("\n-- Ruta de entrega --");
        System.out.println("Origen : " + cliente.getUbicacion());
        System.out.println("Destino: " + ubicacion);

        Grafo.ResultadoDijkstra resultado = grafo.dijkstra(cliente.getUbicacion(), ubicacion);

        if (resultado != null) {
            System.out.println(resultado);
        } else {
            System.out.println("No se encontró un camino entre las ubicaciones.");
        }

        System.out.println("========================================\n");
    }
}
