public class ArbolBusquedaSectores {
    private static class Nodo {
        SectorRegistro dato;
        Nodo izquierdo;
        Nodo derecho;

        Nodo(SectorRegistro dato) {
            this.dato = dato;
        }
    }

    private Nodo raiz;
    private int tamanio;

    public void insertar(SectorRegistro sector) {
        if (sector == null) {
            throw new IllegalArgumentException("El sector no puede ser nulo.");
        }
        raiz = insertarRec(raiz, sector);
    }

    private Nodo insertarRec(Nodo actual, SectorRegistro sector) {
        if (actual == null) {
            tamanio++;
            return new Nodo(sector);
        }
        int comparacion = sector.getCodigo().compareTo(actual.dato.getCodigo());
        if (comparacion < 0) {
            actual.izquierdo = insertarRec(actual.izquierdo, sector);
        } else if (comparacion > 0) {
            actual.derecho = insertarRec(actual.derecho, sector);
        } else {
            actual.dato = sector; // reemplaza manteniendo la misma clave
        }
        return actual;
    }

    public SectorRegistro buscar(String codigo) {
        if (codigo == null) {
            return null;
        }
        Nodo actual = raiz;
        while (actual != null) {
            int comparacion = codigo.compareTo(actual.dato.getCodigo());
            if (comparacion == 0) {
                return actual.dato;
            }
            actual = comparacion < 0 ? actual.izquierdo : actual.derecho;
        }
        return null;
    }

    public void imprimirEnOrden() {
        imprimirEnOrdenRec(raiz);
    }

    private void imprimirEnOrdenRec(Nodo actual) {
        if (actual == null) {
            return;
        }
        imprimirEnOrdenRec(actual.izquierdo);
        System.out.println("  [BST] " + actual.dato);
        imprimirEnOrdenRec(actual.derecho);
    }

    public int tamanio() {
        return tamanio;
    }
}