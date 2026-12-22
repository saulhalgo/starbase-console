public enum ModoOperacion {
    PATRULLA(1, "Escaneo perimetral activo"),
    EXPLORACION(2, "Telemetria de sector habilitada"),
    EMERGENCIA(3, "Contencion y baliza de auxilio");

    private final int codigo;
    private final String protocolo;

    ModoOperacion(int codigo, String protocolo) {
        this.codigo = codigo;
        this.protocolo = protocolo;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getProtocolo() {
        return protocolo;
    }

    public static ModoOperacion desdeCodigo(int codigo) {
        for (ModoOperacion modo : values()) {
            if (modo.codigo == codigo) {
                return modo;
            }
        }
        return null;
    }
}