package vic.infraestructura;

import vic.dominio.Medicina;
import java.util.List;
import java.util.ArrayList;
import java.sql.*;
import java.math.BigDecimal;

public class MedicinaRepositorioDB implements MedicinaRepositorio {

    // Atributos
    private String DB_Database;
    private String DB_User;
    private String DB_Password;

    private String sqlConsulta = "select codigo,nombre,laboratorio,precio,stock,fecha_vencimiento from medicina;";

    private String sqlConsultaPorCodigo = "select 1 from medicina where codigo = ?";

    private String sqlInsertar = "insert into medicina (codigo,nombre,laboratorio,precio,stock,fecha_vencimiento) values (?,?,?,?,?,?)";

    private String sqlDelete = "delete from medicina where codigo = ?";

    private String sqlUpdate = "update medicina set nombre = ?, laboratorio = ?, precio = ?, stock = ?, fecha_vencimiento = ? where codigo = ?";

    // Constructor
    public MedicinaRepositorioDB(String DB_Database, String DB_User, String DB_Password) {
        this.DB_Database = DB_Database;
        this.DB_User = DB_User;
        this.DB_Password = DB_Password;
    }

    // Consultar todas las medicinas
    @Override
    public List<Medicina> getAll() {

        List<Medicina> lista = new ArrayList<>();

        try {
            Connection conn = DriverManager.getConnection(
                DB_Database, DB_User, DB_Password
            );

            Statement stm = conn.createStatement();

            ResultSet res = stm.executeQuery(this.sqlConsulta);

            while (res.next()) {

                Medicina medicina = new Medicina(
                    res.getString("codigo"),
                    res.getString("nombre"),
                    res.getString("laboratorio"),
                    res.getString("precio"),
                    res.getString("stock"),
                    res.getString("fecha_vencimiento")
                );

                lista.add(medicina);
            }

        } catch (Exception e) {
            String mensaje = "Error al consultar la base de datos";
            throw new RuntimeException(mensaje, e);
        }

        return lista;
    }

    // Consultar si existe una medicina en la DB
    public boolean existe(String codigo) {

        try {
            Connection conn = DriverManager.getConnection(
                DB_Database, DB_User, DB_Password
            );

            PreparedStatement stm = conn.prepareStatement(sqlConsultaPorCodigo);

            stm.setString(1, codigo);

            ResultSet res = stm.executeQuery();

            return res.next();

        } catch (Exception e) {
            String mensaje = "Error al verificar si existe una medicina en la DB";
            throw new RuntimeException(mensaje, e);
        }
    }

    // Grabar un medicamento en la base de datos
    public boolean grabar(Medicina medicina) {

        // Validar si el código es repetido
        if (existe(medicina.getCodigo())) {
            throw new RuntimeException(
                "El código de la medicina ya existe en la base de datos"
            );
        }

        // Insertar la nueva medicina
        try {
            Connection conn = DriverManager.getConnection(
                DB_Database, DB_User, DB_Password
            );

            PreparedStatement stm = conn.prepareStatement(sqlInsertar);

            stm.setString(1, medicina.getCodigo());
            stm.setString(2, medicina.getNombre());
            stm.setString(3, medicina.getLaboratorio());
            stm.setBigDecimal(4, new BigDecimal(medicina.getPrecio()));
            stm.setInt(5, Integer.parseInt(medicina.getStock()));
            stm.setDate(6, Date.valueOf(medicina.getFechaVencimiento()));

            return stm.executeUpdate() > 0;

        } catch (Exception e) {
            String mensaje = "Error al grabar una nueva medicina en la DB";
            throw new RuntimeException(mensaje, e);
        }
    }
}