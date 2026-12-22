public class ListaDobleSectores {
    private static class Nodo {
        SectorRegistro dato;
        Nodo anterior;
        Nodo siguiente;

        Nodo(SectorRegistro dato) {
            this.dato = dato;
        }
    }

    private Nodo cabeza;
    private Nodo cola;
    private int tamanio;

    public void agregarAlFrente(SectorRegistro sector) {
        Nodo nuevo = new Nodo(sector);
        if (cabeza == null) {
            cabeza = cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        }
        tamanio++;
    }

    public void agregarAlFinal(SectorRegistro sector) {
        Nodo nuevo = new Nodo(sector);
        if (cola == null) {
            cabeza = cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            nuevo.anterior = cola;
            cola = nuevo;
        }
        tamanio++;
    }

    public SectorRegistro removerPrimero() {
        if (cabeza == null) {
            return null;
        }
        SectorRegistro valor = cabeza.dato;
        if (cabeza == cola) {
            cabeza = cola = null;
        } else {
            cabeza = cabeza.siguiente;
            cabeza.anterior = null;
        }
        tamanio--;
        return valor;
    }

    public int tamanio() {
        return tamanio;
    }

    public void imprimirAdelante() {
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.println("  -> " + actual.dato);
            actual = actual.siguiente;
        }
    }

    public void imprimirAtras() {
        Nodo actual = cola;
        while (actual != null) {
            System.out.println("  <- " + actual.dato);
            actual = actual.anterior;
        }
    }
}