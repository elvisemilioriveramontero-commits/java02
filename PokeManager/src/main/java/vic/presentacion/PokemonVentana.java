package vic.presentacion;

import vic.dominio.Pokemon;
import java.util.List;
import javax.swing.*;
import java.awt.BorderLayout;

public class PokemonVentana implements SalidaPokemon {

    @Override
    public void mostrar(List<Pokemon> pokemones) {

        SwingUtilities.invokeLater(() -> {

            JFrame ventana = new JFrame("PokeManager");

            PokemonTabla tabla = new PokemonTabla(pokemones);

            PokemonFormulario formulario =
                new PokemonFormulario();

            ventana.setLayout(new BorderLayout(10, 10));

            ventana.add(
                formulario.getPanel(),
                BorderLayout.WEST
            );

            ventana.add(
                tabla.getPanel(),
                BorderLayout.CENTER
            );

            ventana.setSize(950, 400);

            ventana.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
            );

            ventana.setLocationRelativeTo(null);

            ventana.setVisible(true);
        });
    }

    @Override
    public void mostrarError(String mensaje) {

        JOptionPane.showMessageDialog(
            null,
            mensaje,
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
}