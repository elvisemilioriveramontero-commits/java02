package vic.presentacion;
import vic.dominio.*;
import vic.aplicacion.*;
import vic.infraestructura.*;

import java.util.List;

public class SalidaConsola implements SalidaPokemon
{
    @Override
    public void mostrar(List<Pokemon> pokemones)
    {
        System.out.print(formatear(pokemones));
    }

    @Override
    public void mostrarError(String mensaje)
    {
        System.err.println("Error: " + mensaje);
    }
}
