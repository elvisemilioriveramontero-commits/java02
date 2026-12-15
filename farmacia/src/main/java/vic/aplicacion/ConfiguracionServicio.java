package vic.aplicacion;

import vic.dominio.Configuracion;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.*;

public class ConfiguracionServicio{

    // Métodos
    public Configuracion get(String nombreArchivo){
        try{
            String contenido = Files.readString(Path.of(nombreArchivo));

            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();

            JsonObject campos = datos.get(0).getAsJsonObject();

            String tipoArchivo = campos.get("tipoArchivo").getAsString();
            String archivo = campos.get("nombreArchivo").getAsString();
            String tipoSalida = campos.get("tipoSalida").getAsString();
            String nombreArchivoHTML = campos.get("nombreArchivoHTML").getAsString();
            String nombrePlantillaHTML = campos.get("nombrePlantillaHTML").getAsString();

            return new Configuracion(
                tipoArchivo,
                archivo,
                tipoSalida,
                nombreArchivoHTML,
                nombrePlantillaHTML
            );

        }catch(Exception e){
            throw new RuntimeException("Error al leer la configuracion", e);
        }
    }
}