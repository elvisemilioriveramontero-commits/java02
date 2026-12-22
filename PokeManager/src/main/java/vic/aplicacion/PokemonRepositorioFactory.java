package vic.aplicacion;

import vic.dominio.Configuracion;
import vic.infraestructura.LectorPokemon;
import vic.infraestructura.LectorTXT;
import vic.infraestructura.LectorJSON;
import vic.infraestructura.LectorDB;

public class PokemonRepositorioFactory {

    public static LectorPokemon get(Configuracion config) {

        switch (config.getTipoEntrada()) {

            case "TXT" -> {
                return new LectorTXT();
            }

            case "JSON" -> {
                return new LectorJSON();
            }

            case "DB" -> {
                return new LectorDB(
                    config.getDB_Database(),
                    config.getDB_User(),
                    config.getDB_Password()
                );
            }

            default -> {
                throw new RuntimeException(
                    "Error al crear el repositorio"
                );
            }
        }
    }
}