package servicio;

import dao.UsuarioDAO;
import entidad.Usuario;

import java.sql.SQLException;
import java.util.List;

public class UsuarioService {
    private UsuarioDAO dao = new UsuarioDAO();

    public void registrarUsuario(String nombre, String email) throws SQLException {
        if (nombre == null || nombre.isEmpty()) throw new IllegalArgumentException("Nombre vacío");
        if (!email.contains("@")) throw new IllegalArgumentException("Email inválido");

        Usuario usuario = new Usuario(nombre, email);
        dao.crear(usuario);
    }

    public List<Usuario> obtenerUsuarios() throws SQLException {
        return dao.listar();
    }
}
