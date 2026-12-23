package vic.infraestructura;

import vic.dominio.*;
import vic.aplicacion.*;
import vic.presentacion.*;

import java.util.List;

public interface LectorPokemon {

    List<Pokemon> leer(String nombreArchivo)
        throws Exception;

    default boolean grabar(Pokemon pokemon) {
        throw new UnsupportedOperationException(
            "Este repositorio no permite grabar Pokemon"
        );
    }
}