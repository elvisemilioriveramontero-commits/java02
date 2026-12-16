package vic.presentacion;
import vic.dominio.*;
import vic.aplicacion.*;
import vic.infraestructura.*;

import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;

public class SalidaLog implements SalidaPokemon
{
    @Override
    public void mostrar(List<Pokemon> pokemones)
        throws Exception
    {
        String contenido =
            "Fecha: " + LocalDateTime.now() + "\n"
            + formatear(pokemones)
            + "------------------------\n";

        guardar(contenido);
    }

    @Override
    public void mostrarError(String mensaje)
        throws Exception
    {
        guardar(LocalDateTime.now()
            + " ERROR: " + mensaje + "\n");
    }

    private void guardar(String contenido)
        throws Exception
    {
        Files.writeString(
            Path.of("resultado.log"),
            contenido,
            StandardOpenOption.CREATE,
            StandardOpenOption.APPEND
        );
    }
}
