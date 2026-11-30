/**
 * Administra las parcelas de la comunidad usando un arreglo estatico
 * unidimensional de objetos Parcela.
 */
public class GestionParcelas {
    public static final int CAPACIDAD = 10;

    private final Parcela[] parcelas = new Parcela[CAPACIDAD];
    private int total = 0; // posiciones ocupadas del arreglo

    public boolean estaLlena() {
        return total == CAPACIDAD;
    }

    public int getTotal() {
        return total;
    }

    /** Devuelve la parcela de la posicion indicada o null si no esta ocupada. */
    public Parcela obtener(int indice) {
        if (indice < 0 || indice >= total) {
            return null;
        }
        return parcelas[indice];
    }

    /** Busqueda secuencial por numero. Devuelve null si no existe. */
    public Parcela buscar(int numero) {
        for (int i = 0; i < total; i++) {
            if (parcelas[i].getNumero() == numero) {
                return parcelas[i];
            }
        }
        return null;
    }

    /**
     * Da de alta una parcela en la siguiente posicion libre.
     * Devuelve false si el arreglo esta lleno o el numero ya existe.
     */
    public boolean darDeAlta(int numero, String tipoCultivo, double hectareas) {
        if (estaLlena() || buscar(numero) != null) {
            return false;
        }
        parcelas[total] = new Parcela(numero, tipoCultivo, hectareas);
        total++;
        return true;
    }

    /** Cambia el cultivo de la temporada. Devuelve false si la parcela no existe. */
    public boolean actualizarCultivo(int numero, String nuevoCultivo) {
        Parcela parcela = buscar(numero);
        if (parcela == null) {
            return false;
        }
        parcela.setTipoCultivo(nuevoCultivo);
        return true;
    }

    /** Registra el apoyo anual. Devuelve false si la parcela no existe. */
    public boolean registrarApoyo(int numero, double monto) {
        Parcela parcela = buscar(numero);
        if (parcela == null) {
            return false;
        }
        parcela.setMontoApoyo(monto);
        return true;
    }
}
