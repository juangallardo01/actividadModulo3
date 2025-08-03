package entidad;

public class Reserva {
    private int id;
    private int idUsuario;
    private String fecha;
    private String hora;

    public Reserva() {}

    public Reserva(int idUsuario, String fecha, String hora) {
        this.idUsuario = idUsuario;
        this.fecha = fecha;
        this.hora = hora;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }
}
