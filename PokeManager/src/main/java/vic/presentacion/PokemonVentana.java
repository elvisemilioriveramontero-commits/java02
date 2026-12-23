package vic.presentacion;

import vic.dominio.Pokemon;
import vic.infraestructura.LectorPokemon;
import java.util.List;
import javax.swing.*;
import java.awt.BorderLayout;

public class PokemonVentana implements SalidaPokemon {

    // Atributos
    private LectorPokemon repo;

    // Constructores
    public PokemonVentana() {
        this(null);
    }

    public PokemonVentana(LectorPokemon repo) {
        this.repo = repo;
    }

    // Metodos
    @Override
    public void mostrar(List<Pokemon> pokemones) {

        SwingUtilities.invokeLater(() -> {

            JFrame ventana = new JFrame("PokeManager");

            PokemonTabla tabla =
                new PokemonTabla(pokemones);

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

            // Configurar el evento click de la tabla
            tabla.getTabla().getSelectionModel()
                .addListSelectionListener(
                    e -> {
                        if (!e.getValueIsAdjusting()) {

                            Pokemon pokemon =
                                tabla.getPokemonSeleccionado();

                            if (pokemon != null) {
                                formulario.cargarDatos(pokemon);
                            }
                        }
                    }
                );

            // Configurar el evento click del boton Grabar
            formulario.getBtnGrabar().setEnabled(repo != null);

            formulario.getBtnGrabar().addActionListener(
                e -> {

                    try {

                        Pokemon pokemon =
                            formulario.leerDatos();

                        if (repo.grabar(pokemon)) {

                            JOptionPane.showMessageDialog(
                                ventana,
                                "Pokemon grabado correctamente"
                            );
                        }

                    } catch (Exception ex) {

                        mostrarError(ex.getMessage());
                    }
                }
            );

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