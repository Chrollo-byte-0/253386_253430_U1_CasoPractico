/**
 * Representa una parcela inscrita en el programa de apoyo gubernamental.
 */
public class Parcela {
    private final int numero;
    private String tipoCultivo;
    private final double hectareas;
    private double montoApoyo;

    /** Al dar de alta una parcela, el monto del apoyo siempre inicia en $0. */
    public Parcela(int numero, String tipoCultivo, double hectareas) {
        this.numero = numero;
        this.tipoCultivo = tipoCultivo;
        this.hectareas = hectareas;
        this.montoApoyo = 0;
    }

    public int getNumero() {
        return numero;
    }

    public String getTipoCultivo() {
        return tipoCultivo;
    }

    public double getHectareas() {
        return hectareas;
    }

    public double getMontoApoyo() {
        return montoApoyo;
    }

    public void setTipoCultivo(String tipoCultivo) {
        this.tipoCultivo = tipoCultivo;
    }

    public void setMontoApoyo(double montoApoyo) {
        this.montoApoyo = montoApoyo;
    }
}
