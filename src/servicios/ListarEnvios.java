package servicios;

import modelos.Aereo;
import modelos.Envio;
import modelos.Maritimo;
import modelos.Terrestre;
import modelos.TipoTransporte;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ListarEnvios {

    private static final List<Envio> envios = new ArrayList<>();
    public static final String[] encabezados = new String[] {"Tipo", "Codigo", "Cliente", "Peso", "Distancia", "Costo"};

    public static void mostrar(JTable tabla) {
        String[][] datos = new String[envios.size()][encabezados.length];

        int fila = 0;
        for (Envio envio : envios) {
            int columna = 0;
            for (String dato : envio.getDatos()) {
                datos[fila][columna] = dato;
                columna++;
            }
            fila++;
        }

        DefaultTableModel dtm = new DefaultTableModel(datos, encabezados) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabla.setModel(dtm);
    }

    public static Envio agregar(TipoTransporte tipo, String codigo, String cliente,
                                double peso, double distancia) {
        if (existeCodigo(codigo)) {
            return null;
        }
        Envio envio = crearEnvio(tipo, codigo, cliente, peso, distancia);
        envios.add(envio);
        return envio;
    }

    public static boolean eliminar(int posicion) {
        if (posicion >= 0 && posicion < envios.size()) {
            envios.remove(posicion);
            return true;
        }
        return false;
    }

    public static List<Envio> getEnvios() {
        return new ArrayList<>(envios);
    }

    public static boolean existeCodigo(String codigo) {
        for (Envio e : envios) {
            if (e.getCodigo().equalsIgnoreCase(codigo)) {
                return true;
            }
        }
        return false;
    }

    public static Envio getEnvio(int posicion) {
        if (posicion >= 0 && posicion < envios.size()) {
            return envios.get(posicion);
        }
        return null;
    }

    private static Envio crearEnvio(TipoTransporte tipo, String codigo, String cliente, double peso, double distancia) {
        switch (tipo) {
            case TERRESTRE:
                return new Terrestre(codigo, cliente, peso, distancia);
            case AEREO:
                return new Aereo(codigo, cliente, peso, distancia);
            case MARITIMO:
                return new Maritimo(codigo, cliente, peso, distancia);
            default:
                throw new IllegalArgumentException("Tipo de transporte no soportado: " + tipo);
        }
    }
}
