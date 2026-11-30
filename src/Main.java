import java.util.Locale;
import java.util.Scanner;

/**
 * Programa principal: menu de consola para el control de parcelas.
 * Los textos se escriben sin acentos para evitar caracteres raros en la consola.
 */
public class Main {
    private static final Scanner entrada = new Scanner(System.in);
    private static final GestionParcelas gestion = new GestionParcelas();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opcion: ", 0, 5);
            System.out.println();
            switch (opcion) {
                case 1:
                    darDeAlta();
                    break;
                case 2:
                    actualizarCultivo();
                    break;
                case 3:
                    registrarApoyo();
                    break;
                case 4:
                    buscarParcela();
                    break;
                case 5:
                    listarParcelas();
                    break;
                default:
                    System.out.println("Programa finalizado.");
                    break;
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("===== PROGRAMA DE APOYO A PARCELAS =====");
        System.out.println("Parcelas registradas: " + gestion.getTotal() + " de " + GestionParcelas.CAPACIDAD);
        System.out.println("1. Dar de alta una parcela");
        System.out.println("2. Actualizar cultivo de la temporada");
        System.out.println("3. Registrar apoyo economico");
        System.out.println("4. Buscar parcela");
        System.out.println("5. Listar parcelas");
        System.out.println("0. Salir");
    }

    private static void darDeAlta() {
        if (gestion.estaLlena()) {
            System.out.println("Error: ya estan registradas las " + GestionParcelas.CAPACIDAD + " parcelas.");
            return;
        }
        int numero = leerNumeroParcela();
        if (gestion.buscar(numero) != null) {
            System.out.println("Error: ya existe una parcela con el numero " + numero + ".");
            return;
        }
        String cultivo = leerTexto("Tipo de cultivo inicial: ");
        double hectareas = leerDecimal("Extension en hectareas: ", false);
        gestion.darDeAlta(numero, cultivo, hectareas);
        System.out.println("Parcela registrada con apoyo inicial de $0.00");
    }

    private static void actualizarCultivo() {
        Parcela parcela = pedirParcelaExistente();
        if (parcela == null) {
            return;
        }
        System.out.println("Cultivo actual: " + parcela.getTipoCultivo());
        gestion.actualizarCultivo(parcela.getNumero(), leerTexto("Nuevo cultivo: "));
        System.out.println("Cultivo actualizado.");
    }

    private static void registrarApoyo() {
        Parcela parcela = pedirParcelaExistente();
        if (parcela == null) {
            return;
        }
        System.out.printf(Locale.US, "Apoyo actual: $%,.2f%n", parcela.getMontoApoyo());
        double monto = leerDecimal("Monto del apoyo asignado: $", true);
        gestion.registrarApoyo(parcela.getNumero(), monto);
        System.out.println("Apoyo registrado.");
    }

    private static void buscarParcela() {
        Parcela parcela = pedirParcelaExistente();
        if (parcela != null) {
            mostrarEncabezado();
            mostrarFila(parcela);
        }
    }

    private static void listarParcelas() {
        if (gestion.getTotal() == 0) {
            System.out.println("No hay parcelas registradas.");
            return;
        }
        mostrarEncabezado();
        for (int i = 0; i < gestion.getTotal(); i++) {
            mostrarFila(gestion.obtener(i));
        }
    }

    /** Pide un numero y devuelve la parcela; avisa y devuelve null si no existe. */
    private static Parcela pedirParcelaExistente() {
        if (gestion.getTotal() == 0) {
            System.out.println("No hay parcelas registradas.");
            return null;
        }
        Parcela parcela = gestion.buscar(leerNumeroParcela());
        if (parcela == null) {
            System.out.println("Error: no existe una parcela con ese numero.");
        }
        return parcela;
    }

    private static void mostrarEncabezado() {
        System.out.printf("%-8s %-20s %12s %16s%n", "NUMERO", "CULTIVO", "HECTAREAS", "APOYO");
    }

    private static void mostrarFila(Parcela p) {
        System.out.printf(Locale.US, "%-8d %-20s %12.2f %16s%n",
                p.getNumero(), p.getTipoCultivo(), p.getHectareas(),
                String.format(Locale.US, "$%,.2f", p.getMontoApoyo()));
    }

    // ---------- Lectura de datos con validacion ----------

    private static String leerLinea(String mensaje) {
        System.out.print(mensaje);
        if (!entrada.hasNextLine()) {
            System.out.println();
            System.out.println("Entrada cerrada. Programa finalizado.");
            System.exit(0);
        }
        return entrada.nextLine().trim();
    }

    private static String leerTexto(String mensaje) {
        String texto = leerLinea(mensaje);
        while (texto.isEmpty()) {
            System.out.println("El campo no puede estar vacio.");
            texto = leerLinea(mensaje);
        }
        return texto;
    }

    private static int leerNumeroParcela() {
        return leerEntero("Numero de la parcela: ", 1, Integer.MAX_VALUE);
    }

    private static int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            try {
                int valor = Integer.parseInt(leerLinea(mensaje));
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
                System.out.println("Numero fuera de rango.");
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida, escribe un numero entero.");
            }
        }
    }

    /** Lee un decimal mayor que cero, o igual a cero si se permite. */
    private static double leerDecimal(String mensaje, boolean permiteCero) {
        while (true) {
            try {
                double valor = Double.parseDouble(leerLinea(mensaje));
                boolean enRango = permiteCero ? valor >= 0 : valor > 0;
                if (enRango && !Double.isInfinite(valor)) {
                    return valor;
                }
                System.out.println(permiteCero
                        ? "El valor no puede ser negativo."
                        : "El valor debe ser mayor que cero.");
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Usa punto decimal y no uses comas.");
            }
        }
    }
}
