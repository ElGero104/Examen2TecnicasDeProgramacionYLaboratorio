package modelos;

public class Maritimo extends Envio {

    private static final double TARIFA_KM = 800;
    private static final double RECARGO_KG = 1000;

    public Maritimo(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return (getDistancia() * TARIFA_KM) + (getPeso() * RECARGO_KG);
    }

    @Override
    public String getTipo() {
        return "Maritimo";
    }

    @Override
    public String toString() {
        return "Maritimo [Codigo=" + getCodigo() + ", Cliente=" + getCliente() + "]";
    }

}
