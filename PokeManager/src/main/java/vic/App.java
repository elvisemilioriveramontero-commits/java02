package vic;

import java.util.List;

public class App
{
    public static void main(String[] args)
    {
        SalidaPokemon salida = new SalidaConsola();

        try
        {
            if (args.length != 2)
            {
                throw new PokemonException(
                    "Se requiere el nombre del archivo "
                    + "y su tipo (TXT o JSON)");
            }

            String nombreArchivo = args[0];
            String tipoArchivo = args[1];

            salida = SelectorSalida.seleccionar();

            LectorPokemon lector;

            if (tipoArchivo.equalsIgnoreCase("TXT"))
            {
                lector = new LectorTXT();
            }
            else if (tipoArchivo.equalsIgnoreCase("JSON"))
            {
                lector = new LectorJSON();
            }
            else
            {
                throw new PokemonException(
                    "Tipo de archivo no soportado");
            }

            List<Pokemon> pokemones =
                lector.leer(nombreArchivo);

            salida.mostrar(pokemones);
        }
        catch (Exception e)
        {
            try
            {
                salida.mostrarError(e.getMessage());
            }
            catch (Exception errorSalida)
            {
                new SalidaConsola().mostrarError(
                    "No se pudo utilizar el medio de salida: "
                    + errorSalida.getMessage()
                    + ". Error original: "
                    + e.getMessage());
            }
        }
    }
}