import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PatronesAlgoritmos {

    // Recursividad: suma acumulada de energia con caso base
    public int sumarEnergiaRecursiva(List<SectorRegistro> sectores, int indice) {
        if (sectores == null || indice >= sectores.size()) {
            return 0;
        }
        return sectores.get(indice).getEnergiaPorcentaje() + sumarEnergiaRecursiva(sectores, indice + 1);
    }

    // Divide and Conquer: maximo de energia en rango [izq, der]
    public int maximoEnergiaDivideYVenceras(List<SectorRegistro> sectores, int izq, int der) {
        if (sectores == null || sectores.isEmpty()) {
            return -1;
        }
        if (izq == der) {
            return sectores.get(izq).getEnergiaPorcentaje();
        }
        int medio = izq + (der - izq) / 2;
        int maxIzq = maximoEnergiaDivideYVenceras(sectores, izq, medio);
        int maxDer = maximoEnergiaDivideYVenceras(sectores, medio + 1, der);
        return Math.max(maxIzq, maxDer);
    }

    // Two Pointers: en una lista ordenada por energia, verifica si existen dos con suma objetivo
    public boolean existeParSumaEnergiaOrdenada(List<SectorRegistro> ordenadosPorEnergia, int objetivo) {
        if (ordenadosPorEnergia == null || ordenadosPorEnergia.size() < 2) {
            return false;
        }
        int izq = 0;
        int der = ordenadosPorEnergia.size() - 1;
        while (izq < der) {
            int suma = ordenadosPorEnergia.get(izq).getEnergiaPorcentaje()
                    + ordenadosPorEnergia.get(der).getEnergiaPorcentaje();
            if (suma == objetivo) {
                return true;
            } else if (suma < objetivo) {
                izq++;
            } else {
                der--;
            }
        }
        return false;
    }

    // Sliding Window: suma maxima de k sectores consecutivos
    public int sumaMaximaVentana(List<SectorRegistro> sectores, int k) {
        if (sectores == null || k <= 0 || sectores.size() < k) {
            return -1;
        }
        int ventanaActual = 0;
        for (int i = 0; i < k; i++) {
            ventanaActual += sectores.get(i).getEnergiaPorcentaje();
        }
        int maxima = ventanaActual;
        for (int i = k; i < sectores.size(); i++) {
            ventanaActual += sectores.get(i).getEnergiaPorcentaje()
                    - sectores.get(i - k).getEnergiaPorcentaje();
            if (ventanaActual > maxima) {
                maxima = ventanaActual;
            }
        }
        return maxima;
    }

    // Prefix Sum: construye arreglo acumulado y consulta rango [inicio, fin] inclusivo
    public int[] construirPrefijosEnergia(List<SectorRegistro> sectores) {
        int n = sectores == null ? 0 : sectores.size();
        int[] pref = new int[n + 1];
        for (int i = 0; i < n; i++) {
            pref[i + 1] = pref[i] + sectores.get(i).getEnergiaPorcentaje();
        }
        return pref;
    }

    public int consultaRangoPrefijo(int[] pref, int inicio, int fin) {
        if (pref == null || inicio < 0 || fin >= pref.length - 1 || inicio > fin) {
            return -1;
        }
        return pref[fin + 1] - pref[inicio];
    }

    // Hashing: devuelve indices [i, j] de dos sectores cuya energia sume objetivo (o null)
    public int[] buscarParPorHashing(List<SectorRegistro> sectores, int objetivo) {
        if (sectores == null) {
            return null;
        }
        Map<Integer, Integer> vistos = new HashMap<>();
        for (int i = 0; i < sectores.size(); i++) {
            int energia = sectores.get(i).getEnergiaPorcentaje();
            int complemento = objetivo - energia;
            if (vistos.containsKey(complemento)) {
                return new int[]{vistos.get(complemento), i};
            }
            vistos.put(energia, i);
        }
        return null;
    }
}