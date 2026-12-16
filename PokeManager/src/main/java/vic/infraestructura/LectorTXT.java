package vic.infraestructura;
import vic.dominio.*;
import vic.aplicacion.*;
import vic.presentacion.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;

public class LectorTXT implements LectorPokemon
{
    @Override
    public List<Pokemon> leer(String nombreArchivo)
        throws Exception
    {
        List<Pokemon> pokemones = new ArrayList<>();

        List<String> datos =
            Files.readAllLines(Path.of(nombreArchivo));

        int numeroLinea = 0;

        for (String linea : datos)
        {
            numeroLinea++;

            if (linea.isBlank())
            {
                continue;
            }

            String[] campos = linea.split(";", -1);

            if (campos.length != 5)
            {
                throw new PokemonException(
                    "Cantidad incorrecta de campos en linea "
                    + numeroLinea);
            }

            try
            {
                Pokemon pokemon =
                    ValidadorPokemon.validarYCrear(
                        campos[0],
                        campos[1],
                        campos[2],
                        campos[3],
                        campos[4]
                    );

                pokemones.add(pokemon);
            }
            catch (PokemonException e)
            {
                throw new PokemonException(
                    "Linea " + numeroLinea + ": "
                    + e.getMessage());
            }
        }

        return pokemones;
    }
}
