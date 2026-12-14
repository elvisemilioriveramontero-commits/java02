package vic;

import java.util.Scanner;

public class SelectorSalida
{
    public static SalidaPokemon seleccionar()
    {
        Scanner scanner = new Scanner(System.in);

        while (true)
        {
            System.out.println("POKEMANAGER");
            System.out.println("Seleccione el medio de salida");
            System.out.println("1. Consola");
            System.out.println("2. Archivo LOG");
            System.out.println("3. Archivo HTML");
            System.out.print("Opcion: ");

            if (!scanner.hasNextLine())
            {
                return new SalidaConsola();
            }

            String opcion = scanner.nextLine().trim();

            switch (opcion)
            {
                case "1":
                    return new SalidaConsola();

                case "2":
                    return new SalidaLog();

                case "3":
                    return new SalidaHTML();

                default:
                    System.out.println("Opcion incorrecta");
            }
        }
    }
}