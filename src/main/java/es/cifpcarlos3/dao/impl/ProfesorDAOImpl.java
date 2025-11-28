package es.cifpcarlos3.dao.impl;

import es.cifpcarlos3.dao.ProfesorDAO;
import es.cifpcarlos3.model.Profesor;
import es.cifpcarlos3.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfesorDAOImpl implements ProfesorDAO {

    @Override
    public Profesor obtenerPorDni(String dni) {
        String sql = "SELECT * FROM T_PROFESOR WHERE dni = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, dni);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Profesor(
                        rs.getString("dni"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("telefono")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void insertar(Profesor p) {
        String sql = "INSERT INTO T_PROFESOR VALUES (?, ?, ?, ?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, p.getDni());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getApellidos());
            ps.setString(4, p.getTelefono());

            ps.executeUpdate();
            System.out.println("Profesor insertado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al insertar (posible DNI duplicado): " + e.getMessage());
        }
    }

    @Override
    public void eliminar(String dni) {
        String sql = "DELETE FROM T_PROFESOR WHERE dni = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, dni);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Profesor eliminado.");
            } else {
                System.out.println("No se encontró ningún profesor con ese DNI.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Profesor> listarTodos() {
        List<Profesor> lista = new ArrayList<>();
        String sql = "SELECT * FROM T_PROFESOR";

        try (Connection c = DatabaseConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Profesor(
                        rs.getString("dni"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("telefono")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
