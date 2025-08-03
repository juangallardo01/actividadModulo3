package servicio;

import dao.ReservaDAO;
import entidad.Reserva;

import java.sql.SQLException;
import java.util.List;

public class ReservaService {
    private ReservaDAO dao = new ReservaDAO();

    public void crearReserva(int idUsuario, String fecha, String hora) throws SQLException {
        if (fecha == null || hora == null || fecha.isEmpty() || hora.isEmpty())
            throw new IllegalArgumentException("Fecha u hora inválidas");

        Reserva reserva = new Reserva(idUsuario, fecha, hora);
        dao.crear(reserva);
    }

    public List<Reserva> obtenerReservas() throws SQLException {
        return dao.listar();
    }
}
