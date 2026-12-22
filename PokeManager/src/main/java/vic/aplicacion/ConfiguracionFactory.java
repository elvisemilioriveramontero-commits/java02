package vic.aplicacion;

import vic.dominio.Configuracion;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.*;

public class ConfiguracionFactory {

    public static Configuracion get() {

        try {
            String contenido = Files.readString(Path.of("config.json"));

            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();

            for (JsonElement elemento : datos) {

                JsonObject campos = elemento.getAsJsonObject();

                Configuracion config = new Configuracion(
                    campos.get("tipoEntrada").getAsString(),
                    campos.get("nombreArchivo").getAsString(),
                    campos.get("tipoSalida").getAsString(),
                    campos.get("nombreArchivoHTML").getAsString(),
                    campos.get("nombrePlantillaHTML").getAsString(),
                    campos.get("DB_Database").getAsString(),
                    campos.get("DB_User").getAsString(),
                    campos.get("DB_Password").getAsString()
                );

                return config;
            }

            throw new RuntimeException("Configuracion vacia");

        } catch (Exception e) {

            String mensaje = "Error al leer la configuracion";

            throw new RuntimeException(mensaje, e);
        }
    }
}