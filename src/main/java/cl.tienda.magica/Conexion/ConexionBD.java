package cl.tienda.magica.Conexion;

import cl.tienda.magica.DAO.PersistenciaExeption;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    // Ajusta host, puerto, SID o SERVICE_NAME y credenciales según tu Oracle local
    private static final String URL = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
    private static final String USUARIO = "SYSTEM";
    private static final String CLAVE = "1212";

    private ConexionBD() {
        // Evita instanciar esta clase utilitaria
    }

    public static Connection obtenerConexion() throws PersistenciaExeption {
        try {
            Class.forName("oracle.jdbc.OracleDriver");
            return DriverManager.getConnection(URL, USUARIO, CLAVE);
        } catch (ClassNotFoundException e) {
            throw new PersistenciaExeption("No se encontró el driver JDBC de Oracle (ojdbc).", e);
        } catch (SQLException e) {
            throw new PersistenciaExeption("Error al conectar con la base de datos Oracle: " + e.getMessage(), e);
        }
    }
}