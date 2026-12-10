package vic;

import com.google.gson.Gson;
import java.io.FileReader;
import java.io.IOException;

public class App {

    public static void main(String[] args) {

        Gson gson = new Gson();

        try (FileReader lector = new FileReader("pokemon.json")) {

            Pokemon[] pokemones = gson.fromJson(lector, Pokemon[].class);

            for (Pokemon pokemon : pokemones) {
                System.out.println(pokemon);
            }

        } catch (IOException e) {
            System.out.println("Error al leer el JSON");
        }
    }
}