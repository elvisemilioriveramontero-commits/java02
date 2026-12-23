package vic.aplicacion;

import vic.dominio.Configuracion;
import vic.infraestructura.LectorPokemon;
import vic.presentacion.SalidaPokemon;
import vic.presentacion.SalidaConsola;
import vic.presentacion.SalidaHTML;
import vic.presentacion.SalidaLog;
import vic.presentacion.PokemonVentana;

public class PokemonSalidaFactory {

    public static SalidaPokemon get(Configuracion config) {
        return get(config, null);
    }

    public static SalidaPokemon get(
        Configuracion config,
        LectorPokemon repo
    ) {

        switch (config.getTipoSalida()) {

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

            case "VENTANA" -> {
                return new PokemonVentana(repo);
            }

            default -> {
                throw new RuntimeException(
                    "Error al crear la salida"
                );
            }
        }
    }
}