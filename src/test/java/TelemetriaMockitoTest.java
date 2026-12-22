import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TelemetriaMockitoTest {

    @Mock
    private ReportableTelemetria unidadMock;

    @Test
    void simulaTelemetriaYVerificaLlamadas() {
        when(unidadMock.calcularCombustibleRestante(12.5)).thenReturn(75.0);
        when(unidadMock.evaluarEstadoMision(75.0)).thenReturn("AUTORIZADO");

        double restante = unidadMock.calcularCombustibleRestante(12.5);
        String estado = unidadMock.evaluarEstadoMision(restante);
        unidadMock.mostrarTelemetria(12.5, "Telemetria de sector habilitada");

        assertEquals(75.0, restante);
        assertEquals("AUTORIZADO", estado);

        verify(unidadMock, times(1)).calcularCombustibleRestante(12.5);
        verify(unidadMock, times(1)).evaluarEstadoMision(75.0);
        verify(unidadMock, times(1)).mostrarTelemetria(12.5, "Telemetria de sector habilitada");
        verifyNoMoreInteractions(unidadMock);
    }
}