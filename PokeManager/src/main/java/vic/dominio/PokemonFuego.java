package vic.dominio;

public class PokemonFuego extends Pokemon {

    private int temperatura;

    public PokemonFuego(String codigo, String nombre,
                        int nivel, int ataque, int temperatura) {

        super(codigo, nombre, "Fuego", nivel, ataque);
        this.temperatura = temperatura;
    }

    public void lanzarLlamas() {
        System.out.println("Lanza llamas a "
                           + temperatura + " grados.");
    }
}