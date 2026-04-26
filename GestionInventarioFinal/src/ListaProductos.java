/**
 * Clase ListaProductos.
 * Representa la estructura de datos dinámica implementada
 * como una lista enlazada simple para almacenar productos.
 */
public class ListaProductos{

    private NodoProducto cabeza;  // Primer nodo de la lista
    private int tamanio;          // Tamaño de la lista

    public ListaProductos() {
        cabeza = null;
        tamanio = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    // =========================
    // GETTER PÚBLICO PARA CABEZA
    // =========================
    public NodoProducto getCabeza() {
        return cabeza;
    }

    // =========================
    // Operaciones de inserción
    // =========================
    public void insertarAlInicio(NodoProducto nodo) {
        nodo.setSiguiente(cabeza);
        cabeza = nodo;
        tamanio++;
    }

    public void insertarAlFinal(NodoProducto nodo) {
        if (estaVacia()) {
            cabeza = nodo;
        } else {
            NodoProducto actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nodo);
        }
        tamanio++;
    }

    // =========================
    // Operaciones de búsqueda
    // =========================
    public NodoProducto buscarPorNombre(String nombre) {
        NodoProducto actual = cabeza;
        while (actual != null) {
            if (actual.getNombre().equalsIgnoreCase(nombre)) {
                return actual;
            }
            actual = actual.getSiguiente();
        }
        return null;
    }

    // =========================
    // Operaciones de modificación
    // =========================
    public boolean modificarProducto(String nombre, String nuevoNombre, double nuevoPrecio,
                                     String nuevaCategoria, int nuevaCantidad) {
        NodoProducto nodo = buscarPorNombre(nombre);
        if (nodo == null) {
            System.out.println("Producto no encontrado.");
            return false;
        }

        if (nuevoNombre != null && !nuevoNombre.isBlank())
            nodo.setNombre(nuevoNombre);

        if (nuevoPrecio > 0)
            nodo.setPrecio(nuevoPrecio);

        if (nuevaCategoria != null && !nuevaCategoria.isBlank())
            nodo.setCategoria(nuevaCategoria);

        if (nuevaCantidad >= 0)
            nodo.setCantidad(nuevaCantidad);

        System.out.println("Producto modificado correctamente.");
        return true;
    }

    public boolean agregarImagenAProducto(String nombre, String rutaImagen) {
        NodoProducto nodo = buscarPorNombre(nombre);
        if (nodo == null) {
            System.out.println("Producto no encontrado.");
            return false;
        }

        nodo.agregarImagen(rutaImagen);
        System.out.println("Imagen agregada al producto.");
        return true;
    }

    // =========================
    // Operaciones de eliminación
    // =========================
    public NodoProducto eliminarAlInicio() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return null;
        }

        NodoProducto eliminado = cabeza;
        cabeza = cabeza.getSiguiente();
        tamanio--;
        System.out.println("Producto eliminado del inicio.");
        return eliminado;
    }

    public NodoProducto eliminarAlFinal() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return null;
        }

        NodoProducto eliminado;

        if (cabeza.getSiguiente() == null) {
            eliminado = cabeza;
            cabeza = null;
        } else {
            NodoProducto actual = cabeza;
            while (actual.getSiguiente().getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            eliminado = actual.getSiguiente();
            actual.setSiguiente(null);
        }

        tamanio--;
        System.out.println("Producto eliminado del final.");
        return eliminado;
    }

    public boolean eliminarPorNombre(String nombre) {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return false;
        }

        if (cabeza.getNombre().equalsIgnoreCase(nombre)) {
            eliminarAlInicio();
            return true;
        }

        NodoProducto actual = cabeza;
        while (actual.getSiguiente() != null) {
            if (actual.getSiguiente().getNombre().equalsIgnoreCase(nombre)) {
                actual.setSiguiente(actual.getSiguiente().getSiguiente());
                tamanio--;
                System.out.println("Producto eliminado.");
                return true;
            }
            actual = actual.getSiguiente();
        }

        System.out.println("Producto no encontrado.");
        return false;
    }

    // =========================
    // Otras operaciones auxiliares
    // =========================
    public void vaciar() {
        cabeza = null;
        tamanio = 0;
        System.out.println("Lista vaciada.");
    }

    public void imprimirLista() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }

        NodoProducto actual = cabeza;
        int posicion = 1;
        while (actual != null) {
            System.out.println("\nProducto " + posicion + ":");
            System.out.println(actual.toString());
            actual = actual.getSiguiente();
            posicion++;
        }
    }

    /**
     * Método que calcula el total de todos los productos en la lista.
     * Útil para facturas de clientes.
     */
    public double calcularTotal() {
        double total = 0;
        NodoProducto actual = cabeza;
        while (actual != null) {
            total += actual.getPrecio() * actual.getCantidad();
            actual = actual.getSiguiente();
        }
        return total;
    }
}
