package vic.infraestructura;

import vic.dominio.Pokemon;
import java.util.List;
import java.util.ArrayList;
import java.sql.*;

public class LectorDB implements LectorPokemon {

    // Atributos
    private String DB_Database;
    private String DB_User;
    private String DB_Password;

    private String sqlConsult =
        "select codigo,nombre,tipo,nivel,ataque from pokemon;";

    // Constructor
    public LectorDB(
        String DB_Database,
        String DB_User,
        String DB_Password
    ) {
        this.DB_Database = DB_Database;
        this.DB_User = DB_User;
        this.DB_Password = DB_Password;
    }

    // Metodos
    @Override
    public List<Pokemon> leer(String nombreArchivo) {

        List<Pokemon> lista = new ArrayList<>();

        try (
            Connection conn = DriverManager.getConnection(
                DB_Database, DB_User, DB_Password
            );

            Statement stm = conn.createStatement();

            ResultSet res = stm.executeQuery(this.sqlConsult);
        ) {

            while (res.next()) {

                Pokemon pokemon = new Pokemon(
                    res.getString("codigo"),
                    res.getString("nombre"),
                    res.getString("tipo"),
                    res.getInt("nivel"),
                    res.getInt("ataque")
                );

                lista.add(pokemon);
            }

        } catch (Exception e) {

            String mensaje = "Error al consultar la base de datos";

            throw new RuntimeException(mensaje, e);
        }

        return lista;
    }
}