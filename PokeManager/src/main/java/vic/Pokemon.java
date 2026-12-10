package vic;

public class Pokemon {

    private String codigo;
    private String nombre;
    private String tipo;
    private int nivel;
    private int ataque;

    @Override
    public String toString() {
        return codigo + " | " + nombre + " | " + tipo
                + " | Nivel: " + nivel
                + " | Ataque: " + ataque;
    }
}
