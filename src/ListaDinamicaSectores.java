import java.util.Arrays;

public class ListaDinamicaSectores {
    private SectorRegistro[] elementos;
    private int tamanio;

    public ListaDinamicaSectores(int capacidadInicial) {
        if (capacidadInicial <= 0) {
            throw new IllegalArgumentException("Capacidad inicial debe ser > 0");
        }
        this.elementos = new SectorRegistro[capacidadInicial];
        this.tamanio = 0;
    }

    public void agregar(SectorRegistro sector) {
        asegurarCapacidad();
        elementos[tamanio] = sector;
        tamanio++;
    }

    public SectorRegistro obtener(int indice) {
        validarIndice(indice);
        return elementos[indice];
    }

    public int tamanio() {
        return tamanio;
    }

    public int capacidadActual() {
        return elementos.length;
    }

    private void asegurarCapacidad() {
        if (tamanio == elementos.length) {
            int nuevaCapacidad = elementos.length * 2;
            elementos = Arrays.copyOf(elementos, nuevaCapacidad);
        }
    }

    private void validarIndice(int indice) {
        if (indice < 0 || indice >= tamanio) {
            throw new IndexOutOfBoundsException("Indice fuera de rango: " + indice);
        }
    }
}