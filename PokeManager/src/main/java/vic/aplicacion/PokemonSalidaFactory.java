package vic.aplicacion;

import vic.dominio.Configuracion;
import vic.presentacion.SalidaPokemon;
import vic.presentacion.SalidaConsola;
import vic.presentacion.SalidaHTML;
import vic.presentacion.SalidaLog;

public class PokemonSalidaFactory{

    public static SalidaPokemon get(Configuracion config){

        switch(config.getTipoSalida()){

            case "CONSOLA" -> {
                return new SalidaConsola();
            }

            case "HTML" -> {
                return new SalidaHTML(
                    config.getNombrePlantillaHTML(),
                    config.getNombreArchivoHTML()
                );
            }

            case "LOG" -> {
                return new SalidaLog();
            }

            default -> {
                throw new RuntimeException("Error al crear la salida");
            }
        }
    }
}