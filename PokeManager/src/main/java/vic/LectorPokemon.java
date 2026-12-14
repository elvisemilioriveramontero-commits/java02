package vic;

import java.util.List;

public interface LectorPokemon
{
    List<Pokemon> leer(String nombreArchivo)
        throws Exception;
}