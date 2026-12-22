public class BufferCircularSectores {
    private final SectorRegistro[] buffer;
    private int frente;
    private int fin;
    private int tamanio;

    public BufferCircularSectores(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que 0.");
        }
        this.buffer = new SectorRegistro[capacidad];
        this.frente = 0;
        this.fin = 0;
        this.tamanio = 0;
    }

    // Cola (FIFO): inserta al final
    public boolean encolar(SectorRegistro sector) {
        if (estaLlena()) {
            return false;
        }
        buffer[fin] = sector;
        fin = (fin + 1) % buffer.length;
        tamanio++;
        return true;
    }

    // Cola (FIFO) / Pila (LIFO) salida por frente
    public SectorRegistro desencolar() {
        if (estaVacia()) {
            return null;
        }
        SectorRegistro valor = buffer[frente];
        buffer[frente] = null;
        frente = (frente + 1) % buffer.length;
        tamanio--;
        return valor;
    }

    // Pila (LIFO): apila al final y desapila desde el final (comportamiento deque)
    public boolean apilar(SectorRegistro sector) {
        return encolar(sector);
    }

    public SectorRegistro desapilar() {
        if (estaVacia()) {
            return null;
        }
        fin = (fin - 1 + buffer.length) % buffer.length;
        SectorRegistro valor = buffer[fin];
        buffer[fin] = null;
        tamanio--;
        return valor;
    }

    public SectorRegistro verFrente() {
        return estaVacia() ? null : buffer[frente];
    }

    public SectorRegistro verUltimo() {
        if (estaVacia()) {
            return null;
        }
        int indiceUltimo = (fin - 1 + buffer.length) % buffer.length;
        return buffer[indiceUltimo];
    }

    public boolean estaVacia() {
        return tamanio == 0;
    }

    public boolean estaLlena() {
        return tamanio == buffer.length;
    }

    public int tamanio() {
        return tamanio;
    }

    public int capacidad() {
        return buffer.length;
    }
}