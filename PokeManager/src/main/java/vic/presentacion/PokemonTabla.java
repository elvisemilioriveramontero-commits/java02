package vic.presentacion;

import vic.dominio.Pokemon;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PokemonTabla {

    // Atributos
    private JScrollPane panel;
    private JTable tabla;
    private List<Pokemon> pokemones;

    // Constructor
    public PokemonTabla(List<Pokemon> pokemones) {

        this.pokemones = pokemones;

        String[] columnas = {
            "Codigo",
            "Nombre",
            "Tipo",
            "Nivel",
            "Ataque"
        };

        DefaultTableModel modelo =
            new DefaultTableModel(columnas, 0) {

                @Override
                public boolean isCellEditable(
                    int fila, int columna
                ) {
                    return false;
                }
            };

        // Cargar los datos en la tabla
        for (Pokemon pokemon : pokemones) {

            Object[] fila = {
                pokemon.getCodigo(),
                pokemon.getNombre(),
                pokemon.getTipo(),
                pokemon.getNivel(),
                pokemon.getAtaque()
            };

            modelo.addRow(fila);
        }

        this.tabla = new JTable(modelo);

        this.panel = new JScrollPane(tabla);
    }

    // Metodos getters
    public JScrollPane getPanel() {
        return panel;
    }

    public JTable getTabla() {
        return tabla;
    }

    // Obtener el Pokemon seleccionado
    public Pokemon getPokemonSeleccionado() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            return null;
        }

        return pokemones.get(
            tabla.convertRowIndexToModel(fila)
        );
    }
}