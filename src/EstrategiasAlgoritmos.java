import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class EstrategiasAlgoritmos {

    // BFS sobre grafo de adyacencia de codigos de sector
    public List<String> bfs(Map<String, List<String>> grafo, String inicio) {
        List<String> orden = new ArrayList<>();
        if (grafo == null || !grafo.containsKey(inicio)) {
            return orden;
        }
        Set<String> visitados = new HashSet<>();
        Queue<String> cola = new ArrayDeque<>();
        visitados.add(inicio);
        cola.offer(inicio);

        while (!cola.isEmpty()) {
            String actual = cola.poll();
            orden.add(actual);
            for (String vecino : grafo.getOrDefault(actual, List.of())) {
                if (visitados.add(vecino)) {
                    cola.offer(vecino);
                }
            }
        }
        return orden;
    }

    // DFS recursivo sobre grafo de adyacencia
    public List<String> dfs(Map<String, List<String>> grafo, String inicio) {
        List<String> orden = new ArrayList<>();
        if (grafo == null || !grafo.containsKey(inicio)) {
            return orden;
        }
        dfsRec(grafo, inicio, new HashSet<>(), orden);
        return orden;
    }

    private void dfsRec(Map<String, List<String>> grafo, String actual, Set<String> visitados, List<String> orden) {
        visitados.add(actual);
        orden.add(actual);
        for (String vecino : grafo.getOrDefault(actual, List.of())) {
            if (!visitados.contains(vecino)) {
                dfsRec(grafo, vecino, visitados, orden);
            }
        }
    }

    // Backtracking: genera combinaciones de tamanio k de sectores
    public List<List<String>> combinacionesSectores(List<SectorRegistro> sectores, int k) {
        List<List<String>> resultado = new ArrayList<>();
        if (sectores == null || k <= 0 || k > sectores.size()) {
            return resultado;
        }
        backtrackCombinaciones(sectores, k, 0, new ArrayList<>(), resultado);
        return resultado;
    }

    private void backtrackCombinaciones(
            List<SectorRegistro> sectores,
            int k,
            int inicio,
            List<String> actual,
            List<List<String>> resultado
    ) {
        if (actual.size() == k) {
            resultado.add(new ArrayList<>(actual));
            return;
        }
        for (int i = inicio; i < sectores.size(); i++) {
            actual.add(sectores.get(i).getCodigo());
            backtrackCombinaciones(sectores, k, i + 1, actual, resultado);
            actual.remove(actual.size() - 1);
        }
    }

    // Greedy: selecciona la mayor cantidad de sectores dentro de un presupuesto de energia
    public List<SectorRegistro> seleccionarSectoresGreedy(List<SectorRegistro> sectores, int presupuestoEnergia) {
        List<SectorRegistro> ordenados = new ArrayList<>(sectores);
        ordenados.sort(Comparator.comparingInt(SectorRegistro::getEnergiaPorcentaje));

        List<SectorRegistro> seleccionados = new ArrayList<>();
        int acumulado = 0;
        for (SectorRegistro sector : ordenados) {
            if (acumulado + sector.getEnergiaPorcentaje() <= presupuestoEnergia) {
                seleccionados.add(sector);
                acumulado += sector.getEnergiaPorcentaje();
            }
        }
        return seleccionados;
    }

    // Dynamic Programming (0/1 Knapsack tabular): maxima energia acumulable sin superar capacidad
    public int maximaEnergiaDP(List<SectorRegistro> sectores, int capacidad) {
        if (sectores == null || sectores.isEmpty() || capacidad <= 0) {
            return 0;
        }
        int n = sectores.size();
        int[] dp = new int[capacidad + 1];

        for (SectorRegistro sector : sectores) {
            int costo = sector.getEnergiaPorcentaje();
            int valor = sector.getEnergiaPorcentaje();
            for (int cap = capacidad; cap >= costo; cap--) {
                dp[cap] = Math.max(dp[cap], dp[cap - costo] + valor);
            }
        }
        return dp[capacidad];
    }

    public static Map<String, List<String>> grafoMuestra() {
        Map<String, List<String>> grafo = new LinkedHashMap<>();
        grafo.put("SECTOR-A", List.of("SECTOR-B", "SECTOR-C"));
        grafo.put("SECTOR-B", List.of("SECTOR-URG"));
        grafo.put("SECTOR-C", List.of("SECTOR-URG"));
        grafo.put("SECTOR-URG", List.of());
        return grafo;
    }
}