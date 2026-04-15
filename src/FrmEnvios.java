import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import javax.swing.WindowConstants;

import modelos.TipoTransporte;
import servicios.ListarEnvios;

public class FrmEnvios extends JFrame {

    private JTable tblEnvios;
    private JPanel pnlGeneral;
    private JTextField txtNumero;
    private JTextField txtCliente;
    private JTextField txtPeso;
    private JTextField txtDistancia;
    private JComboBox<TipoTransporte> cmbTipoTransporte;

    public FrmEnvios() {
        setTitle("Operador Logistico");
        setSize(750, 400);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        JToolBar tbEnvios = new JToolBar();

        JButton btnAgregar = new JButton();
        btnAgregar.setIcon(new ImageIcon(getClass().getResource("/iconos/Agregar.png")));
        btnAgregar.setToolTipText("Agregar Envio");
        btnAgregar.addActionListener(evt -> btnAgregarClick());
        tbEnvios.add(btnAgregar);

        JButton btnQuitar = new JButton();
        btnQuitar.setIcon(new ImageIcon(getClass().getResource("/iconos/Retirar.png")));
        btnQuitar.setToolTipText("Quitar Envio");
        
        btnQuitar.addActionListener(evt -> 
            btnQuitarClick());
            
        tbEnvios.add(btnQuitar);

        JPanel pnlEnvios = new JPanel();
        pnlEnvios.setLayout(null);
        pnlEnvios.setPreferredSize(new Dimension(710, 320));

        pnlGeneral = new JPanel();
        pnlGeneral.setBounds(0, 0, 710, 120);
        pnlGeneral.setLayout(null);

        JLabel lblNumero = new JLabel("Numero");
        lblNumero.setBounds(15, 15, 100, 25);
        pnlGeneral.add(lblNumero);

        txtNumero = new JTextField();
        txtNumero.setBounds(130, 15, 115, 25);
        pnlGeneral.add(txtNumero);

        JLabel lblCliente = new JLabel("Cliente");
        lblCliente.setBounds(15, 50, 100, 25);
        pnlGeneral.add(lblCliente);

        txtCliente = new JTextField();
        txtCliente.setBounds(130, 50, 115, 25);
        pnlGeneral.add(txtCliente);

        JLabel lblPeso = new JLabel("Peso");
        lblPeso.setBounds(15, 85, 100, 25);
        pnlGeneral.add(lblPeso);

        txtPeso = new JTextField();
        txtPeso.setBounds(130, 85, 115, 25);
        pnlGeneral.add(txtPeso);

        JLabel lblTipo = new JLabel("Tipo");
        lblTipo.setBounds(300, 15, 100, 25);
        pnlGeneral.add(lblTipo);

        cmbTipoTransporte = new JComboBox<>();
        cmbTipoTransporte.setBounds(420, 15, 115, 25);
        cmbTipoTransporte.setModel(new DefaultComboBoxModel<>(TipoTransporte.values()));
        pnlGeneral.add(cmbTipoTransporte);

        JLabel lblDistancia = new JLabel("Distancia en KM");
        lblDistancia.setBounds(300, 50, 100, 25);
        pnlGeneral.add(lblDistancia);

        txtDistancia = new JTextField();
        txtDistancia.setBounds(420, 50, 115, 25);
        pnlGeneral.add(txtDistancia);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(300, 85, 107, 25);
        btnGuardar.addActionListener(evt -> btnGuardarClick());
        pnlGeneral.add(btnGuardar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(430, 85, 107, 25);

        btnCancelar.addActionListener(evt -> {
            txtNumero.setText("");
            txtCliente.setText("");
            txtPeso.setText("");
            txtDistancia.setText("");
            cmbTipoTransporte.setSelectedIndex(0);
            txtNumero.requestFocus();
        });
        
        pnlGeneral.add(btnCancelar);

        tblEnvios = new JTable();
        JScrollPane spListaEnvios = new JScrollPane(tblEnvios);
        spListaEnvios.setBounds(0, 130, 710, 160);

        ListarEnvios.mostrar(tblEnvios);

        pnlEnvios.add(pnlGeneral);
        pnlEnvios.add(spListaEnvios);

        JScrollPane spEnvios = new JScrollPane(pnlEnvios);
        spEnvios.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        add(tbEnvios, BorderLayout.NORTH);
        add(spEnvios, BorderLayout.CENTER);
        setLocationRelativeTo(null);
    }

    private void btnAgregarClick() {
        btnGuardarClick();
    }

    private void btnQuitarClick() {
        if (tblEnvios.getSelectedRow() >= 0) {
            if (JOptionPane.showConfirmDialog(this, "Esta seguro de retirar el envio?", "",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                ListarEnvios.eliminar(tblEnvios.getSelectedRow());
                ListarEnvios.mostrar(tblEnvios);
                txtNumero.setText("");
                txtCliente.setText("");
                txtPeso.setText("");
                txtDistancia.setText("");
                cmbTipoTransporte.setSelectedIndex(0);
                txtNumero.requestFocus();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un envio");
        }
    }

    private void btnGuardarClick() {
        String codigo = txtNumero.getText().trim();
        String cliente = txtCliente.getText().trim();
        String pesoTexto = txtPeso.getText().trim();
        String distanciaTexto = txtDistancia.getText().trim();

        if (codigo.isEmpty() || cliente.isEmpty() || pesoTexto.isEmpty() || distanciaTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
            return;
        }

        try {
            double peso = Double.parseDouble(pesoTexto);
            double distancia = Double.parseDouble(distanciaTexto);
            TipoTransporte tipo = (TipoTransporte) cmbTipoTransporte.getSelectedItem();

            var envioAgregado = ListarEnvios.agregar(tipo, codigo, cliente, peso, distancia);
            if (envioAgregado != null) {
                ListarEnvios.mostrar(tblEnvios);
                txtNumero.setText("");
                txtCliente.setText("");
                txtPeso.setText("");
                txtDistancia.setText("");
                cmbTipoTransporte.setSelectedIndex(0);
                txtNumero.requestFocus();
            } else {
                JOptionPane.showMessageDialog(this, "El codigo ya existe.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Peso y distancia deben ser valores numericos.");
        }
    }
}
