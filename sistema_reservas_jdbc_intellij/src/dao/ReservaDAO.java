package dao;

import conexion.Conexion;
import entidad.Reserva;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAO {

    public void crear(Reserva reserva) throws SQLException {
        Connection conn = Conexion.obtenerConexion();
        String sql = "INSERT INTO reservas (usuario_id, fecha, hora) VALUES (?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, reserva.getIdUsuario());
        stmt.setString(2, reserva.getFecha());
        stmt.setString(3, reserva.getHora());
        stmt.executeUpdate();
        stmt.close();
        conn.close();
    }

    public List<Reserva> listar() throws SQLException {
        Connection conn = Conexion.obtenerConexion();
        String sql = "SELECT * FROM reservas";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        List<Reserva> reservas = new ArrayList<>();
        while (rs.next()) {
            Reserva r = new Reserva();
            r.setId(rs.getInt("id"));
            r.setIdUsuario(rs.getInt("usuario_id"));
            r.setFecha(rs.getString("fecha"));
            r.setHora(rs.getString("hora"));
            reservas.add(r);
        }

        rs.close();
        stmt.close();
        conn.close();

        return reservas;
    }
}
