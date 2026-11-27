package Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionSQLite {
    
    private static final String URL = "jdbc:sqlite:agua.db"; 

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Fuerza la carga del driver en memoria por seguridad
            Class.forName("org.sqlite.JDBC"); 
            
            conn = DriverManager.getConnection(URL);
            
            // Crea la tabla automáticamente si no existe
            crearTabla(conn);
            
        } catch (ClassNotFoundException e) {
            System.err.println(" Error: No se encontró el Driver de SQLite. " + e.getMessage());
        } catch (SQLException e) {
            System.err.println(" Error al conectar: " + e.getMessage());
        }
        return conn;
    }

    private static void crearTabla(Connection conn) {
        // Sintaxis limpia y segura para SQLite
        String sql = "CREATE TABLE IF NOT EXISTS CuerpoDeAgua ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nombre TEXT, "
                + "municipio TEXT, "
                + "tipoCuerpo TEXT, "
                + "tipoAgua TEXT, "
                + "irca REAL, "
                + "activo INTEGER DEFAULT 1, "
                + "fecha_eliminacion "
                + ");";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println(" Error al crear la tabla: " + e.getMessage());
        }
    }
}
