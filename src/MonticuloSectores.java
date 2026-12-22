import java.util.ArrayList;
import java.util.List;

public class MonticuloSectores {
    // Min-heap ordenado por menor energiaPorcentaje (atencion prioritaria)
    private final List<SectorRegistro> heap = new ArrayList<>();

    public void insertar(SectorRegistro sector) {
        if (sector == null) {
            throw new IllegalArgumentException("El sector no puede ser nulo.");
        }
        heap.add(sector);
        subir(heap.size() - 1);
    }

    public SectorRegistro verMinimo() {
        return heap.isEmpty() ? null : heap.get(0);
    }

    public SectorRegistro extraerMinimo() {
        if (heap.isEmpty()) {
            return null;
        }
        SectorRegistro minimo = heap.get(0);
        SectorRegistro ultimo = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, ultimo);
            bajar(0);
        }
        return minimo;
    }

    public int tamanio() {
        return heap.size();
    }

    private void subir(int indice) {
        while (indice > 0) {
            int padre = (indice - 1) / 2;
            if (heap.get(indice).getEnergiaPorcentaje() >= heap.get(padre).getEnergiaPorcentaje()) {
                break;
            }
            intercambiar(indice, padre);
            indice = padre;
        }
    }

    private void bajar(int indice) {
        int n = heap.size();
        while (true) {
            int menor = indice;
            int izq = 2 * indice + 1;
            int der = 2 * indice + 2;

            if (izq < n && heap.get(izq).getEnergiaPorcentaje() < heap.get(menor).getEnergiaPorcentaje()) {
                menor = izq;
            }
            if (der < n && heap.get(der).getEnergiaPorcentaje() < heap.get(menor).getEnergiaPorcentaje()) {
                menor = der;
            }
            if (menor == indice) {
                break;
            }
            intercambiar(indice, menor);
            indice = menor;
        }
    }

    private void intercambiar(int i, int j) {
        SectorRegistro temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
}