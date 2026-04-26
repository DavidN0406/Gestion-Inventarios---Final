import java.util.*;

/**
 * Clase Grafo.
 * Implementa un grafo ponderado y no dirigido mediante lista de adyacencia.
 * Los vértices representan ubicaciones y las aristas las distancias entre ellas.
 * Incluye el algoritmo de Dijkstra para encontrar el camino más corto.
 */
public class Grafo {

    // Clase interna que representa una arista (destino + peso)
    private static class Arista {
        String destino;
        int peso;

        public Arista(String destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    // Lista de adyacencia: mapa de ubicación → lista de aristas
    private Map<String, List<Arista>> adyacencia;

    /**
     * Constructor del Grafo.
     * Inicializa la estructura y carga el mapa base con ubicaciones predefinidas.
     */
    public Grafo() {
        adyacencia = new HashMap<>();
        cargarMapaBase();
    }

    /**
     * Carga un mapa base con vértices y aristas predefinidos al arrancar el programa.
     * La Tienda se ubica en "Tienda Central".
     */
    private void cargarMapaBase() {
        // Vértices predefinidos
        agregarVertice("Tienda Central");
        agregarVertice("Zona Norte");
        agregarVertice("Zona Sur");
        agregarVertice("Zona Este");
        agregarVertice("Zona Oeste");
        agregarVertice("Centro");
        agregarVertice("Aeropuerto");

        // Aristas predefinidas (distancias en km)
        agregarArista("Tienda Central", "Centro",      5);
        agregarArista("Tienda Central", "Zona Norte",  12);
        agregarArista("Tienda Central", "Zona Sur",    8);
        agregarArista("Centro",         "Zona Este",   7);
        agregarArista("Centro",         "Zona Oeste",  6);
        agregarArista("Zona Norte",     "Aeropuerto",  10);
        agregarArista("Zona Sur",       "Zona Este",   9);
        agregarArista("Zona Oeste",     "Aeropuerto",  15);
        agregarArista("Zona Este",      "Aeropuerto",  11);
    }

    /**
     * Agrega un nuevo vértice (ubicación) al grafo.
     * Si ya existe, no hace nada.
     *
     * @param ubicacion Nombre de la ubicación.
     */
    public void agregarVertice(String ubicacion) {
        adyacencia.putIfAbsent(ubicacion, new ArrayList<>());
    }

    /**
     * Agrega una arista bidireccional con peso entre dos ubicaciones.
     * Si alguno de los vértices no existe, los crea automáticamente.
     *
     * @param origen  Nombre del vértice origen.
     * @param destino Nombre del vértice destino.
     * @param peso    Distancia entre ambas ubicaciones.
     */
    public void agregarArista(String origen, String destino, int peso) {
        agregarVertice(origen);
        agregarVertice(destino);

        adyacencia.get(origen).add(new Arista(destino, peso));
        adyacencia.get(destino).add(new Arista(origen, peso)); // no dirigido
    }

    /**
     * Verifica si una ubicación existe como vértice en el grafo.
     *
     * @param ubicacion Nombre de la ubicación.
     * @return true si existe, false si no.
     */
    public boolean existeVertice(String ubicacion) {
        return adyacencia.containsKey(ubicacion);
    }

    /**
     * Verifica si una ubicación está conectada al resto del grafo
     * mediante BFS (Búsqueda en Anchura).
     *
     * @param ubicacion Ubicación a verificar.
     * @return true si está conectada a al menos otro vértice, false si está aislada.
     */
    public boolean estaConectado(String ubicacion) {
        if (!existeVertice(ubicacion)) return false;

        // Si no tiene ninguna arista, está desconectado
        return !adyacencia.get(ubicacion).isEmpty();
    }

    /**
     * Implementación del algoritmo de Dijkstra.
     * Encuentra el camino más corto entre el origen y el destino.
     *
     * @param origen  Ubicación de partida (cliente).
     * @param destino Ubicación de llegada (tienda).
     * @return Resultado con la ruta y distancia total, o null si no hay camino.
     */
    public ResultadoDijkstra dijkstra(String origen, String destino) {
        if (!existeVertice(origen) || !existeVertice(destino)) {
            System.out.println("Una o ambas ubicaciones no existen en el grafo.");
            return null;
        }

        // Mapa de distancias mínimas
        Map<String, Integer> distancias = new HashMap<>();
        // Mapa de predecesores para reconstruir el camino
        Map<String, String> predecesores = new HashMap<>();
        // Cola de prioridad: [distancia, vértice]
        PriorityQueue<int[]> colaPrioridad = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        // Mapeo de índice numérico a nombre de vértice para la cola
        Map<String, Integer> indiceVertice = new HashMap<>();
        List<String> vertices = new ArrayList<>(adyacencia.keySet());

        for (int i = 0; i < vertices.size(); i++) {
            indiceVertice.put(vertices.get(i), i);
        }

        // Inicializar distancias como infinito
        for (String v : adyacencia.keySet()) {
            distancias.put(v, Integer.MAX_VALUE);
        }

        distancias.put(origen, 0);
        colaPrioridad.add(new int[]{0, indiceVertice.get(origen)});

        while (!colaPrioridad.isEmpty()) {
            int[] actual = colaPrioridad.poll();
            int distActual = actual[0];
            String verticeActual = vertices.get(actual[1]);

            // Si ya encontramos una ruta más corta, ignorar
            if (distActual > distancias.get(verticeActual)) continue;

            // Explorar vecinos
            for (Arista arista : adyacencia.get(verticeActual)) {
                int nuevaDist = distancias.get(verticeActual) + arista.peso;
                if (nuevaDist < distancias.get(arista.destino)) {
                    distancias.put(arista.destino, nuevaDist);
                    predecesores.put(arista.destino, verticeActual);
                    colaPrioridad.add(new int[]{nuevaDist, indiceVertice.get(arista.destino)});
                }
            }
        }

        // Verificar si hay camino
        if (distancias.get(destino) == Integer.MAX_VALUE) {
            return null; // No hay camino
        }

        // Reconstruir el camino
        List<String> camino = new ArrayList<>();
        String paso = destino;
        while (paso != null) {
            camino.add(0, paso);
            paso = predecesores.get(paso);
        }

        return new ResultadoDijkstra(camino, distancias.get(destino));
    }

    /**
     * Imprime todos los vértices y aristas del grafo.
     */
    public void imprimirGrafo() {
        System.out.println("\n=== MAPA DE UBICACIONES ===");
        for (Map.Entry<String, List<Arista>> entry : adyacencia.entrySet()) {
            System.out.print("  " + entry.getKey() + " → ");
            if (entry.getValue().isEmpty()) {
                System.out.print("[sin conexiones]");
            } else {
                for (Arista a : entry.getValue()) {
                    System.out.print(a.destino + "(" + a.peso + "km) ");
                }
            }
            System.out.println();
        }
        System.out.println("===========================");
    }

    /**
     * Clase interna que encapsula el resultado del algoritmo de Dijkstra.
     */
    public static class ResultadoDijkstra {
        private List<String> camino;
        private int distanciaTotal;

        public ResultadoDijkstra(List<String> camino, int distanciaTotal) {
            this.camino = camino;
            this.distanciaTotal = distanciaTotal;
        }

        public List<String> getCamino() { return camino; }
        public int getDistanciaTotal() { return distanciaTotal; }

        @Override
        public String toString() {
            return "Camino: " + String.join(" → ", camino) +
                    "\nDistancia total: " + distanciaTotal + " km";
        }
    }
}
