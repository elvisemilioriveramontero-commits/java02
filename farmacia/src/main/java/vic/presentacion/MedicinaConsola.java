package vic.presentacion;

import vic.dominio.Medicina;
import java.util.List;

public class MedicinaConsola implements MedicinaSalida{

    // Atributos

    // Constructor

    // Metodos
    @Override
    public void show(List<Medicina> lista){
        int contador = 0;

        for(Medicina medicina : lista){
            contador++;

            System.out.println(" " + contador + ": " +
                medicina.getCodigo() + ": " +
                medicina.getNombre() + " " +
                medicina.getLaboratorio());
        }
    }
}