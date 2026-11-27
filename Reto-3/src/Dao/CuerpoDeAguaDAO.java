package Dao;

import Modelo.CuerpoDeAgua;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CuerpoDeAguaDAO {

    /* 
        1. CREAR (INSERT)
    */ 
    public void insertar(CuerpoDeAgua c) {
        String sql = "INSERT INTO CuerpoDeAgua (nombre, municipio, tipoCuerpo, tipoAgua, irca) "
                   + "VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexionSQLite.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            // Nota: Como id, nombre y municipio se heredan de ObjetoGeografico, 
            // asegúrate de tener sus respectivos métodos GET públicos en la clase padre.
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getMunicipio());
            ps.setString(3, c.getTipoCuerpo());
            ps.setString(4, c.getTipoAgua());
            ps.setDouble(5, c.getIrca());
            
            ps.executeUpdate();
            System.out.println(" Registro insertado correctamente.");
            
        } catch (SQLException e) {
            System.err.println(" Error al insertar: " + e.getMessage());
        }
    }

    /*
        2. LEER TODOS (SELECT ALL)
    */ 
    public ArrayList<CuerpoDeAgua> listarTodos() {
        ArrayList<CuerpoDeAgua> lista = new ArrayList<>();
        String sql = "SELECT * FROM CuerpoDeAgua WHERE activo= 1";
        
        try (Connection conn = ConexionSQLite.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                // Se construye el objeto usando directamente tu constructor con parámetros
                CuerpoDeAgua c = new CuerpoDeAgua(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("municipio"),
                    rs.getString("tipoCuerpo"),
                    rs.getString("tipoAgua"),
                    rs.getDouble("irca")
                );
                lista.add(c);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Error al listar: " + e.getMessage());
        }
        return lista;
    }
    
    /*
        2.1 LEER TODOS INCLUYENDO LOS ELIMINADOS 
    */
    public ArrayList<CuerpoDeAgua> listarIncluyendoElminados() {
        ArrayList<CuerpoDeAgua> lista = new ArrayList<>();
        String sql = "SELECT * FROM CuerpoDeAgua";
        
        try (Connection conn = ConexionSQLite.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){
            
            while(rs.next()) {
                 CuerpoDeAgua c = new CuerpoDeAgua(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("municipio"),
                    rs.getString("tipoCuerpo"),
                    rs.getString("tipoAgua"),
                    rs.getDouble("irca")
                );
                lista.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar:" + e.getMessage());
        }
        return lista;
    }

    /*
        3. ACTUALIZAR (UPDATE)
    */ 
    public void actualizar(CuerpoDeAgua c) {
        String sql = "UPDATE CuerpoDeAgua SET nombre=?, municipio=?, tipoCuerpo=?, "
                   + "tipoAgua=?, irca=? WHERE id=?";
        
        try (Connection conn = ConexionSQLite.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getMunicipio());
            ps.setString(3, c.getTipoCuerpo());
            ps.setString(4, c.getTipoAgua());
            ps.setDouble(5, c.getIrca());
            ps.setInt(6, c.getId());
            
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println(" Registro actualizado correctamente.");
            } else {
                System.out.println("️ No se encontró el registro con ID: " + c.getId());
            }
            
        } catch (SQLException e) {
            System.err.println(" Error al actualizar: " + e.getMessage());
        }
    }

    /* 
        4. ELIMINAR (SOFT DELETE)
    */ 
    public void eliminar(int id) {
        String sql = "UPDATE CuerpoDeAgua SET activo = 0, fecha_eliminacion = datetime('now') WHERE id = ?";
        
        try (Connection conn = ConexionSQLite.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            
            if (filas > 0) {
                System.out.println("Registro marcado como eliminado.");
            } else {
                System.out.println("️ No se encontró el registro con ID: " + id);
            }
            
        } catch (SQLException e) {
            System.err.println(" Error al eliminar: " + e.getMessage());
        }
    }
    
    /*
        5. RESTAURAR LOS MARCADOS COMO ELIMINADOS
    */
    public boolean restaurar(int id) {
        String sql = "UPDATE CuerpoDeAgua SET activo = 1, fecha_eliminacion = NULL WHERE id = ?";
        
        try (Connection conn = ConexionSQLite.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            
            return filas > 0;
        
        } catch (SQLException e) {
            System.err.println("Error al restaurar el registro: " + e.getMessage());
            return false;
        }            
    }
}
