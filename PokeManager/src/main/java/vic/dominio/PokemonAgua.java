package vic.dominio;

public class PokemonAgua extends Pokemon {

    private int presionAgua;

    public PokemonAgua(String codigo, String nombre,
                       int nivel, int ataque, int presionAgua) {

        super(codigo, nombre, "Agua", nivel, ataque);
        this.presionAgua = presionAgua;
    }

    public void lanzarAgua() {
        System.out.println("Lanza agua con una presion de "
                           + presionAgua + " PSI.");
    }
}