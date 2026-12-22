package vic.infraestructura;

import vic.dominio.Medicina;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Path;
import java.nio.file.Files;
import com.google.gson.*;

public class MedicinaRepositorioJSON implements MedicinaRepositorio {

    // Atributos
    private String nombreArchivo;

    // Constructor
    public MedicinaRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public boolean grabar(Medicina medicina) {
        return false;
    }

    @Override
    public List<Medicina> getAll() {

        List<Medicina> lista = new ArrayList<>();

        try {

            String contenido = Files.readString(Path.of(nombreArchivo));

            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();

            for (JsonElement fila : datos) {

                JsonObject campos = fila.getAsJsonObject();

                String codigo = campos.get("codigo").getAsString();
                String nombre = campos.get("nombre").getAsString();
                String laboratorio = campos.get("laboratorio").getAsString();

                Medicina medicina = new Medicina(
                    codigo,
                    nombre,
                    laboratorio
                );

                lista.add(medicina);
            }

        } catch (Exception e) {
            String mensaje = "Error al consultar el archivo JSON";
            throw new RuntimeException(mensaje, e);
        }

        return lista;
    }
}