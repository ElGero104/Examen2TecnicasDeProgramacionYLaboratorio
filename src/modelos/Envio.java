package modelos;

import java.text.DecimalFormat;

public abstract class Envio {

    private String codigo;
    private String cliente;
    private double peso;
    private double distancia;

    public Envio(String codigo, String cliente, double peso, double distancia) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.peso = peso;
        this.distancia = distancia;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getCliente() {
        return cliente;
    }

    public double getPeso() {
        return peso;
    }

    public double getDistancia() {
        return distancia;
    }

    public abstract String getTipo();

    public abstract double calcularTarifa();

    public String[] getDatos() {
        DecimalFormat df = new DecimalFormat("#,##0.00");
        return new String[] {
                getTipo(),
                getCodigo(),
                getCliente(),
                df.format(getPeso()),
                df.format(getDistancia()),
                df.format(calcularTarifa())
        };
    }

    public String getTarifaFormateada() {
        DecimalFormat df = new DecimalFormat("#,##0.00");
        return df.format(calcularTarifa());
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " [Codigo=" + codigo + ", Cliente=" + cliente + "]";
    }

}
