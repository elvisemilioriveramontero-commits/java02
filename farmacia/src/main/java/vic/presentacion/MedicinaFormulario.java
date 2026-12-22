package vic.presentacion;

import vic.dominio.Medicina;
import javax.swing.*;
import java.awt.GridLayout;

public class MedicinaFormulario {

    // Atributos
    private JPanel panel;

    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JTextField txtStock;
    private JTextField txtLaboratorio;
    private JTextField txtFechaVencimiento;

    private JButton btnGrabar;
    private JButton btnBorrar;

    // Constructor
    public MedicinaFormulario() {

        JLabel lblCodigo = new JLabel("Código:");
        JLabel lblNombre = new JLabel("Medicina:");
        JLabel lblPrecio = new JLabel("Precio:");
        JLabel lblStock = new JLabel("Stock:");
        JLabel lblLaboratorio = new JLabel("Laboratorio:");
        JLabel lblFechaVencimiento = new JLabel("Vencimiento:");

        this.txtCodigo = new JTextField(12);
        this.txtNombre = new JTextField(12);
        this.txtPrecio = new JTextField(12);
        this.txtStock = new JTextField(12);
        this.txtLaboratorio = new JTextField(12);
        this.txtFechaVencimiento = new JTextField(12);

        this.btnGrabar = new JButton("Grabar");
        this.btnBorrar = new JButton("Borrar");

        this.panel = new JPanel(new GridLayout(0, 2, 5, 5));

        panel.add(lblCodigo);
        panel.add(txtCodigo);

        panel.add(lblNombre);
        panel.add(txtNombre);

        panel.add(lblPrecio);
        panel.add(txtPrecio);

        panel.add(lblStock);
        panel.add(txtStock);

        panel.add(lblLaboratorio);
        panel.add(txtLaboratorio);

        panel.add(lblFechaVencimiento);
        panel.add(txtFechaVencimiento);

        panel.add(btnGrabar);
        panel.add(btnBorrar);
    }

    // Métodos getters
    public JPanel getPanel() {
        return panel;
    }

    public JButton getBtnGrabar() {
        return btnGrabar;
    }

    public JButton getBtnBorrar() {
        return btnBorrar;
    }

    // Método para leer datos del formulario
    public Medicina leerDatos() {

        String codigo = this.txtCodigo.getText();
        String nombre = this.txtNombre.getText();
        String laboratorio = this.txtLaboratorio.getText();
        String precio = this.txtPrecio.getText();
        String stock = this.txtStock.getText();
        String fechavencimiento = this.txtFechaVencimiento.getText();

        Medicina medicina = new Medicina(
            codigo,
            nombre,
            laboratorio,
            precio,
            stock,
            fechavencimiento
        );

        return medicina;
    }

    // Método para cargar datos al formulario
    public void cargarDatos(Medicina medicina) {

        this.txtCodigo.setText(medicina.getCodigo());
        this.txtNombre.setText(medicina.getNombre());
        this.txtPrecio.setText(medicina.getPrecio());
        this.txtStock.setText(medicina.getStock());
        this.txtLaboratorio.setText(medicina.getLaboratorio());
        this.txtFechaVencimiento.setText(medicina.getFechaVencimiento());
    }
}