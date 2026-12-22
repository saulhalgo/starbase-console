import java.util.List;

public class AnalizadorComplejidad {

    // O(1) en tiempo, O(1) en espacio auxiliar: acceso directo al primer elemento
    public SectorRegistro obtenerPrimero(List<SectorRegistro> sectores) {
        if (sectores == null || sectores.isEmpty()) {
            return null;
        }
        return sectores.get(0);
    }

    // O(n) en tiempo, O(1) en espacio auxiliar: recorrido lineal
    public int contarEnergiaCritica(List<SectorRegistro> sectores, int umbral) {
        if (sectores == null) {
            return 0;
        }
        int contador = 0;
        for (SectorRegistro sector : sectores) {
            if (sector.getEnergiaPorcentaje() < umbral) {
                contador++;
            }
        }
        return contador;
    }

    // O(n^2) en tiempo, O(1) en espacio auxiliar: pares de comparacion
    public int contarParesMismaEnergia(List<SectorRegistro> sectores) {
        if (sectores == null) {
            return 0;
        }
        int pares = 0;
        int n = sectores.size();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (sectores.get(i).getEnergiaPorcentaje() == sectores.get(j).getEnergiaPorcentaje()) {
                    pares++;
                }
            }
        }
        return pares;
    }
}