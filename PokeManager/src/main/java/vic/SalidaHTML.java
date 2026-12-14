package vic;

import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;

public class SalidaHTML implements SalidaPokemon
{
    @Override
    public void mostrar(List<Pokemon> pokemones)
        throws Exception
    {
        StringBuilder html = new StringBuilder();

        html.append("<!DOCTYPE html>");
        html.append("<html lang='es'>");
        html.append("<head>");
        html.append("<meta charset='UTF-8'>");
        html.append("<title>PokeManager</title>");
        html.append("</head>");
        html.append("<body>");

        html.append("<h1>PokeManager</h1>");
        html.append("<h2>Lista de Pokemon</h2>");

        html.append("<table border='1' cellpadding='10'>");

        html.append("<tr>");
        html.append("<th>Codigo</th>");
        html.append("<th>Nombre</th>");
        html.append("<th>Tipo</th>");
        html.append("<th>Nivel</th>");
        html.append("<th>Ataque</th>");
        html.append("</tr>");

        for (Pokemon pokemon : pokemones)
        {
            html.append("<tr>");

            html.append("<td>")
                .append(escapar(pokemon.getCodigo()))
                .append("</td>");

            html.append("<td>")
                .append(escapar(pokemon.getNombre()))
                .append("</td>");

            html.append("<td>")
                .append(escapar(pokemon.getTipo()))
                .append("</td>");

            html.append("<td>")
                .append(pokemon.getNivel())
                .append("</td>");

            html.append("<td>")
                .append(pokemon.getAtaque())
                .append("</td>");

            html.append("</tr>");
        }

        html.append("</table>");
        html.append("</body>");
        html.append("</html>");

        Files.writeString(
            Path.of("resultado.html"),
            html.toString());
    }

    @Override
    public void mostrarError(String mensaje)
        throws Exception
    {
        String html =
            "<!DOCTYPE html><html lang='es'>"
            + "<head><meta charset='UTF-8'></head>"
            + "<body><h1>Error</h1><p>"
            + escapar(mensaje)
            + "</p></body></html>";

        Files.writeString(
            Path.of("resultado.html"), html);
    }

    private String escapar(String texto)
    {
        return texto.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}