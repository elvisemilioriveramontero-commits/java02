package vic.aplicacion;

import vic.dominio.Configuracion;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.*;

public class ConfiguracionFactory {

    public static Configuracion get() {

        try {

            String datos = Files.readString(
                Path.of("config.json")
            );

            JsonArray arreglo =
                JsonParser.parseString(datos).getAsJsonArray();

            JsonObject objeto =
                arreglo.get(0).getAsJsonObject();

            String tipoEntrada =
                objeto.get("tipoEntrada").getAsString();

            String nombreArchivo =
                objeto.get("nombreArchivo").getAsString();

            String tipoSalida =
                objeto.get("tipoSalida").getAsString();

            String nombreArchivoHTML =
                objeto.get("nombreArchivoHTML").getAsString();

            String nombrePlantillaHTML =
                objeto.get("nombrePlantillaHTML").getAsString();

            String dbDatabase =
                objeto.get("DB_Database").getAsString();

            String dbUser =
                objeto.get("DB_User").getAsString();

            String dbPassword =
                objeto.get("DB_Password").getAsString();

            return new Configuracion(
                tipoEntrada,
                nombreArchivo,
                tipoSalida,
                nombreArchivoHTML,
                nombrePlantillaHTML,
                dbDatabase,
                dbUser,
                dbPassword
            );

        } catch (Exception e) {
            throw new RuntimeException(
                "Error al leer la configuracion", e
            );
        }
    }
}