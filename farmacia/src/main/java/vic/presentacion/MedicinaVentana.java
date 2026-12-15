package vic.presentacion;

import vic.dominio.Medicina;
import java.util.List;
import javax.swing.*;

public class MedicinaVentana implements MedicinaSalida{

    @Override
    public void show(List<Medicina> lista){

        JFrame ventana = new JFrame("Medicinas");

        JTextArea texto = new JTextArea();
        texto.setEditable(false);

        int contador = 0;

        for(Medicina medicina : lista){
            contador++;

            texto.append(" " + contador + ": " +
                medicina.getCodigo() + ": " +
                medicina.getNombre() + " " +
                medicina.getLaboratorio() + "\n");
        }

        ventana.add(new JScrollPane(texto));
        ventana.setSize(500, 300);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}