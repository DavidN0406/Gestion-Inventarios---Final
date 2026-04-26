import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * Clase principal del sistema de gestión de inventario.
 * Versión final que incluye:
 * - Inventario en árbol binario de búsqueda (ArbolProductos)
 * - Clientes con carrito de compras (ListaProductos)
 * - Cola de prioridad de clientes (ColaClientes)
 * - Grafo ponderado no dirigido con Dijkstra para rutas de entrega
 */
public class Main {

    private static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    // Instancia única de la tienda (contiene inventario, cola y grafo)
    private static Tienda tienda = new Tienda();

    public static void main(String[] args) {
        System.out.println("Bienvenido al Sistema de Gestión de Inventario.");
        System.out.println("Tienda ubicada en: " + tienda.getUbicacion());
        menu();
    }

    /**
     * Menú principal del sistema con todas las opciones disponibles.
     */
    public static void menu() {

        int opcion = 0;

        do {
            try {
                System.out.println("\n╔══════════════════════════════════════════╗");
                System.out.println("║   SISTEMA DE GESTIÓN DE INVENTARIO       ║");
                System.out.println("╠══════════════════════════════════════════╣");
                System.out.println("║  -- Inventario --                        ║");
                System.out.println("║  1. Insertar producto al inventario      ║");
                System.out.println("║  2. Mostrar inventario                   ║");
                System.out.println("╠══════════════════════════════════════════╣");
                System.out.println("║  -- Clientes --                          ║");
                System.out.println("║  3. Crear cliente y llenar carrito       ║");
                System.out.println("║  4. Atender siguiente cliente            ║");
                System.out.println("║  5. Mostrar cola de clientes             ║");
                System.out.println("╠══════════════════════════════════════════╣");
                System.out.println("║  -- Grafo de Entregas --                 ║");
                System.out.println("║  6. Insertar nueva ubicación (vértice)   ║");
                System.out.println("║  7. Insertar conexión entre ubicaciones  ║");
                System.out.println("║  8. Mostrar mapa de ubicaciones          ║");
                System.out.println("║  9. Calcular ruta entre dos ubicaciones  ║");
                System.out.println("╠══════════════════════════════════════════╣");
                System.out.println("║  0. Salir                                ║");
                System.out.println("╚══════════════════════════════════════════╝");
                System.out.print("Seleccione una opción: ");

                opcion = Integer.parseInt(br.readLine());

                switch (opcion) {

                    case 1:
                        insertarProductoInventario();
                        break;

                    case 2:
                        System.out.println("\n=== Inventario (orden alfabético) ===");
                        tienda.getInventario().imprimirInOrder();
                        break;

                    case 3:
                        crearClienteYCarrito();
                        break;

                    case 4:
                        tienda.atenderCliente();
                        break;

                    case 5:
                        tienda.getColaClientes().imprimirCola();
                        break;

                    case 6:
                        insertarVertice();
                        break;

                    case 7:
                        insertarArista();
                        break;

                    case 8:
                        tienda.getGrafo().imprimirGrafo();
                        break;

                    case 9:
                        calcularRuta();
                        break;

                    case 0:
                        System.out.println("Saliendo del sistema. ¡Hasta pronto!");
                        break;

                    default:
                        System.out.println("Opción inválida. Intente de nuevo.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número válido.");
            } catch (IOException e) {
                System.out.println("Error de entrada de datos.");
            }

        } while (opcion != 0);
    }

    // ===================================================
    // Métodos de gestión de inventario
    // ===================================================

    /**
     * Solicita los datos de un producto y lo agrega al inventario (árbol BST).
     */
    private static void insertarProductoInventario() throws IOException {
        System.out.println("\n-- Insertar producto al inventario --");

        System.out.print("Nombre del producto: ");
        String nombre = br.readLine();

        System.out.print("Precio: ");
        double precio = Double.parseDouble(br.readLine());

        System.out.print("Categoría: ");
        String categoria = br.readLine();

        System.out.print("Fecha de vencimiento (Enter si no aplica): ");
        String fecha = br.readLine();
        if (fecha.isBlank()) fecha = null;

        System.out.print("Cantidad en stock: ");
        int cantidad = Integer.parseInt(br.readLine());

        Producto producto = new Producto(nombre, precio, categoria, fecha, cantidad);
        tienda.getInventario().insertar(producto);

        System.out.println("Producto '" + nombre + "' agregado al inventario.");
    }

    // ===================================================
    // Métodos de gestión de clientes
    // ===================================================

    /**
     * Crea un cliente con su ubicación, asigna prioridad y llena su carrito
     * desde el inventario. Al insertarlo en la cola, su ubicación se agrega
     * automáticamente al grafo como nuevo vértice.
     */
    private static void crearClienteYCarrito() throws IOException {
        System.out.println("\n-- Crear cliente y llenar carrito --");

        System.out.print("Nombre del cliente: ");
        String nombre = br.readLine();

        System.out.print("Prioridad (1=básico, 2=afiliado, 3=premium): ");
        int prioridad = Integer.parseInt(br.readLine());

        // Mostrar ubicaciones disponibles en el grafo
        tienda.getGrafo().imprimirGrafo();
        System.out.print("Ubicación del cliente (debe existir en el mapa o se agregará como nueva): ");
        String ubicacion = br.readLine();

        // Crear cliente con su ubicación
        Cliente cliente = new Cliente(nombre, prioridad, ubicacion);

        // Agregar la ubicación del cliente al grafo automáticamente si no existe
        if (!tienda.getGrafo().existeVertice(ubicacion)) {
            tienda.getGrafo().agregarVertice(ubicacion);
            System.out.println("ℹ Ubicación '" + ubicacion + "' agregada al mapa automáticamente.");
            System.out.println("  AVISO: La ubicación está desconectada. Agregue aristas para poder atender al cliente.");
        }

        // Llenar el carrito del cliente
        boolean agregarMas = true;
        while (agregarMas) {
            System.out.print("\nNombre del producto a agregar al carrito: ");
            String nombreProducto = br.readLine();

            Producto producto = tienda.getInventario().buscar(nombreProducto);
            if (producto != null) {
                System.out.print("Cantidad a agregar: ");
                int cant = Integer.parseInt(br.readLine());

                // Validar que haya stock suficiente
                if (cant > producto.getCantidad()) {
                    System.out.println("Stock insuficiente. Disponible: " + producto.getCantidad());
                } else {
                    NodoProducto nodo = new NodoProducto(
                            producto.getNombre(),
                            producto.getPrecio(),
                            producto.getCategoria(),
                            producto.getFechaVencimiento(),
                            cant
                    );
                    cliente.getCarrito().insertarAlFinal(nodo);
                    System.out.println("Producto agregado al carrito.");
                }

                System.out.print("¿Desea agregar otro producto? (s/n): ");
                String resp = br.readLine();
                agregarMas = resp.equalsIgnoreCase("s");
            } else {
                System.out.println("Producto no encontrado en el inventario.");
                System.out.print("¿Desea intentar con otro producto? (s/n): ");
                String resp = br.readLine();
                agregarMas = resp.equalsIgnoreCase("s");
            }
        }

        // Agregar cliente a la cola de prioridad
        tienda.getColaClientes().insertarCliente(cliente);
        System.out.println("\nCliente '" + nombre + "' agregado a la cola de atención.");
    }

    // ===================================================
    // Métodos de gestión del grafo
    // ===================================================

    /**
     * Inserta un nuevo vértice (ubicación) en el grafo.
     */
    private static void insertarVertice() throws IOException {
        System.out.println("\n-- Insertar nueva ubicación al mapa --");
        System.out.print("Nombre de la ubicación: ");
        String ubicacion = br.readLine();

        if (tienda.getGrafo().existeVertice(ubicacion)) {
            System.out.println("La ubicación '" + ubicacion + "' ya existe en el mapa.");
        } else {
            tienda.getGrafo().agregarVertice(ubicacion);
            System.out.println("Ubicación '" + ubicacion + "' agregada al mapa.");
        }
    }

    /**
     * Inserta una nueva arista (conexión con distancia) entre dos ubicaciones del grafo.
     */
    private static void insertarArista() throws IOException {
        System.out.println("\n-- Insertar conexión entre ubicaciones --");
        tienda.getGrafo().imprimirGrafo();

        System.out.print("Ubicación de origen: ");
        String origen = br.readLine();

        System.out.print("Ubicación de destino: ");
        String destino = br.readLine();

        System.out.print("Distancia entre ambas (km): ");
        int peso = Integer.parseInt(br.readLine());

        tienda.getGrafo().agregarArista(origen, destino, peso);
        System.out.println("Conexión agregada: " + origen + " ↔ " + destino + " (" + peso + " km)");
    }

    /**
     * Calcula y muestra la ruta más corta entre dos ubicaciones usando Dijkstra.
     */
    private static void calcularRuta() throws IOException {
        System.out.println("\n-- Calcular ruta más corta --");
        tienda.getGrafo().imprimirGrafo();

        System.out.print("Ubicación de origen: ");
        String origen = br.readLine();

        System.out.print("Ubicación de destino: ");
        String destino = br.readLine();

        Grafo.ResultadoDijkstra resultado = tienda.getGrafo().dijkstra(origen, destino);

        if (resultado != null) {
            System.out.println("\n" + resultado);
        } else {
            System.out.println("No existe camino entre '" + origen + "' y '" + destino + "'.");
        }
    }
}