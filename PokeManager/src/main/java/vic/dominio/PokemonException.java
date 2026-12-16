package vic.dominio;
import vic.aplicacion.*;
import vic.infraestructura.*;
import vic.presentacion.*;

public class PokemonException extends Exception
{
    public PokemonException(String mensaje)
    {
        super(mensaje);
    }
}
