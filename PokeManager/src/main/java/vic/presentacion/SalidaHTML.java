package vic.presentacion;

import vic.dominio.Pokemon;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

public class SalidaHTML implements SalidaPokemon{

    // Atributos
    private String nombrePlantillaHTML;
    private String nombreArchivoHTML;

    // Constructor
    public SalidaHTML(String nombrePlantillaHTML, String nombreArchivoHTML){
        this.nombrePlantillaHTML = nombrePlantillaHTML;
        this.nombreArchivoHTML = nombreArchivoHTML;
    }

    // Metodos
    @Override
    public void mostrar(List<Pokemon> lista){

        String tabla = "<table border='1'>";

        tabla += "<tr>";
        tabla += "<th>Codigo</th>";
        tabla += "<th>Nombre</th>";
        tabla += "<th>Tipo</th>";
        tabla += "<th>Nivel</th>";
        tabla += "<th>Ataque</th>";
        tabla += "</tr>";

        for(Pokemon pokemon : lista){

            String fila = "<tr>";
            fila += "<td>" + escapar(pokemon.getCodigo()) + "</td>";
            fila += "<td>" + escapar(pokemon.getNombre()) + "</td>";
            fila += "<td>" + escapar(pokemon.getTipo()) + "</td>";
            fila += "<td>" + pokemon.getNivel() + "</td>";
            fila += "<td>" + pokemon.getAtaque() + "</td>";
            fila += "</tr>";

            tabla += fila;
        }

        tabla += "</table>";

        try{
            String plantilla = Files.readString(Path.of(nombrePlantillaHTML));

            plantilla = plantilla.replace("</ListaPokemon>", tabla);

            Files.writeString(Path.of(nombreArchivoHTML), plantilla, StandardCharsets.UTF_8);

        }catch(Exception e){
            String mensaje = "Error al generar archivo de salida HTML";
            throw new RuntimeException(mensaje, e);
        }
    }

    @Override
    public void mostrarError(String mensaje) throws Exception{
        Files.writeString(
            Path.of(nombreArchivoHTML),
            "<html><body><h1>Error</h1><p>" + escapar(mensaje) + "</p></body></html>",
            StandardCharsets.UTF_8
        );
    }

    private String escapar(String texto){
        return texto == null ? "" : texto.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;");
    }
}