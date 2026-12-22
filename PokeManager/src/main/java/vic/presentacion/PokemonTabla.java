package vic.presentacion;

import vic.dominio.Pokemon;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;

public class PokemonTabla {

    private JPanel panel;
    private JTable tabla;
    private DefaultTableModel modelo;

    public PokemonTabla(List<Pokemon> lista) {

        String[] columnas = {
            "Codigo", "Nombre", "Tipo", "Nivel", "Ataque"
        };

        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        for (Pokemon pokemon : lista) {

            Object[] fila = {
                pokemon.getCodigo(),
                pokemon.getNombre(),
                pokemon.getTipo(),
                pokemon.getNivel(),
                pokemon.getAtaque()
            };

            modelo.addRow(fila);
        }

        tabla = new JTable(modelo);

        panel = new JPanel(new BorderLayout());

        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public JPanel getPanel() {
        return panel;
    }
}