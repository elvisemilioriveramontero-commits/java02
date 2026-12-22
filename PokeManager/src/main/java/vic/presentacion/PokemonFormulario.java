package vic.presentacion;

import javax.swing.*;
import java.awt.*;

public class PokemonFormulario {

    private JPanel panel;

    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JTextField txtTipo;
    private JTextField txtNivel;
    private JTextField txtAtaque;

    private JButton btnGrabar;
    private JButton btnBorrar;

    public PokemonFormulario() {

        txtCodigo = new JTextField(12);
        txtNombre = new JTextField(12);
        txtTipo = new JTextField(12);
        txtNivel = new JTextField(12);
        txtAtaque = new JTextField(12);

        btnGrabar = new JButton("Grabar");
        btnBorrar = new JButton("Borrar");

        JPanel campos = new JPanel(
            new GridLayout(0, 2, 5, 5)
        );

        campos.add(new JLabel("Codigo:"));
        campos.add(txtCodigo);

        campos.add(new JLabel("Nombre:"));
        campos.add(txtNombre);

        campos.add(new JLabel("Tipo:"));
        campos.add(txtTipo);

        campos.add(new JLabel("Nivel:"));
        campos.add(txtNivel);

        campos.add(new JLabel("Ataque:"));
        campos.add(txtAtaque);

        JPanel botones = new JPanel(
            new GridLayout(1, 2, 5, 5)
        );

        botones.add(btnGrabar);
        botones.add(btnBorrar);

        JPanel formulario = new JPanel(
            new BorderLayout(5, 5)
        );

        formulario.setBorder(
            BorderFactory.createTitledBorder("Datos del Pokemon")
        );

        formulario.add(campos, BorderLayout.CENTER);
        formulario.add(botones, BorderLayout.SOUTH);

        panel = new JPanel(new BorderLayout());

        panel.add(formulario, BorderLayout.NORTH);
    }

    public JPanel getPanel() {
        return panel;
    }
}