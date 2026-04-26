import java.util.LinkedList;

/**
 * Clase ColaClientes.
 * Implementa una cola de prioridad para atender clientes.
 * Los clientes con prioridad más alta son atendidos primero.
 */
public class ColaClientes {

    private LinkedList<Cliente> lista;

    public ColaClientes() {
        lista = new LinkedList<>();
    }

    /**
     * Inserta un cliente en la cola manteniendo el orden de prioridad.
     * A mayor valor de prioridad, antes es atendido.
     *
     * @param cliente Cliente a insertar.
     */
    public void insertarCliente(Cliente cliente) {
        if (lista.isEmpty()) {
            lista.add(cliente);
            return;
        }

        // Buscar posición según prioridad (mayor prioridad primero)
        int i = 0;
        for (; i < lista.size(); i++) {
            if (cliente.getPrioridad() > lista.get(i).getPrioridad()) {
                break;
            }
        }

        lista.add(i, cliente);
    }

    /**
     * Devuelve el siguiente cliente sin removerlo de la cola.
     * Útil para verificar conectividad antes de atender.
     *
     * @return El primer cliente en la cola, o null si está vacía.
     */
    public Cliente verSiguiente() {
        if (lista.isEmpty()) return null;
        return lista.getFirst();
    }

    /**
     * Atiende al siguiente cliente: lo remueve de la cola y lo devuelve.
     *
     * @return El cliente atendido, o null si la cola está vacía.
     */
    public Cliente atenderSiguiente() {
        if (lista.isEmpty()) {
            System.out.println("No hay clientes en la cola.");
            return null;
        }
        return lista.removeFirst();
    }

    public boolean estaVacia() {
        return lista.isEmpty();
    }

    /**
     * Imprime todos los clientes en espera con su orden en la cola.
     */
    public void imprimirCola() {
        if (lista.isEmpty()) {
            System.out.println("No hay clientes en la cola.");
            return;
        }
        System.out.println("\n=== Clientes en la cola ===");
        int pos = 1;
        for (Cliente c : lista) {
            System.out.println("  " + pos + ". " + c);
            pos++;
        }
        System.out.println("===========================");
    }
}
