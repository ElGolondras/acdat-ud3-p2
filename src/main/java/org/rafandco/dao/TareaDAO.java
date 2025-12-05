package org.rafandco.dao;

import org.rafandco.db.SingletonConnection;
import org.rafandco.model.Tarea;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TareaDAO {

    public void insertar(Tarea tarea) {
        // INSERT INTO tareas (...)
        Connection conn = SingletonConnection.getConnection();
        if (conn == null) return;

        String sql = "INSERT INTO tareas (titulo, descripcion, fechaCreacion, completada) VALUES (?, ?, ?, ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, tarea.getTitulo());
            pstmt.setString(2, tarea.getDescripcion());
            pstmt.setDate(3, Date.valueOf(tarea.getFechaCreacion()));
            pstmt.setBoolean(4, tarea.isCompletada());

            int filasAfectadas = pstmt.executeUpdate();
            System.out.println("Producto insertado. Filas afectadas: " + filasAfectadas);
        } catch (SQLException e) {
            System.err.println("Error al insertar datos: " + e.getMessage());
        }
    }

    public void actualizar(Tarea tarea) {
        // UPDATE tareas SET ... WHERE id = ?
        String sql = "UPDATE tareas SET titulo = ?, descripcion = ?, completada = ?, fechaCreacion = ? WHERE id = ?";

        try (Connection conn = SingletonConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, tarea.getTitulo());
            pstmt.setString(2, tarea.getDescripcion());
            pstmt.setBoolean(3, tarea.isCompletada());
            pstmt.setDate(4, Date.valueOf(tarea.getFechaCreacion()));
            pstmt.setInt(5, tarea.getId());


            int filasAfectadas = pstmt.executeUpdate();
            System.out.println("Producto actualizado. Filas afectadas: " + filasAfectadas);
        } catch (SQLException e) {
            System.err.println("Error al actualizar datos: " + e.getMessage());
        }
    }

    public void eliminar(int id) {
        // DELETE FROM tareas WHERE id = ?
        String sql = "DELETE FROM tareas WHERE id = ?";

        try (Connection conn = SingletonConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int filasAfectadas = pstmt.executeUpdate();
            System.out.println("Producto eliminado. Filas afectadas: " + filasAfectadas);
        } catch (SQLException e) {
            System.err.println("Error al eliminar datos: " + e.getMessage());
        }
    }

    public Tarea buscarPorId(int id) {
        // SELECT ... FROM tareas WHERE id = ?
        String sql = "SELECT id, titulo, descripcion, fechaCreacion, completada FROM tareas WHERE id = ?";
        Tarea tarea = null;

        try (Connection conn = SingletonConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            var rs = pstmt.executeQuery();

            if (rs.next()) {
                tarea = new Tarea(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("descripcion"),
                        rs.getDate("fechaCreacion").toLocalDate(),
                        rs.getBoolean("completada")

                );
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar tarea por ID: " + e.getMessage());
        }
        return tarea;
    }

    public List<Tarea> listarTodas() {
        // SELECT ... FROM tareas
        String sql = "SELECT id, titulo, descripcion, fechaCreacion, completada FROM tareas";
        List<Tarea> tareas = new ArrayList<>();

        try (Connection conn = SingletonConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             var rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Tarea tarea = new Tarea(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("descripcion"),
                        rs.getDate("fechaCreacion").toLocalDate(),
                        rs.getBoolean("completada")

                );
                tareas.add(tarea);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar todas las tareas: " + e.getMessage());
        }
        return tareas;
    }
}
