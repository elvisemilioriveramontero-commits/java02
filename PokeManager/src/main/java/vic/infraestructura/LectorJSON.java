package vic.infraestructura;
import vic.dominio.*;
import vic.aplicacion.*;
import vic.presentacion.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;

import com.google.gson.JsonParser;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class LectorJSON implements LectorPokemon
{
    @Override
    public List<Pokemon> leer(String nombreArchivo)
        throws Exception
    {
        List<Pokemon> pokemones = new ArrayList<>();

        String contenido =
            Files.readString(Path.of(nombreArchivo));

        JsonElement raiz =
            JsonParser.parseString(contenido);

        if (!raiz.isJsonArray())
        {
            throw new PokemonException(
                "El archivo debe contener un arreglo JSON");
        }

        JsonArray datos = raiz.getAsJsonArray();

        int numeroRegistro = 0;

        for (JsonElement fila : datos)
        {
            numeroRegistro++;

            try
            {
                if (!fila.isJsonObject())
                {
                    throw new PokemonException(
                        "Se esperaba un objeto JSON");
                }

                JsonObject campos = fila.getAsJsonObject();

                Pokemon pokemon =
                    ValidadorPokemon.validarYCrear(
                        obtenerCampo(campos, "codigo"),
                        obtenerCampo(campos, "nombre"),
                        obtenerCampo(campos, "tipo"),
                        obtenerCampo(campos, "nivel"),
                        obtenerCampo(campos, "ataque")
                    );

                pokemones.add(pokemon);
            }
            catch (PokemonException e)
            {
                throw new PokemonException(
                    "Registro " + numeroRegistro + ": "
                    + e.getMessage());
            }
        }

        return pokemones;
    }

    private String obtenerCampo(
        JsonObject campos, String clave)
        throws PokemonException
    {
        JsonElement valor = campos.get(clave);

        if (valor == null ||
            valor.isJsonNull() ||
            !valor.isJsonPrimitive())
        {
            throw new PokemonException(
                "Campo invalido o inexistente: " + clave);
        }

        if (clave.equals("codigo") ||
            clave.equals("nombre") ||
            clave.equals("tipo"))
        {
            if (!valor.getAsJsonPrimitive().isString())
            {
                throw new PokemonException(
                    "El campo " + clave + " debe ser texto");
            }
        }

        return valor.getAsString();
    }
}
