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

    private String sqlConsultaPorCodigo =
        "select 1 from pokemon where codigo = ?";

    private String sqlInsertar =
        "insert into pokemon (codigo,nombre,tipo,nivel,ataque) values (?,?,?,?,?)";

    private String sqlDelete =
        "delete from pokemon where codigo = ?";

    private String sqlUpdate =
        "update pokemon set nombre = ?, tipo = ?, nivel = ?, ataque = ? where codigo = ?";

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

    // Consultar todos los Pokemon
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

    // Consultar si existe un Pokemon en la DB
    public boolean existe(String codigo) {

        try (
            Connection conn = DriverManager.getConnection(
                DB_Database, DB_User, DB_Password
            );

            PreparedStatement stm =
                conn.prepareStatement(sqlConsultaPorCodigo);
        ) {

            stm.setString(1, codigo);

            try (ResultSet res = stm.executeQuery()) {
                return res.next();
            }

        } catch (Exception e) {

            String mensaje =
                "Error al verificar si existe un Pokemon en la DB";

            throw new RuntimeException(mensaje, e);
        }
    }

    // Grabar un Pokemon en la base de datos
    @Override
    public boolean grabar(Pokemon pokemon) {

        // Validar si el codigo es repetido
        if (existe(pokemon.getCodigo())) {

            throw new RuntimeException(
                "El codigo del Pokemon ya existe en la base de datos"
            );
        }

        // Insertar el nuevo Pokemon
        try (
            Connection conn = DriverManager.getConnection(
                DB_Database, DB_User, DB_Password
            );

            PreparedStatement stm =
                conn.prepareStatement(sqlInsertar);
        ) {

            // Colocar los datos en el statement
            stm.setString(1, pokemon.getCodigo());
            stm.setString(2, pokemon.getNombre());
            stm.setString(3, pokemon.getTipo());
            stm.setInt(4, pokemon.getNivel());
            stm.setInt(5, pokemon.getAtaque());

            return stm.executeUpdate() > 0;

        } catch (Exception e) {

            String mensaje =
                "Error al grabar un nuevo Pokemon en la DB";

            throw new RuntimeException(mensaje, e);
        }
    }
}