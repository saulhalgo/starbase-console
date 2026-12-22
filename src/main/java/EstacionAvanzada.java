public class EstacionAvanzada extends EstacionEspacial {
    private int modulosCientificos;

    public EstacionAvanzada() {
        super();
        this.modulosCientificos = 1;
    }

    public EstacionAvanzada(
            String nombre,
            int tripulantesActivos,
            int tripulacionMinima,
            double combustiblePorcentaje,
            int modulosCientificos
    ) {
        super(nombre, tripulantesActivos, tripulacionMinima, combustiblePorcentaje);
        setModulosCientificos(modulosCientificos);
    }

    public int getModulosCientificos() {
        return modulosCientificos;
    }

    public void setModulosCientificos(int modulosCientificos) {
        if (modulosCientificos < 0) {
            System.out.println("Aviso: modulos cientificos no puede ser negativo. Se ajusta a 0.");
            this.modulosCientificos = 0;
            return;
        }
        this.modulosCientificos = modulosCientificos;
    }

    public double calcularCombustibleRestante(double consumoBase, double consumoExtraModulos) {
        return calcularCombustibleRestante(consumoBase + consumoExtraModulos);
    }

    @Override
    public void mostrarTelemetria(double consumoPorSalto, String protocoloActivo) {
        super.mostrarTelemetria(consumoPorSalto, protocoloActivo);
        System.out.println("Modulos cientificos activos: " + this.modulosCientificos);
    }
}