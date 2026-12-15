package vic.presentacion;

import java.util.List;
import vic.dominio.Medicina;
import java.nio.file.Files;
import java.nio.file.Path;

public class MedicinaHTML implements MedicinaSalida{

    @Override
    public void show(List<Medicina> lista){

        String tabla = "<table>";

        for(Medicina medicina : lista){

            String codigo = medicina.getCodigo();
            String nombre = medicina.getNombre();
            String laboratorio = medicina.getLaboratorio();

            String fila = "<tr>";
            fila += "<td>" + codigo + "</td>";
            fila += "<td>" + nombre + "</td>";
            fila += "<td>" + laboratorio + "</td>";
            fila += "</tr>";

            tabla += fila;
        }

        tabla += "</table>";

        try{
            String plantilla = Files.readString(Path.of("plantillaHTML.txt"));

            plantilla = plantilla.replace("</listaMedicinas>", tabla);

            Files.writeString(Path.of("salida.html"), plantilla);

        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }
}