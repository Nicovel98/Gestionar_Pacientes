
package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {
    private Connection con;

    public PacienteDAO() throws SQLException {
        this.con = DriverManager.getConnection("jdbc:mysql://localhost:3306/SistemaClinico", "root", "");
    }

    public void insertar(Paciente p) throws SQLException {
        String sql = "INSERT INTO pacientes (id, nombre, edad, clinica) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getId());
            ps.setString(2, p.getNombre());
            ps.setInt(3, p.getEdad());
            ps.setString(4, p.getClinica());
            ps.executeUpdate();
        }
    }

    public List<Paciente> listar() throws SQLException {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT * FROM pacientes";
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Paciente(rs.getInt("id"), rs.getString("nombre"), rs.getInt("edad"),
                        rs.getString("clinica")));
            }
        }
        return lista;
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM pacientes WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
