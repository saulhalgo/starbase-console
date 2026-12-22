public interface ReportableTelemetria {
    double calcularCombustibleRestante(double consumo);
    String evaluarEstadoMision(double combustibleRestante);
    void mostrarTelemetria(double consumoPorSalto, String protocoloActivo);
}