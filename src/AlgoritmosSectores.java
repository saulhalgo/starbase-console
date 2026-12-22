import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AlgoritmosSectores {

    // Busqueda lineal O(n): no requiere orden previo
    public int busquedaLinealPorCodigo(List<SectorRegistro> sectores, String codigoObjetivo) {
        if (sectores == null || codigoObjetivo == null) {
            return -1;
        }
        String objetivo = codigoObjetivo.trim().toUpperCase();
        for (int i = 0; i < sectores.size(); i++) {
            if (sectores.get(i).getCodigo().equals(objetivo)) {
                return i;
            }
        }
        return -1;
    }

    // Busqueda binaria O(log n): requiere lista ordenada por codigo ascendente
    public int busquedaBinariaPorCodigo(List<SectorRegistro> sectoresOrdenados, String codigoObjetivo) {
        if (sectoresOrdenados == null || codigoObjetivo == null) {
            return -1;
        }
        String objetivo = codigoObjetivo.trim().toUpperCase();
        int izquierda = 0;
        int derecha = sectoresOrdenados.size() - 1;

        while (izquierda <= derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;
            int comparacion = sectoresOrdenados.get(medio).getCodigo().compareTo(objetivo);

            if (comparacion == 0) {
                return medio;
            } else if (comparacion < 0) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }
        return -1;
    }

    // Ordenamiento por insercion O(n^2) peor caso, O(1) espacio auxiliar (sobre copia)
    public List<SectorRegistro> ordenarPorEnergiaInsercion(List<SectorRegistro> origen) {
        List<SectorRegistro> copia = new ArrayList<>(origen);
        for (int i = 1; i < copia.size(); i++) {
            SectorRegistro actual = copia.get(i);
            int j = i - 1;
            while (j >= 0 && copia.get(j).getEnergiaPorcentaje() > actual.getEnergiaPorcentaje()) {
                copia.set(j + 1, copia.get(j));
                j--;
            }
            copia.set(j + 1, actual);
        }
        return copia;
    }

    // Merge Sort O(n log n) en tiempo, O(n) en espacio auxiliar (por codigo)
    public List<SectorRegistro> ordenarPorCodigoMergeSort(List<SectorRegistro> origen) {
        if (origen == null || origen.size() <= 1) {
            return origen == null ? List.of() : new ArrayList<>(origen);
        }
        int medio = origen.size() / 2;
        List<SectorRegistro> izquierda = ordenarPorCodigoMergeSort(origen.subList(0, medio));
        List<SectorRegistro> derecha = ordenarPorCodigoMergeSort(origen.subList(medio, origen.size()));
        return fusionarPorCodigo(izquierda, derecha);
    }

    private List<SectorRegistro> fusionarPorCodigo(List<SectorRegistro> izq, List<SectorRegistro> der) {
        List<SectorRegistro> resultado = new ArrayList<>(izq.size() + der.size());
        int i = 0;
        int j = 0;

        while (i < izq.size() && j < der.size()) {
            if (izq.get(i).compareTo(der.get(j)) <= 0) {
                resultado.add(izq.get(i++));
            } else {
                resultado.add(der.get(j++));
            }
        }
        while (i < izq.size()) {
            resultado.add(izq.get(i++));
        }
        while (j < der.size()) {
            resultado.add(der.get(j++));
        }
        return resultado;
    }

    public List<SectorRegistro> ordenarPorCodigoComparator(List<SectorRegistro> origen) {
        List<SectorRegistro> copia = new ArrayList<>(origen);
        copia.sort(Comparator.naturalOrder());
        return copia;
    }
}