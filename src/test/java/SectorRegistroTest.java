import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SectorRegistroTest {

    @Test
    void normalizaCodigoYLimitaEnergiaEntre0Y100() {
        SectorRegistro alto = new SectorRegistro("  sector-a ", 150);
        SectorRegistro bajo = new SectorRegistro("sector-b", -10);

        assertEquals("SECTOR-A", alto.getCodigo());
        assertEquals(100, alto.getEnergiaPorcentaje());
        assertEquals(0, bajo.getEnergiaPorcentaje());
    }

    @Test
    void ordenNaturalComparaPorCodigo() {
        SectorRegistro a = new SectorRegistro("SECTOR-A", 95);
        SectorRegistro b = new SectorRegistro("SECTOR-B", 82);

        assertTrue(a.compareTo(b) < 0);
    }
}