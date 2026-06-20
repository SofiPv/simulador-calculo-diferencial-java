import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SimuladorCalculoDiferencial {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<String> historial = new ArrayList<>();

    public static void main(String[] args) {
        ejecutarMenu();
        scanner.close();
    }

    private static void ejecutarMenu() {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Selecciona una opción: ", 0, 10);
            System.out.println();

            switch (opcion) {
                case 1:
                    explicarCalculoDiferencial();
                    break;
                case 2:
                    calcularDerivadaBasica();
                    break;
                case 3:
                    calcularTasaCambioPromedio();
                    break;
                case 4:
                    analizarTendenciaValores();
                    break;
                case 5:
                    simularVelocidadVehiculo();
                    break;
                case 6:
                    simularCrecimientoContagios();
                    break;
                case 7:
                    simularCambioTemperatura();
                    break;
                case 8:
                    calcularOptimizacionParabola();
                    break;
                case 9:
                    mostrarAplicacionesCotidianas();
                    break;
                case 10:
                    exportarResumen();
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

            if (opcion != 0) {
                pausar();
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        limpiarPantallaVisual();
        System.out.println("=================================================");
        System.out.println("        SIMULADOR DE CÁLCULO DIFERENCIAL");
        System.out.println("=================================================");
        System.out.println("1. Explicar qué es el cálculo diferencial");
        System.out.println("2. Calcular derivada básica");
        System.out.println("3. Calcular tasa de cambio promedio");
        System.out.println("4. Analizar tendencia de valores");
        System.out.println("5. Simular velocidad de un vehículo");
        System.out.println("6. Simular crecimiento de contagios");
        System.out.println("7. Simular cambio de temperatura");
        System.out.println("8. Calcular máximo o mínimo de una parábola");
        System.out.println("9. Ver aplicaciones en la vida cotidiana");
        System.out.println("10. Exportar resumen");
        System.out.println("0. Salir");
        System.out.println("=================================================");
    }

    private static void explicarCalculoDiferencial() {
        mostrarTitulo("¿Qué es el cálculo diferencial?");

        String explicacion = """
                El cálculo diferencial estudia cómo cambian las cantidades.

                Su concepto central es la derivada, que permite analizar la tasa de cambio
                de una función. En términos cotidianos, ayuda a responder preguntas como:

                - ¿Qué tan rápido cambia la posición de un vehículo?
                - ¿La temperatura está subiendo o bajando?
                - ¿En qué punto una ganancia alcanza su valor máximo?
                - ¿Cómo cambia una cantidad de contagios con el paso del tiempo?
                - ¿Qué tendencia muestran una serie de datos?

                En este programa se trabaja con aproximaciones sencillas para conectar
                la teoría del cálculo diferencial con situaciones de la vida diaria.
                """;

        System.out.println(explicacion);
        historial.add("Consulta: explicación general del cálculo diferencial.");
    }

    private static void calcularDerivadaBasica() {
        mostrarTitulo("Calculadora de derivadas básicas");

        System.out.println("Selecciona una función:");
        System.out.println("1. f(x) = x²");
        System.out.println("2. f(x) = x³");
        System.out.println("3. f(x) = ax + b");
        System.out.println("4. f(x) = ax² + bx + c");
        System.out.println("5. f(x) = 1 / x");

        int opcion = leerEntero("Opción: ", 1, 5);
        double x = leerDouble("Valor de x: ");

        String funcion;
        String derivada;
        double valorDerivada;

        switch (opcion) {
            case 1:
                funcion = "f(x) = x²";
                derivada = "f'(x) = 2x";
                valorDerivada = 2 * x;
                break;
            case 2:
                funcion = "f(x) = x³";
                derivada = "f'(x) = 3x²";
                valorDerivada = 3 * x * x;
                break;
            case 3:
                double aLineal = leerDouble("Valor de a: ");
                double bLineal = leerDouble("Valor de b: ");
                funcion = "f(x) = " + aLineal + "x + " + bLineal;
                derivada = "f'(x) = " + aLineal;
                valorDerivada = aLineal;
                break;
            case 4:
                double a = leerDouble("Valor de a: ");
                double b = leerDouble("Valor de b: ");
                double c = leerDouble("Valor de c: ");
                funcion = "f(x) = " + a + "x² + " + b + "x + " + c;
                derivada = "f'(x) = " + (2 * a) + "x + " + b;
                valorDerivada = (2 * a * x) + b;
                break;
            case 5:
                if (x == 0) {
                    System.out.println("No se puede evaluar 1/x ni su derivada en x = 0.");
                    historial.add("Derivada básica: intento de evaluar 1/x en x = 0.");
                    return;
                }

                funcion = "f(x) = 1 / x";
                derivada = "f'(x) = -1 / x²";
                valorDerivada = -1 / (x * x);
                break;
            default:
                System.out.println("Opción no válida.");
                return;
        }

        System.out.println();
        System.out.println("Función: " + funcion);
        System.out.println("Derivada: " + derivada);
        System.out.printf("En x = %.4f, la tasa de cambio instantánea aproximada por la derivada es %.4f%n", x, valorDerivada);

        historial.add("Derivada básica | " + funcion + " | " + derivada + " | x = " + x + " | f'(x) = " + valorDerivada);
    }

    private static void calcularTasaCambioPromedio() {
        mostrarTitulo("Tasa de cambio promedio");

        System.out.println("La tasa de cambio promedio compara cuánto cambia una variable respecto a otra.");
        System.out.println("Fórmula: (valor final - valor inicial) / (tiempo final - tiempo inicial)");
        System.out.println();

        double valorInicial = leerDouble("Valor inicial: ");
        double valorFinal = leerDouble("Valor final: ");
        double tiempoInicial = leerDouble("Tiempo inicial: ");
        double tiempoFinal = leerDouble("Tiempo final: ");

        if (tiempoFinal == tiempoInicial) {
            System.out.println("No se puede calcular la tasa porque el cambio de tiempo es 0.");
            historial.add("Tasa de cambio promedio: cálculo no realizado por división entre cero.");
            return;
        }

        double tasa = (valorFinal - valorInicial) / (tiempoFinal - tiempoInicial);

        System.out.printf("Tasa de cambio promedio: %.4f unidades por unidad de tiempo%n", tasa);

        if (tasa > 0) {
            System.out.println("Interpretación: la variable aumentó.");
        } else if (tasa < 0) {
            System.out.println("Interpretación: la variable disminuyó.");
        } else {
            System.out.println("Interpretación: la variable se mantuvo constante.");
        }

        historial.add("Tasa de cambio promedio calculada: " + tasa);
    }

    private static void analizarTendenciaValores() {
        mostrarTitulo("Análisis de tendencia de valores");

        List<Double> valores = leerSerieNumerica("Ingresa una serie de valores. Escribe FIN para terminar.");

        if (valores.size() < 2) {
            System.out.println("Se necesitan al menos dos valores para analizar la tendencia.");
            historial.add("Análisis de tendencia: no se registraron suficientes datos.");
            return;
        }

        int subidas = 0;
        int bajadas = 0;
        int estables = 0;
        double cambioAcumulado = 0;

        System.out.println("\nCambios entre valores consecutivos:");

        for (int i = 1; i < valores.size(); i++) {
            double cambio = valores.get(i) - valores.get(i - 1);
            cambioAcumulado += cambio;

            System.out.printf("Dato %d a dato %d: %.4f%n", i, i + 1, cambio);

            if (cambio > 0) {
                subidas++;
            } else if (cambio < 0) {
                bajadas++;
            } else {
                estables++;
            }
        }

        double cambioPromedio = cambioAcumulado / (valores.size() - 1);

        System.out.println();
        System.out.println("Subidas: " + subidas);
        System.out.println("Bajadas: " + bajadas);
        System.out.println("Cambios estables: " + estables);
        System.out.printf("Cambio promedio: %.4f%n", cambioPromedio);

        String tendencia = interpretarTendencia(subidas, bajadas, estables);
        System.out.println("Tendencia general: " + tendencia);

        historial.add("Análisis de tendencia | valores = " + valores + " | tendencia = " + tendencia + " | cambio promedio = " + cambioPromedio);
    }

    private static void simularVelocidadVehiculo() {
        mostrarTitulo("Simulación de velocidad de un vehículo");

        System.out.println("Este módulo calcula velocidad promedio como cambio de posición respecto al tiempo.");
        System.out.println();

        double posicionInicial = leerDouble("Posición inicial: ");
        double posicionFinal = leerDouble("Posición final: ");
        double tiempoInicial = leerDouble("Tiempo inicial: ");
        double tiempoFinal = leerDouble("Tiempo final: ");

        if (tiempoFinal == tiempoInicial) {
            System.out.println("No se puede calcular velocidad porque el cambio de tiempo es 0.");
            historial.add("Velocidad de vehículo: cálculo no realizado por división entre cero.");
            return;
        }

        double velocidad = (posicionFinal - posicionInicial) / (tiempoFinal - tiempoInicial);

        System.out.printf("Velocidad promedio: %.4f unidades de distancia por unidad de tiempo%n", velocidad);

        if (velocidad > 0) {
            System.out.println("Interpretación: el vehículo avanzó en dirección positiva.");
        } else if (velocidad < 0) {
            System.out.println("Interpretación: el vehículo se desplazó en dirección negativa.");
        } else {
            System.out.println("Interpretación: el vehículo no cambió de posición.");
        }

        historial.add("Simulación de velocidad | velocidad promedio = " + velocidad);
    }

    private static void simularCrecimientoContagios() {
        mostrarTitulo("Simulación de crecimiento de contagios");

        System.out.println("Este módulo calcula cambios promedio en una serie de registros de contagios.");
        System.out.println();

        List<Double> contagios = leerSerieNumerica("Ingresa registros de contagios por día o semana. Escribe FIN para terminar.");

        if (contagios.size() < 2) {
            System.out.println("Se necesitan al menos dos registros para analizar crecimiento.");
            historial.add("Crecimiento de contagios: datos insuficientes.");
            return;
        }

        double totalCambio = contagios.get(contagios.size() - 1) - contagios.get(0);
        double cambioPromedio = totalCambio / (contagios.size() - 1);

        System.out.println("Registros: " + contagios);
        System.out.printf("Cambio total: %.4f%n", totalCambio);
        System.out.printf("Cambio promedio por periodo: %.4f%n", cambioPromedio);

        if (cambioPromedio > 0) {
            System.out.println("Interpretación: los contagios muestran crecimiento promedio.");
        } else if (cambioPromedio < 0) {
            System.out.println("Interpretación: los contagios muestran disminución promedio.");
        } else {
            System.out.println("Interpretación: los contagios se mantienen sin cambio promedio.");
        }

        historial.add("Simulación de contagios | registros = " + contagios + " | cambio promedio = " + cambioPromedio);
    }

    private static void simularCambioTemperatura() {
        mostrarTitulo("Simulación de cambio de temperatura");

        System.out.println("Este módulo analiza variaciones de temperatura registradas en distintos momentos.");
        System.out.println();

        List<Double> temperaturas = leerSerieNumerica("Ingresa temperaturas. Escribe FIN para terminar.");

        if (temperaturas.size() < 2) {
            System.out.println("Se necesitan al menos dos temperaturas para analizar cambios.");
            historial.add("Cambio de temperatura: datos insuficientes.");
            return;
        }

        double mayorCambio = 0;
        int periodoMayorCambio = 1;

        System.out.println("\nCambios de temperatura:");

        for (int i = 1; i < temperaturas.size(); i++) {
            double cambio = temperaturas.get(i) - temperaturas.get(i - 1);
            System.out.printf("Periodo %d a %d: %.4f grados%n", i, i + 1, cambio);

            if (Math.abs(cambio) > Math.abs(mayorCambio)) {
                mayorCambio = cambio;
                periodoMayorCambio = i;
            }
        }

        System.out.printf("%nMayor cambio registrado: %.4f grados entre el periodo %d y %d%n", mayorCambio, periodoMayorCambio, periodoMayorCambio + 1);

        historial.add("Cambio de temperatura | temperaturas = " + temperaturas + " | mayor cambio = " + mayorCambio);
    }

    private static void calcularOptimizacionParabola() {
        mostrarTitulo("Máximo o mínimo de una parábola");

        System.out.println("Se trabaja con una función cuadrática de la forma:");
        System.out.println("f(x) = ax² + bx + c");
        System.out.println();

        double a = leerDouble("Valor de a: ");
        double b = leerDouble("Valor de b: ");
        double c = leerDouble("Valor de c: ");

        if (a == 0) {
            System.out.println("No es una parábola porque a = 0.");
            historial.add("Optimización de parábola: no se realizó porque a = 0.");
            return;
        }

        double xVertice = -b / (2 * a);
        double yVertice = (a * xVertice * xVertice) + (b * xVertice) + c;

        String tipo = a > 0 ? "mínimo" : "máximo";

        System.out.println();
        System.out.printf("Función: f(x) = %.4fx² + %.4fx + %.4f%n", a, b, c);
        System.out.printf("Punto de %s: x = %.4f%n", tipo, xVertice);
        System.out.printf("Valor de la función en ese punto: f(x) = %.4f%n", yVertice);

        if (a > 0) {
            System.out.println("Interpretación: la parábola abre hacia arriba, por eso tiene un mínimo.");
        } else {
            System.out.println("Interpretación: la parábola abre hacia abajo, por eso tiene un máximo.");
        }

        historial.add("Optimización | f(x) = " + a + "x² + " + b + "x + " + c + " | " + tipo + " en x = " + xVertice + ", f(x) = " + yVertice);
    }

    private static void mostrarAplicacionesCotidianas() {
        mostrarTitulo("Aplicaciones del cálculo diferencial en la vida cotidiana");

        String aplicaciones = """
                1. Motores de búsqueda
                   Ayudan a ordenar resultados mediante modelos que consideran muchas variables.

                2. Pronóstico meteorológico
                   Analiza cambios en temperatura, presión, humedad y viento.

                3. Salud pública
                   Permite estudiar cómo cambian los contagios y recuperaciones con el tiempo.

                4. Arquitectura e ingeniería
                   Ayuda a diseñar estructuras, analizar cargas y optimizar formas.

                5. Transporte
                   Relaciona posición, tiempo, velocidad y aceleración.

                6. Producción y economía
                   Ayuda a interpretar costos, ganancias, productividad y puntos óptimos.
                """;

        System.out.println(aplicaciones);
        historial.add("Consulta: aplicaciones cotidianas del cálculo diferencial.");
    }

    private static void exportarResumen() {
        mostrarTitulo("Exportar resumen");

        String archivo = "resumen_calculo_diferencial.txt";

        try (
                PrintWriter writer = new PrintWriter(
                        new OutputStreamWriter(
                                new FileOutputStream(archivo),
                                StandardCharsets.UTF_8
                        )
                )
        ) {
            writer.print(generarResumen());
            System.out.println("Resumen exportado correctamente en: " + archivo);
        } catch (IOException error) {
            System.out.println("No fue posible exportar el resumen.");
        }
    }

    private static String generarResumen() {
        StringBuilder resumen = new StringBuilder();

        resumen.append("SIMULADOR DE CÁLCULO DIFERENCIAL\n");
        resumen.append("========================================\n\n");

        resumen.append("Descripción:\n");
        resumen.append("Aplicación de consola en Java que relaciona el cálculo diferencial con situaciones cotidianas mediante tasas de cambio, tendencias, derivadas básicas y optimización.\n\n");

        resumen.append("Historial de uso:\n");
        resumen.append("----------------------------------------\n");

        if (historial.isEmpty()) {
            resumen.append("Sin acciones registradas.\n");
        } else {
            for (String entrada : historial) {
                resumen.append("- ").append(entrada).append("\n");
            }
        }

        return resumen.toString();
    }

    private static List<Double> leerSerieNumerica(String instruccion) {
        List<Double> valores = new ArrayList<>();

        System.out.println(instruccion);

        while (true) {
            System.out.print("Valor " + (valores.size() + 1) + ": ");
            String entrada = scanner.nextLine().trim();

            if (entrada.equalsIgnoreCase("FIN")) {
                break;
            }

            try {
                double valor = Double.parseDouble(entrada.replace(",", "."));
                valores.add(valor);
            } catch (NumberFormatException error) {
                System.out.println("Entrada no válida. Ingresa un número o escribe FIN.");
            }
        }

        return valores;
    }

    private static String interpretarTendencia(int subidas, int bajadas, int estables) {
        if (subidas > bajadas && subidas > estables) {
            return "Creciente";
        }

        if (bajadas > subidas && bajadas > estables) {
            return "Decreciente";
        }

        if (estables > subidas && estables > bajadas) {
            return "Estable";
        }

        return "Variable o mixta";
    }

    private static int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();

            try {
                int numero = Integer.parseInt(entrada);

                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }

                System.out.printf("Ingresa un número entre %d y %d.%n", minimo, maximo);
            } catch (NumberFormatException error) {
                System.out.println("Entrada no válida. Ingresa un número entero.");
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();

            try {
                return Double.parseDouble(entrada.replace(",", "."));
            } catch (NumberFormatException error) {
                System.out.println("Entrada no válida. Ingresa un número.");
            }
        }
    }

    private static void mostrarTitulo(String titulo) {
        System.out.println("-------------------------------------------------");
        System.out.println(titulo.toUpperCase());
        System.out.println("-------------------------------------------------");
    }

    private static void pausar() {
        System.out.println("\nPresiona Enter para volver al menú principal...");
        scanner.nextLine();
    }

    private static void limpiarPantallaVisual() {
        System.out.println("\n\n");
    }
}
