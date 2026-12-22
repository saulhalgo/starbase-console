import java.util.LinkedList;

public class MapaHashSectores {
    private static class Entrada {
        final String clave;
        SectorRegistro valor;

        Entrada(String clave, SectorRegistro valor) {
            this.clave = clave;
            this.valor = valor;
        }
    }

    private LinkedList<Entrada>[] cubos;
    private int tamanio;
    private static final double FACTOR_CARGA_MAX = 0.75;

    @SuppressWarnings("unchecked")
    public MapaHashSectores(int capacidadInicial) {
        if (capacidadInicial <= 0) {
            throw new IllegalArgumentException("La capacidad inicial debe ser mayor que 0.");
        }
        this.cubos = new LinkedList[capacidadInicial];
        this.tamanio = 0;
    }

    public void poner(String clave, SectorRegistro valor) {
        if (clave == null || clave.isBlank()) {
            throw new IllegalArgumentException("La clave del sector no puede estar vacia.");
        }
        if ((double) (tamanio + 1) / cubos.length > FACTOR_CARGA_MAX) {
            redimensionar();
        }
        int indice = indiceCubo(clave, cubos.length);
        if (cubos[indice] == null) {
            cubos[indice] = new LinkedList<>();
        }
        for (Entrada entrada : cubos[indice]) {
            if (entrada.clave.equals(clave)) {
                entrada.valor = valor;
                return;
            }
        }
        cubos[indice].add(new Entrada(clave, valor));
        tamanio++;
    }

    public SectorRegistro obtener(String clave) {
        if (clave == null) {
            return null;
        }
        int indice = indiceCubo(clave, cubos.length);
        LinkedList<Entrada> cubo = cubos[indice];
        if (cubo == null) {
            return null;
        }
        for (Entrada entrada : cubo) {
            if (entrada.clave.equals(clave)) {
                return entrada.valor;
            }
        }
        return null;
    }

    public boolean eliminar(String clave) {
        if (clave == null) {
            return false;
        }
        int indice = indiceCubo(clave, cubos.length);
        LinkedList<Entrada> cubo = cubos[indice];
        if (cubo == null) {
            return false;
        }
        var iterador = cubo.iterator();
        while (iterador.hasNext()) {
            Entrada entrada = iterador.next();
            if (entrada.clave.equals(clave)) {
                iterador.remove();
                tamanio--;
                return true;
            }
        }
        return false;
    }

    public int tamanio() {
        return tamanio;
    }

    public int capacidadCubos() {
        return cubos.length;
    }

    private int indiceCubo(String clave, int longitud) {
        return Math.floorMod(clave.hashCode(), longitud);
    }

    @SuppressWarnings("unchecked")
    private void redimensionar() {
        LinkedList<Entrada>[] anteriores = cubos;
        cubos = new LinkedList[anteriores.length * 2];
        tamanio = 0;
        for (LinkedList<Entrada> cubo : anteriores) {
            if (cubo != null) {
                for (Entrada entrada : cubo) {
                    poner(entrada.clave, entrada.valor);
                }
            }
        }
    }
}