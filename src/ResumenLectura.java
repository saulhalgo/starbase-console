public record ResumenLectura(
        double consumoPorSalto,
        ModoOperacion modoOperacion,
        double sobrecargaModulos
) {
    public ResumenLectura {
        if (consumoPorSalto < 0.0) {
            consumoPorSalto = 0.0;
        }
        if (sobrecargaModulos < 0.0) {
            sobrecargaModulos = 0.0;
        }
    }
}