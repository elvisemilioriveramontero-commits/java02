package vic.aplicacion;

import vic.infraestructura.LectorPokemon;
import vic.infraestructura.LectorTXT;
import vic.infraestructura.LectorJSON;

public class PokemonRepositorioFactory{

    public static LectorPokemon get(String tipoArchivo){
        switch(tipoArchivo){
            case "TXT" -> { return new LectorTXT(); }
            case "JSON" -> { return new LectorJSON(); }
            default -> { throw new RuntimeException("Error al crear el repositorio"); }
        }
    }
}