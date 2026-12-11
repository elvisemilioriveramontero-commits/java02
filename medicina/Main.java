import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import com.google.gson.JsonParser;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class Main
{
    public static void main(String[] args)
    {
        try
        {
            if (args.length != 2)
            {
                System.out.println("Error: Se requiere el nombre del archivo y su tipo (JSON o TXT)");
                return;
            }

            String nombreArchivo = args[0];
            String tipoArchivo = args[1];

            // Caso 1: archivo TXT
            if (tipoArchivo.equals("TXT"))
            {
                List<String> datos = Files.readAllLines(Path.of(nombreArchivo));

                int contador = 0;

                for (String linea : datos)
                {
                    contador++;

                    String[] campos = linea.split(";");

                    String codigo = campos[0];
                    String nombre = campos[1];
                    String laboratorio = campos[2];
                    double precio = Double.parseDouble(campos[3]);
                    int cantidad = Integer.parseInt(campos[4]);

                    Medicina medicina = new Medicina(codigo, nombre, laboratorio, precio, cantidad);

                    System.out.println(" " + contador + " - " +
                        medicina.getCodigo() + ": " +
                        medicina.getNombre() + " " +
                        medicina.getLaboratorio() + " " +
                        medicina.getPrecio() + " " +
                        medicina.getCantidad());
                }
            }

            // Caso 2: archivo JSON
            else if (tipoArchivo.equals("JSON"))
            {
                String contenido = Files.readString(Path.of(nombreArchivo));

                JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();

                int contador = 0;

                for (JsonElement fila : datos)
                {
                    JsonObject campos = fila.getAsJsonObject();

                    String codigo = campos.get("codigo").getAsString();
                    String nombre = campos.get("nombre").getAsString();
                    String laboratorio = campos.get("laboratorio").getAsString();
                    double precio = campos.get("precio").getAsDouble();
                    int cantidad = campos.get("cantidad").getAsInt();

                    Medicina medicina = new Medicina(codigo, nombre, laboratorio, precio, cantidad);

                    contador++;

                    System.out.println(" " + contador + " - " +
                        medicina.getCodigo() + ": " +
                        medicina.getNombre() + " " +
                        medicina.getLaboratorio() + " " +
                        medicina.getPrecio() + " " +
                        medicina.getCantidad());
                }
            }
        }
        catch (Exception e)
        {
            System.out.println("Error al leer los datos del archivo: " + e.getMessage());
        }
    }
}