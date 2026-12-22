package vic;

import vic.dominio.PokemonFuego;
import vic.dominio.PokemonAgua;

public class PruebaHerencia {

    public static void main(String[] args) {

        PokemonFuego charmander = new PokemonFuego(
            "P0004", "Charmander", 20, 52, 800
        );

        PokemonAgua squirtle = new PokemonAgua(
            "P0007", "Squirtle", 18, 48, 100
        );

        System.out.println("POKEMON DE FUEGO");

        charmander.mostrarDatos();
        charmander.atacar();
        charmander.lanzarLlamas();

        System.out.println("------------------------");

        System.out.println("POKEMON DE AGUA");

        squirtle.mostrarDatos();
        squirtle.atacar();
        squirtle.lanzarAgua();
    }
}