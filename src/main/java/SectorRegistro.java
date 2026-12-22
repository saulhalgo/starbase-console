import java.util.Objects;

public class SectorRegistro implements Comparable<SectorRegistro> {
    private final String codigo;
    private final int energiaPorcentaje;

    public SectorRegistro(String codigo, int energiaPorcentaje) {
        this.codigo = codigo == null ? "SECTOR-SIN-CODIGO" : codigo.trim().toUpperCase();
        this.energiaPorcentaje = Math.max(0, Math.min(100, energiaPorcentaje));
    }

    public String getCodigo() {
        return codigo;
    }

    public int getEnergiaPorcentaje() {
        return energiaPorcentaje;
    }

    @Override
    public int compareTo(SectorRegistro otro) {
        return this.codigo.compareTo(otro.codigo);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SectorRegistro that)) return false;
        return energiaPorcentaje == that.energiaPorcentaje && Objects.equals(codigo, that.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo, energiaPorcentaje);
    }

    @Override
    public String toString() {
        return codigo + " (" + energiaPorcentaje + "%)";
    }
}