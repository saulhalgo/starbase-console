# STARBASE CONSOLE

Proyecto de consola en Java (`starbase-console`) desarrollado con el build system de IntelliJ IDEA y JDK 17[cite: 2, 3, 5, 8]. Se mantiene separado de **STARBASE DESKTOP** y **STARBASE WEB**[cite: 2, 3, 5, 6, 7, 8].

## Estado actual (Etapas 01 a 06)
- Dominio y POO: `Main`, `SectorRegistro`, `EstacionEspacial`, `EstacionAvanzada`, `ModoOperacion`, `ReportableTelemetria`, `ResumenLectura`, `TelemetriaInvalidaException`[cite: 2, 3, 7, 8].
- Estructuras de datos: `ListaDinamicaSectores`, `ListaDobleSectores`, `BufferCircularSectores`, `MapaHashSectores`, `ArbolBusquedaSectores`, `MonticuloSectores`, `GrafoSectores`[cite: 2, 7, 8].
- Algoritmos y análisis: `AnalizadorComplejidad`, `AlgoritmosSectores`, `PatronesAlgoritmos`, `EstrategiasAlgoritmos`[cite: 2, 8].

## Ejecución
1. Abrir el proyecto en IntelliJ IDEA con JDK 17 configurado[cite: 2, 5, 8].
2. Ejecutar `Main.java` (`Shift + F10`)[cite: 2, 3, 7, 8].

## Control de versiones
- El historial de Git y las ramas se gestionan desde CMD en la raíz del proyecto (`F:\starbase-console`)[cite: 2, 4, 8].
- `out/`, `.idea/` y `datos-starbase/` quedan fuera del seguimiento mediante `.gitignore`[cite: 2, 4].