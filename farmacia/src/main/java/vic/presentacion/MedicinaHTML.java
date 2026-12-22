package vic.presentacion;

import vic.dominio.Medicina;
import vic.dominio.Configuracion;
import vic.aplicacion.ConfiguracionFactory;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

public class MedicinaHTML implements MedicinaSalida {

    @Override
    public void show(List<Medicina> lista) {

        String tabla = "<table>";

        for (Medicina medicina : lista) {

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

        try {
            Configuracion config = ConfiguracionFactory.get();

            String plantilla = Files.readString(
                Path.of(config.getNombrePlantillaHTML()));

            plantilla = plantilla.replace("</ListaMedicinas>", tabla);

            Files.writeString(
                Path.of(config.getNombreArchivoHTML()),
                plantilla, StandardCharsets.UTF_8);

        } catch (Exception e) {
            String mensaje = "Error al generar archivos de salida HTML";
            throw new RuntimeException(mensaje, e);
        }
    }
}