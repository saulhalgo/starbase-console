import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CONFIGURACION INICIAL STARBASE CONSOLE (JAVA MODERNO) ===");
        String nombre = leerTextoNoVacio(scanner, "Nombre de la estacion (ej. STARBASE-01): ");
        int tripulantesActivos = leerEntero(scanner, "Tripulantes activos: ");
        int tripulacionMinima = leerEntero(scanner, "Tripulacion minima requerida: ");
        double combustiblePorcentaje = leerDouble(scanner, "Combustible inicial (%): ");
        int modulosCientificos = leerEntero(scanner, "Modulos cientificos activos: ");

        EstacionAvanzada estacionAvanzada = new EstacionAvanzada(
                nombre,
                tripulantesActivos,
                tripulacionMinima,
                combustiblePorcentaje,
                modulosCientificos
        );

        ReportableTelemetria unidadActiva = estacionAvanzada;

        double consumoPorSalto = leerDouble(scanner, "Consumo estimado por salto (%): ");
        ModoOperacion modoOperacion = leerModoOperacion(scanner);
        double sobrecargaModulos = 3.5;

        ResumenLectura resumen = new ResumenLectura(consumoPorSalto, modoOperacion, sobrecargaModulos);
        String protocoloActivo = obtenerProtocolo(resumen.modoOperacion());

        unidadActiva.mostrarTelemetria(resumen.consumoPorSalto(), protocoloActivo);

        double restanteConModulos = estacionAvanzada.calcularCombustibleRestante(
                resumen.consumoPorSalto(),
                resumen.sobrecargaModulos()
        );
        System.out.println("Combustible restante (con sobrecarga +" + resumen.sobrecargaModulos() + "%): " + restanteConModulos + "%");
        System.out.println("Snapshot inmutable: " + resumen);

        List<String> tripulacion = new ArrayList<>();
        int cantidadRegistro = Math.max(0, tripulantesActivos);
        for (int i = 1; i <= cantidadRegistro; i++) {
            String miembro = leerTextoNoVacio(scanner, "Nombre del tripulante #" + i + ": ");
            tripulacion.add(miembro);
        }

        LinkedList<String> bitacoraEventos = new LinkedList<>();
        bitacoraEventos.addLast("Inicio de turno en " + nombre);
        bitacoraEventos.addFirst("Chequeo de reactor completado");
        bitacoraEventos.addLast("Protocolo aplicado: " + protocoloActivo);

        Set<String> codigosHash = new HashSet<>();
        codigosHash.add("SECTOR-C");
        codigosHash.add("SECTOR-A");
        codigosHash.add("SECTOR-A");
        Set<String> codigosOrdenados = new TreeSet<>(codigosHash);

        Map<String, Integer> energiaPorSector = new TreeMap<>();
        energiaPorSector.put("SECTOR-C", 64);
        energiaPorSector.put("SECTOR-A", 95);
        energiaPorSector.put("SECTOR-B", 82);

        List<SectorRegistro> registros = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : energiaPorSector.entrySet()) {
            registros.add(new SectorRegistro(entry.getKey(), entry.getValue()));
        }
        registros.add(new SectorRegistro("SECTOR-A", 95));

        Set<SectorRegistro> registrosUnicos = new HashSet<>(registros);
        List<SectorRegistro> porEnergiaDesc = new ArrayList<>(registrosUnicos);
        porEnergiaDesc.sort(Comparator.comparingInt(SectorRegistro::getEnergiaPorcentaje).reversed());

        // Interfaces funcionales + lambdas
        Predicate<SectorRegistro> energiaCritica = s -> s.getEnergiaPorcentaje() < 85;
        Function<SectorRegistro, String> formatearCodigo = SectorRegistro::getCodigo;
        Consumer<String> imprimirAlerta = msg -> System.out.println("[STREAM] " + msg);
        Supplier<SectorRegistro> sectorRespaldo = () -> new SectorRegistro("SECTOR-RESERVA", 100);

        System.out.println("\n--- Sectores con energia < 85% (Streams + Predicate + Function + Consumer) ---");
        registrosUnicos.stream()
                .filter(energiaCritica)
                .sorted(Comparator.comparingInt(SectorRegistro::getEnergiaPorcentaje))
                .map(formatearCodigo)
                .forEach(imprimirAlerta);

        // Optional: buscar sector critico o usar respaldo
        Optional<SectorRegistro> primeroCritico = registrosUnicos.stream()
                .filter(energiaCritica)
                .min(Comparator.comparingInt(SectorRegistro::getEnergiaPorcentaje));

        SectorRegistro objetivoRevision = primeroCritico.orElseGet(sectorRespaldo);
        System.out.println("Objetivo prioritario (Optional): " + objetivoRevision);

        Queue<String> colaComandos = new ArrayDeque<>();
        colaComandos.offer("CMD-SYNC-TELEMETRIA");
        colaComandos.offer("CMD-CHECK-SENSORES");
        colaComandos.offer("CMD-REPORTE-TURNO");

        Deque<String> alertasDeque = new ArrayDeque<>();
        alertasDeque.offerLast("Aviso: latencia en enlace");
        alertasDeque.offerFirst("URGENTE: revisar celda de energia");

        PriorityQueue<SectorRegistro> colaPrioridadSectores = new PriorityQueue<>(
                Comparator.comparingInt(SectorRegistro::getEnergiaPorcentaje)
        );
        colaPrioridadSectores.addAll(registrosUnicos);

        Set<String> vistos = new HashSet<>();
        Iterator<String> itTripulacion = tripulacion.iterator();
        while (itTripulacion.hasNext()) {
            String miembro = itTripulacion.next();
            if (!vistos.add(miembro)) {
                itTripulacion.remove();
            }
        }

        System.out.println("\n--- Tripulacion depurada (Iterator) ---");
        for (int i = 0; i < tripulacion.size(); i++) {
            System.out.println((i + 1) + ". " + tripulacion.get(i));
        }

        System.out.println("\n--- Bitacora (LinkedList) ---");
        for (String evento : bitacoraEventos) {
            System.out.println("- " + evento);
        }

        System.out.println("\n--- Sectores unicos ordenados (TreeSet) ---");
        System.out.println(codigosOrdenados);

        System.out.println("\n--- Energia ordenada por clave (TreeMap) ---");
        for (Map.Entry<String, Integer> entrada : energiaPorSector.entrySet()) {
            System.out.println(entrada.getKey() + ": " + entrada.getValue() + "%");
        }

        System.out.println("\n--- Sectores por energia descendente (Comparator) ---");
        for (SectorRegistro reg : porEnergiaDesc) {
            System.out.println(reg);
        }

        System.out.println("\n--- Cola de comandos (Queue FIFO) ---");
        System.out.println("Siguiente comando (peek): " + colaComandos.peek());
        while (!colaComandos.isEmpty()) {
            System.out.println("Ejecutando: " + colaComandos.poll());
        }

        System.out.println("\n--- Alertas (Deque) ---");
        while (!alertasDeque.isEmpty()) {
            System.out.println("Alerta: " + alertasDeque.pollFirst());
        }

        System.out.println("\n--- Atencion por prioridad de energia (PriorityQueue) ---");
        while (!colaPrioridadSectores.isEmpty()) {
            System.out.println("Atendiendo: " + colaPrioridadSectores.poll());
        }

        ejecutarDiagnosticos(energiaPorSector.size(), 2);

        // 1. API de fechas (java.time)
        LocalDateTime marcaTiempo = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String sello = marcaTiempo.format(formato);

        // 2. Excepcion de dominio
        try {
            validarConsumoSalto(resumen.consumoPorSalto());
        } catch (TelemetriaInvalidaException e) {
            System.out.println("Alerta de telemetria: " + e.getMessage());
        }

        // 3. Archivos (java.nio.file.Files)
        Path directorioDatos = Path.of("datos-starbase");
        Path archivoReporte = directorioDatos.resolve("reporte-etapa04.txt");
        String contenidoReporte = "Estacion: " + nombre
                + System.lineSeparator()
                + "Fecha: " + sello
                + System.lineSeparator()
                + "Protocolo: " + protocoloActivo
                + System.lineSeparator()
                + "Objetivo: " + objetivoRevision
                + System.lineSeparator();

        try {
            Files.createDirectories(directorioDatos);
            Files.writeString(archivoReporte, contenidoReporte, StandardCharsets.UTF_8);
            System.out.println("\n--- Reporte guardado en archivo ---");
            System.out.println(Files.readString(archivoReporte, StandardCharsets.UTF_8));
        } catch (IOException e) {
            System.out.println("Error de E/S al escribir/leer reporte: " + e.getMessage());
        }

        // 4. Serializacion binaria de ResumenLectura
        Path archivoSnapshot = directorioDatos.resolve("resumen-lectura.bin");
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(archivoSnapshot))) {
            oos.writeObject(resumen);
        } catch (IOException e) {
            System.out.println("Error al serializar snapshot: " + e.getMessage());
        }

        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(archivoSnapshot))) {
            Object recuperado = ois.readObject();
            System.out.println("Snapshot deserializado: " + recuperado);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al deserializar snapshot: " + e.getMessage());
        }

        // 5. Concurrencia inicial (ExecutorService)
        ExecutorService pool = Executors.newFixedThreadPool(2);
        List<String> sensores = List.of("REACTOR", "COMUNICACIONES", "SOPORTE-VITAL", "NAVEGACION");
        System.out.println("\n--- Chequeo concurrente de sensores ---");
        for (String sensor : sensores) {
            Runnable tarea = () -> System.out.println(
                    "[" + Thread.currentThread().getName() + "] Sensor " + sensor + " OK (" + sello + ")"
            );
            pool.submit(tarea);
        }
        pool.shutdown();
        try {
            if (!pool.awaitTermination(5, TimeUnit.SECONDS)) {
                pool.shutdownNow();
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }

        ListaDinamicaSectores listaPropia = new ListaDinamicaSectores(2);
        listaPropia.agregar(new SectorRegistro("SECTOR-A", 95));
        listaPropia.agregar(new SectorRegistro("SECTOR-B", 82));
        listaPropia.agregar(new SectorRegistro("SECTOR-C", 64)); // dispara redimension a 4

        System.out.println("\n--- Array dinamico propio (Etapa 05) ---");
        System.out.println("Tamanio: " + listaPropia.tamanio() + " | Capacidad interna: " + listaPropia.capacidadActual());
        for (int i = 0; i < listaPropia.tamanio(); i++) {
            System.out.println("[" + i + "] " + listaPropia.obtener(i));
        }

        ListaDobleSectores listaDoble = new ListaDobleSectores();
        listaDoble.agregarAlFinal(new SectorRegistro("SECTOR-A", 95));
        listaDoble.agregarAlFinal(new SectorRegistro("SECTOR-B", 82));
        listaDoble.agregarAlFrente(new SectorRegistro("SECTOR-URG", 40));

        System.out.println("\n--- Lista doblemente enlazada (adelante) ---");
        listaDoble.imprimirAdelante();

        System.out.println("--- Lista doblemente enlazada (atras) ---");
        listaDoble.imprimirAtras();

        SectorRegistro atendido = listaDoble.removerPrimero();
        System.out.println("Atendido desde cabeza: " + atendido + " | Restantes: " + listaDoble.tamanio());

        BufferCircularSectores buffer = new BufferCircularSectores(3);
        buffer.encolar(new SectorRegistro("SECTOR-1", 90));
        buffer.encolar(new SectorRegistro("SECTOR-2", 75));
        System.out.println("\n--- Buffer circular / Cola / Pila ---");
        System.out.println("Frente (FIFO): " + buffer.verFrente());
        System.out.println("Desencolado: " + buffer.desencolar());

        buffer.encolar(new SectorRegistro("SECTOR-3", 60));
        buffer.apilar(new SectorRegistro("SECTOR-TOPE", 50)); // envuelve circularmente si hay espacio
        System.out.println("Ultimo (tope): " + buffer.verUltimo());
        System.out.println("Desapilado (LIFO): " + buffer.desapilar());
        System.out.println("Siguiente FIFO: " + buffer.desencolar() + " | Restantes: " + buffer.tamanio());

        MapaHashSectores mapaHash = new MapaHashSectores(4);
        mapaHash.poner("SECTOR-A", new SectorRegistro("SECTOR-A", 95));
        mapaHash.poner("SECTOR-B", new SectorRegistro("SECTOR-B", 82));
        mapaHash.poner("SECTOR-C", new SectorRegistro("SECTOR-C", 64));
        mapaHash.poner("SECTOR-A", new SectorRegistro("SECTOR-A", 99)); // actualiza valor existente

        System.out.println("\n--- Tabla hash propia (encadenamiento) ---");
        System.out.println("Tamanio: " + mapaHash.tamanio() + " | Cubos: " + mapaHash.capacidadCubos());
        System.out.println("Consulta SECTOR-A: " + mapaHash.obtener("SECTOR-A"));
        System.out.println("Eliminado SECTOR-B: " + mapaHash.eliminar("SECTOR-B") + " | Restantes: " + mapaHash.tamanio());

        ArbolBusquedaSectores arbolSectores = new ArbolBusquedaSectores();
        arbolSectores.insertar(new SectorRegistro("SECTOR-B", 82));
        arbolSectores.insertar(new SectorRegistro("SECTOR-A", 95));
        arbolSectores.insertar(new SectorRegistro("SECTOR-D", 71));
        arbolSectores.insertar(new SectorRegistro("SECTOR-C", 64));

        System.out.println("\n--- BST propio (recorrido in-order) ---");
        arbolSectores.imprimirEnOrden();
        System.out.println("Busqueda SECTOR-C: " + arbolSectores.buscar("SECTOR-C") + " | Total: " + arbolSectores.tamanio());

        MonticuloSectores minHeap = new MonticuloSectores();
        minHeap.insertar(new SectorRegistro("SECTOR-A", 95));
        minHeap.insertar(new SectorRegistro("SECTOR-C", 64));
        minHeap.insertar(new SectorRegistro("SECTOR-B", 82));
        minHeap.insertar(new SectorRegistro("SECTOR-URG", 35));

        System.out.println("\n--- Min-Heap propio (prioridad por menor energia) ---");
        System.out.println("Siguiente critico (peek): " + minHeap.verMinimo());
        while (minHeap.tamanio() > 0) {
            System.out.println("Extraccion: " + minHeap.extraerMinimo());
        }

        GrafoSectores redSectores = new GrafoSectores();
        redSectores.conectar("SECTOR-A", "SECTOR-B");
        redSectores.conectar("SECTOR-B", "SECTOR-C");
        redSectores.conectar("SECTOR-A", "SECTOR-D");
        redSectores.agregarSector("SECTOR-AISLADO");

        System.out.println("\n--- Grafo de sectores (BFS) ---");
        System.out.println("Orden BFS desde SECTOR-A: " + redSectores.recorridoBFS("SECTOR-A"));
        System.out.println("SECTOR-C conectado con SECTOR-D (Union-Find): " + redSectores.estanConectados("SECTOR-C", "SECTOR-D"));
        System.out.println("SECTOR-AISLADO conectado con SECTOR-A: " + redSectores.estanConectados("SECTOR-AISLADO", "SECTOR-A"));

        java.util.List<SectorRegistro> muestraSectores = java.util.List.of(
                new SectorRegistro("SECTOR-A", 95),
                new SectorRegistro("SECTOR-C", 64),
                new SectorRegistro("SECTOR-B", 82),
                new SectorRegistro("SECTOR-URG", 64)
        );

        AnalizadorComplejidad analizador = new AnalizadorComplejidad();
        System.out.println("\n--- Analisis de complejidad (Etapa 06) ---");
        System.out.println("Primero O(1): " + analizador.obtenerPrimero(muestraSectores));
        System.out.println("Criticos (<70%) O(n): " + analizador.contarEnergiaCritica(muestraSectores, 70));
        System.out.println("Pares misma energia O(n^2): " + analizador.contarParesMismaEnergia(muestraSectores));

        AlgoritmosSectores algoritmos = new AlgoritmosSectores();
        List<SectorRegistro> ordenadosCodigo = algoritmos.ordenarPorCodigoMergeSort(muestraSectores);
        List<SectorRegistro> ordenadosEnergia = algoritmos.ordenarPorEnergiaInsercion(muestraSectores);

        System.out.println("\n--- Busquedas y ordenamientos (Etapa 06) ---");
        System.out.println("Lineal SECTOR-B (indice): " + algoritmos.busquedaLinealPorCodigo(muestraSectores, "SECTOR-B"));
        System.out.println("Ordenados por codigo (Merge Sort): " + ordenadosCodigo);
        System.out.println("Binaria SECTOR-B (indice en ordenados): " + algoritmos.busquedaBinariaPorCodigo(ordenadosCodigo, "SECTOR-B"));
        System.out.println("Ordenados por energia (Insercion): " + ordenadosEnergia);

        PatronesAlgoritmos patrones = new PatronesAlgoritmos();
        int[] prefijos = patrones.construirPrefijosEnergia(muestraSectores);
        int[] parHash = patrones.buscarParPorHashing(muestraSectores, 128); // 64 + 64

        System.out.println("\n--- Patrones algoritmicos (Etapa 06) ---");
        System.out.println("Suma recursiva: " + patrones.sumarEnergiaRecursiva(muestraSectores, 0));
        System.out.println("Max energia (D&C): " + patrones.maximoEnergiaDivideYVenceras(muestraSectores, 0, muestraSectores.size() - 1));
        System.out.println("Existe par suma 146 (Two Pointers): " + patrones.existeParSumaEnergiaOrdenada(ordenadosEnergia, 146));
        System.out.println("Suma max ventana k=2: " + patrones.sumaMaximaVentana(muestraSectores, 2));
        System.out.println("Prefijo rango [1, 3]: " + patrones.consultaRangoPrefijo(prefijos, 1, 3));
        System.out.println("Par hashing suma 128 encontrado: " + (parHash != null));

        EstrategiasAlgoritmos estrategias = new EstrategiasAlgoritmos();
        Map<String, List<String>> grafoMuestra = EstrategiasAlgoritmos.grafoMuestra();

        System.out.println("\n--- Cierre de algoritmos (Etapa 06) ---");
        System.out.println("BFS desde SECTOR-A: " + estrategias.bfs(grafoMuestra, "SECTOR-A"));
        System.out.println("DFS desde SECTOR-A: " + estrategias.dfs(grafoMuestra, "SECTOR-A"));
        System.out.println("Combinaciones k=2: " + estrategias.combinacionesSectores(muestraSectores, 2));
        System.out.println("Greedy (presupuesto 160): " + estrategias.seleccionarSectoresGreedy(muestraSectores, 160));
        System.out.println("DP max energia (capacidad 160): " + estrategias.maximaEnergiaDP(muestraSectores, 160));

        scanner.close();
    }
    
    private static void validarConsumoSalto(double consumo) throws TelemetriaInvalidaException {
        if (consumo <= 0.0 || consumo > 100.0) {
            throw new TelemetriaInvalidaException("Consumo por salto fuera de rango (0-100]: " + consumo);
        }
    }

    private static ModoOperacion leerModoOperacion(Scanner scanner) {
        while (true) {
            int codigo = leerEntero(scanner, "Modo de operacion (1: Patrulla, 2: Exploracion, 3: Emergencia): ");
            ModoOperacion modo = ModoOperacion.desdeCodigo(codigo);
            if (modo != null) {
                return modo;
            }
            System.out.println("Error: ingresa 1, 2 o 3.");
        }
    }

    private static String leerTextoNoVacio(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            if (!entrada.isEmpty()) {
                return entrada;
            }
            System.out.println("Error: el valor no puede estar vacio.");
        }
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Error: ingresa un numero entero valido.");
            }
        }
    }

    private static double leerDouble(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Error: ingresa un numero decimal valido (ej. 87.5).");
            }
        }
    }

    private static String obtenerProtocolo(ModoOperacion modoOperacion) {
        if (modoOperacion == null) {
            return "Modo desconocido: revisar consola";
        }
        return switch (modoOperacion) {
            case PATRULLA -> ModoOperacion.PATRULLA.getProtocolo();
            case EXPLORACION -> ModoOperacion.EXPLORACION.getProtocolo();
            case EMERGENCIA -> ModoOperacion.EMERGENCIA.getProtocolo();
        };
    }

    private static void ejecutarDiagnosticos(int totalSectores, int maxIntentos) {
        System.out.println("--- Escaneo de sectores (for) ---");
        for (int sector = 1; sector <= totalSectores; sector++) {
            System.out.println("Sector " + sector + ": verificado");
        }

        int intentosEnlace = 0;
        boolean enlaceListo = false;
        while (intentosEnlace < maxIntentos && !enlaceListo) {
            intentosEnlace++;
            System.out.println("Intento de enlace #" + intentosEnlace);
            if (intentosEnlace == maxIntentos) {
                enlaceListo = true;
            }
        }

        int chequeosRealizados = 0;
        do {
            chequeosRealizados++;
            System.out.println("Chequeo local de consola #" + chequeosRealizados);
        } while (chequeosRealizados < 1);
    }
}