package vic;

import vic.dominio.Pokemon;
import vic.dominio.Configuracion;
import vic.aplicacion.ConfiguracionFactory;
import vic.aplicacion.PokemonRepositorioFactory;
import vic.aplicacion.PokemonSalidaFactory;
import vic.infraestructura.LectorPokemon;
import vic.presentacion.SalidaPokemon;
import vic.presentacion.SalidaConsola;

import java.util.List;

public class App {

    public static void main(String[] args) {

        SalidaPokemon salida = new SalidaConsola();

        try {

            Configuracion config =
                ConfiguracionFactory.get();

            String nombreArchivo =
                config.getNombreArchivo();

            LectorPokemon repo =
                PokemonRepositorioFactory.get(config);

            salida =
                PokemonSalidaFactory.get(config, repo);

            List<Pokemon> lista =
                repo.leer(nombreArchivo);

            salida.mostrar(lista);

        } catch (Exception e) {

            try {

                salida.mostrarError(e.getMessage());

            } catch (Exception errorSalida) {

                System.err.println(
                    errorSalida.getMessage()
                );
            }
        }
    }
}