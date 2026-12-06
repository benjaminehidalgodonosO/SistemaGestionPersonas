package cl.duoc.tiendamagica.conexion;

import cl.duoc.tiendamagica.dao.PersistenciaException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    // Ajusta host, puerto, SID o SERVICE_NAME y credenciales según tu Oracle
    private static final String URL = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
    private static final String USUARIO = "SYSTEM";
    private static final String CLAVE = "oracle";

    private ConexionBD() {
        // Evita instanciar esta clase utilitaria
    }

    public static Connection obtenerConexion() throws PersistenciaException {
        try {
            Class.forName("oracle.jdbc.OracleDriver");
            return DriverManager.getConnection(URL, USUARIO, CLAVE);
        } catch (ClassNotFoundException e) {
            throw new PersistenciaException("No se encontró el driver JDBC de Oracle (ojdbc).", e);
        } catch (SQLException e) {
            throw new PersistenciaException("Error al conectar con la base de datos Oracle: " + e.getMessage(), e);
        }
    }
}