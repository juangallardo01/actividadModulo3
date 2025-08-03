package dao;

import conexion.Conexion;
import entidad.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public void crear(Usuario usuario) throws SQLException {
        Connection conn = Conexion.obtenerConexion();
        String sql = "INSERT INTO usuarios (nombre, email) VALUES (?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, usuario.getNombre());
        stmt.setString(2, usuario.getEmail());
        stmt.executeUpdate();
        stmt.close();
        conn.close();
    }

    public List<Usuario> listar() throws SQLException {
        Connection conn = Conexion.obtenerConexion();
        String sql = "SELECT * FROM usuarios";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        List<Usuario> usuarios = new ArrayList<>();
        while (rs.next()) {
            Usuario u = new Usuario(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("email")
            );
            usuarios.add(u);
        }

        rs.close();
        stmt.close();
        conn.close();

        return usuarios;
    }
}
