/**
 * Clase ArbolProductos.
 * Implementa un árbol binario de búsqueda (BST) para almacenar productos.
 * La llave del árbol es el nombre del producto.
 */
public class ArbolProductos {

    private Producto raiz;

    public ArbolProductos() {
        this.raiz = null;
    }

    /**
     * Inserta un producto en el árbol según su nombre.
     */
    public void insertar(Producto nuevo) {
        raiz = insertarRec(raiz, nuevo);
    }

    private Producto insertarRec(Producto actual, Producto nuevo) {
        if (actual == null) {
            return nuevo;
        }

        if (nuevo.getNombre().compareToIgnoreCase(actual.getNombre()) < 0) {
            actual.setIzquierda(insertarRec(actual.getIzquierda(), nuevo));
        } else {
            actual.setDerecha(insertarRec(actual.getDerecha(), nuevo));
        }

        return actual;
    }

    /**
     * Busca un producto por nombre en el árbol.
     */
    public Producto buscar(String nombre) {
        return buscarRec(raiz, nombre);
    }

    private Producto buscarRec(Producto actual, String nombre) {
        if (actual == null) return null;

        if (nombre.equalsIgnoreCase(actual.getNombre())) {
            return actual;
        } else if (nombre.compareToIgnoreCase(actual.getNombre()) < 0) {
            return buscarRec(actual.getIzquierda(), nombre);
        } else {
            return buscarRec(actual.getDerecha(), nombre);
        }
    }

    /**
     * Descuenta la cantidad comprada de un producto en el árbol.
     * Si la cantidad llega a 0, elimina el nodo del árbol.
     *
     * @param nombre   Nombre del producto.
     * @param cantidad Cantidad a descontar.
     */
    public void descontarOEliminar(String nombre, int cantidad) {
        Producto producto = buscar(nombre);
        if (producto == null) {
            System.out.println("Producto '" + nombre + "' no encontrado en inventario.");
            return;
        }

        int nuevaCantidad = producto.getCantidad() - cantidad;

        if (nuevaCantidad <= 0) {
            raiz = eliminarRec(raiz, nombre);
            System.out.println("Producto '" + nombre + "' eliminado del inventario (sin stock).");
        } else {
            producto.setCantidad(nuevaCantidad);
            System.out.println("Inventario actualizado: '" + nombre + "' - Cantidad restante: " + nuevaCantidad);
        }
    }

    /**
     * Elimina un nodo del árbol por nombre siguiendo la lógica del BST.
     * Caso 1: nodo sin hijos → se elimina directamente.
     * Caso 2: nodo con un hijo → se reemplaza por ese hijo.
     * Caso 3: nodo con dos hijos → se reemplaza por el sucesor inorden (mínimo del subárbol derecho).
     */
    private Producto eliminarRec(Producto actual, String nombre) {
        if (actual == null) return null;

        int cmp = nombre.compareToIgnoreCase(actual.getNombre());

        if (cmp < 0) {
            actual.setIzquierda(eliminarRec(actual.getIzquierda(), nombre));
        } else if (cmp > 0) {
            actual.setDerecha(eliminarRec(actual.getDerecha(), nombre));
        } else {
            // Nodo encontrado
            if (actual.getIzquierda() == null) return actual.getDerecha();
            if (actual.getDerecha() == null) return actual.getIzquierda();

            // Caso 3: tiene dos hijos — buscar sucesor inorden (mínimo del subárbol derecho)
            Producto sucesor = minimoRec(actual.getDerecha());
            actual.setNombre(sucesor.getNombre());
            actual.setPrecio(sucesor.getPrecio());
            actual.setCategoria(sucesor.getCategoria());
            actual.setFechaVencimiento(sucesor.getFechaVencimiento());
            actual.setCantidad(sucesor.getCantidad());
            actual.setDerecha(eliminarRec(actual.getDerecha(), sucesor.getNombre()));
        }

        return actual;
    }

    /**
     * Retorna el nodo con el valor mínimo (más a la izquierda) del subárbol dado.
     */
    private Producto minimoRec(Producto nodo) {
        while (nodo.getIzquierda() != null) {
            nodo = nodo.getIzquierda();
        }
        return nodo;
    }

    /**
     * Imprime los productos del árbol en orden alfabético.
     */
    public void imprimirInOrder() {
        imprimirRec(raiz);
    }

    private void imprimirRec(Producto actual) {
        if (actual != null) {
            imprimirRec(actual.getIzquierda());
            System.out.println(actual);
            imprimirRec(actual.getDerecha());
        }
    }
}
