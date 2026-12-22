import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class GrafoSectores {
    // Lista de adyacencia para rutas no dirigidas entre sectores
    private final Map<String, List<String>> adyacencia = new LinkedHashMap<>();

    // Union-Find (Disjoint Set) para componentes conexas
    private final Map<String, String> padre = new HashMap<>();
    private final Map<String, Integer> rango = new HashMap<>();

    public void agregarSector(String codigo) {
        String clave = normalizar(codigo);
        adyacencia.putIfAbsent(clave, new ArrayList<>());
        padre.putIfAbsent(clave, clave);
        rango.putIfAbsent(clave, 0);
    }

    public void conectar(String origen, String destino) {
        String u = normalizar(origen);
        String v = normalizar(destino);
        agregarSector(u);
        agregarSector(v);

        if (!adyacencia.get(u).contains(v)) {
            adyacencia.get(u).add(v);
        }
        if (!adyacencia.get(v).contains(u)) {
            adyacencia.get(v).add(u);
        }
        unir(u, v);
    }

    public List<String> recorridoBFS(String inicio) {
        String origen = normalizar(inicio);
        List<String> orden = new ArrayList<>();
        if (!adyacencia.containsKey(origen)) {
            return orden;
        }

        Set<String> visitados = new HashSet<>();
        Queue<String> cola = new ArrayDeque<>();
        visitados.add(origen);
        cola.offer(origen);

        while (!cola.isEmpty()) {
            String actual = cola.poll();
            orden.add(actual);
            for (String vecino : adyacencia.get(actual)) {
                if (visitados.add(vecino)) {
                    cola.offer(vecino);
                }
            }
        }
        return orden;
    }

    public String encontrarRaiz(String codigo) {
        String x = normalizar(codigo);
        String p = padre.get(x);
        if (p == null) {
            return null;
        }
        if (!p.equals(x)) {
            padre.put(x, encontrarRaiz(p));
        }
        return padre.get(x);
    }

    public boolean estanConectados(String origen, String destino) {
        String raizU = encontrarRaiz(origen);
        String raizV = encontrarRaiz(destino);
        return raizU != null && raizU.equals(raizV);
    }

    private void unir(String u, String v) {
        String raizU = encontrarRaiz(u);
        String raizV = encontrarRaiz(v);
        if (raizU == null || raizV == null || raizU.equals(raizV)) {
            return;
        }
        int rU = rango.get(raizU);
        int rV = rango.get(raizV);
        if (rU < rV) {
            padre.put(raizU, raizV);
        } else if (rV < rU) {
            padre.put(raizV, raizU);
        } else {
            padre.put(raizV, raizU);
            rango.put(raizU, rU + 1);
        }
    }

    private String normalizar(String codigo) {
        return codigo == null ? "" : codigo.trim().toUpperCase();
    }
}