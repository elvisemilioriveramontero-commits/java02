package vic.presentacion;

import vic.dominio.Medicina;
import vic.infraestructura.MedicinaRepositorio;
import java.util.List;
import javax.swing.*;
import java.awt.BorderLayout;

public class MedicinaVentana implements MedicinaSalida {

    // Atributos
    private MedicinaRepositorio repo;
    private String titulo;
    private int ancho;
    private int alto;

    // Constructores
    public MedicinaVentana() {
        this(null, "Medicinas", 1050, 400);
    }

    public MedicinaVentana(String titulo, int ancho, int alto) {
        this(null, titulo, ancho, alto);
    }

    public MedicinaVentana(MedicinaRepositorio repo, String titulo, int ancho, int alto) {
        this.repo = repo;
        this.titulo = titulo;
        this.ancho = ancho;
        this.alto = alto;
    }

    // Métodos
    @Override
    public void show(List<Medicina> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    // Dibuja la ventana y su composición
    private void dibujar(List<Medicina> lista) {

        JFrame ventana = new JFrame(this.titulo);

        ventana.setSize(this.ancho, this.alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        // Crear la MedicinaTabla
        MedicinaTabla tabla = new MedicinaTabla(lista);

        // Crear el formulario
        MedicinaFormulario formulario = new MedicinaFormulario();

        // Configuración del lienzo de la ventana
        JPanel panelIzquierdo = new JPanel(new BorderLayout());

        panelIzquierdo.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        panelIzquierdo.add(formulario.getPanel(), BorderLayout.NORTH);

        // Agregación de los objetos a la ventana
        ventana.add(panelIzquierdo, BorderLayout.WEST);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);

        // Configurar el evento click de la tabla de medicinas
        tabla.getTabla().getSelectionModel().addListSelectionListener(
            e -> {
                if (!e.getValueIsAdjusting()) {

                    Medicina medicina = tabla.getMedicinaSeleccionada();

                    if (medicina != null) {
                        formulario.cargarDatos(medicina);
                    }
                }
            }
        );

        // Configuración del evento click en el botón grabar
        formulario.getBtnGrabar().addActionListener(
            e -> {
                Medicina medicina = formulario.leerDatos();
                repo.grabar(medicina);
            }
        );

        ventana.setVisible(true);
    }
}