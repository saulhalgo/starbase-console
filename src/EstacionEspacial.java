public class EstacionEspacial implements ReportableTelemetria {
    private String nombre;
    private int tripulantesActivos;
    private int tripulacionMinima;
    private double combustiblePorcentaje;

    public EstacionEspacial() {
        this("STARBASE-01", 0, 1, 0.0);
    }

    public EstacionEspacial(
            String nombre,
            int tripulantesActivos,
            int tripulacionMinima,
            double combustiblePorcentaje
    ) {
        setNombre(nombre);
        setTripulacionMinima(tripulacionMinima);
        setTripulantesActivos(tripulantesActivos);
        setCombustiblePorcentaje(combustiblePorcentaje);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            this.nombre = "STARBASE-SIN-NOMBRE";
            return;
        }
        this.nombre = nombre.trim();
    }

    public int getTripulantesActivos() {
        return tripulantesActivos;
    }

    public void setTripulantesActivos(int tripulantesActivos) {
        if (tripulantesActivos < 0) {
            System.out.println("Aviso: tripulantes activos no puede ser negativo. Se ajusta a 0.");
            this.tripulantesActivos = 0;
            return;
        }
        this.tripulantesActivos = tripulantesActivos;
    }

    public int getTripulacionMinima() {
        return tripulacionMinima;
    }

    public void setTripulacionMinima(int tripulacionMinima) {
        if (tripulacionMinima < 1) {
            System.out.println("Aviso: tripulacion minima debe ser al menos 1. Se ajusta a 1.");
            this.tripulacionMinima = 1;
            return;
        }
        this.tripulacionMinima = tripulacionMinima;
    }

    public double getCombustiblePorcentaje() {
        return combustiblePorcentaje;
    }

    public void setCombustiblePorcentaje(double combustiblePorcentaje) {
        if (combustiblePorcentaje < 0.0) {
            System.out.println("Aviso: combustible debajo de 0%. Se ajusta a 0.0%.");
            this.combustiblePorcentaje = 0.0;
            return;
        }
        if (combustiblePorcentaje > 100.0) {
            System.out.println("Aviso: combustible sobre 100%. Se ajusta a 100.0%.");
            this.combustiblePorcentaje = 100.0;
            return;
        }
        this.combustiblePorcentaje = combustiblePorcentaje;
    }

    @Override
    public double calcularCombustibleRestante(double consumo) {
        double restante = this.combustiblePorcentaje - consumo;
        return Math.max(0.0, restante);
    }

    @Override
    public String evaluarEstadoMision(double combustibleRestante) {
        if (this.tripulantesActivos < this.tripulacionMinima) {
            return "RETENIDO (tripulacion insuficiente)";
        } else if (combustibleRestante < 20.0) {
            return "REPOSTAR (combustible bajo)";
        }
        return "AUTORIZADO";
    }

    @Override
    public void mostrarTelemetria(double consumoPorSalto, String protocoloActivo) {
        double combustibleRestante = calcularCombustibleRestante(consumoPorSalto);
        String estadoMision = evaluarEstadoMision(combustibleRestante);

        System.out.println("\n=== REPORTE DE TELEMETRIA ===");
        System.out.println("Estacion: " + this.nombre);
        System.out.println("Tripulantes activos: " + this.tripulantesActivos);
        System.out.println("Tripulacion minima: " + this.tripulacionMinima);
        System.out.println("Combustible inicial: " + this.combustiblePorcentaje + "%");
        System.out.println("Combustible restante: " + combustibleRestante + "%");
        System.out.println("Estado de mision: " + estadoMision);
        System.out.println("Protocolo: " + protocoloActivo);
    }
}