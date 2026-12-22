package vic.presentacion;

import vic.dominio.Medicina;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MedicinaTabla {

    // Atributos
    private JScrollPane panel;
    private JTable tabla;
    private List<Medicina> lista;

    // Constructor
    public MedicinaTabla(List<Medicina> lista) {

        this.lista = lista;

        String[] columnas = {
            "Código", "Nombre", "Laboratorio",
            "Precio", "Stock", "Fecha de vencimiento"
        };

        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        for (Medicina medicina : lista) {

            Object[] fila = {
                medicina.getCodigo(),
                medicina.getNombre(),
                medicina.getLaboratorio(),
                medicina.getPrecio(),
                medicina.getStock(),
                medicina.getFechaVencimiento()
            };

            modelo.addRow(fila);
        }

        this.tabla = new JTable(modelo);
        this.panel = new JScrollPane(tabla);
    }

    // Métodos
    public JScrollPane getPanel() {
        return panel;
    }

    public JTable getTabla() {
        return tabla;
    }

    public Medicina getMedicinaSeleccionada() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            return null;
        }

        return lista.get(tabla.convertRowIndexToModel(fila));
    }
}