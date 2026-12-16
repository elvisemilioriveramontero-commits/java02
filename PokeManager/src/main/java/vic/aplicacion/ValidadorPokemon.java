package vic.aplicacion;
import vic.dominio.*;
import vic.infraestructura.*;
import vic.presentacion.*;

public class ValidadorPokemon
{
    public static Pokemon validarYCrear(
        String codigo,
        String nombre,
        String tipo,
        String nivelTexto,
        String ataqueTexto) throws PokemonException
    {
        if (codigo == null || codigo.isBlank())
        {
            throw new PokemonException(
                "El codigo es obligatorio");
        }

        if (nombre == null || nombre.isBlank())
        {
            throw new PokemonException(
                "El nombre es obligatorio");
        }

        if (tipo == null || tipo.isBlank())
        {
            throw new PokemonException(
                "El tipo es obligatorio");
        }

        int nivel;
        int ataque;

        try
        {
            nivel = Integer.parseInt(nivelTexto);
            ataque = Integer.parseInt(ataqueTexto);
        }
        catch (NumberFormatException e)
        {
            throw new PokemonException(
                "El nivel y ataque deben ser numeros enteros");
        }

        if (nivel < 1 || nivel > 100)
        {
            throw new PokemonException(
                "El nivel debe estar entre 1 y 100");
        }

        if (ataque < 0)
        {
            throw new PokemonException(
                "El ataque no puede ser negativo");
        }

        return new Pokemon(
            codigo.trim(),
            nombre.trim(),
            tipo.trim(),
            nivel,
            ataque
        );
    }
}
