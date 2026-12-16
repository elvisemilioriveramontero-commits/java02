package vic.presentacion;
import vic.dominio.*;
import vic.aplicacion.*;
import vic.infraestructura.*;

import java.util.List;

public interface SalidaPokemon
{
    void mostrar(List<Pokemon> pokemones)
        throws Exception;

    void mostrarError(String mensaje)
        throws Exception;

    default String formatear(
        List<Pokemon> pokemones)
    {
        StringBuilder contenido = new StringBuilder();

        int contador = 0;

        for (Pokemon pokemon : pokemones)
        {
            contador++;

            contenido.append(contador)
                     .append(" - ")
                     .append(pokemon.toString())
                     .append(System.lineSeparator());
        }

        return contenido.toString();
    }
}
