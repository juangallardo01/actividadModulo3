package app;

import servicio.UsuarioService;
import servicio.ReservaService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UsuarioService us = new UsuarioService();
        ReservaService rs = new ReservaService();

        while (true) {
            System.out.println("\n1. Registrar Usuario\n2. Listar Usuarios\n3. Crear Reserva\n4. Listar Reservas\n5. Salir");
            System.out.print("Opción: ");
            int op = Integer.parseInt(sc.nextLine());

            try {
                switch (op) {
                    case 1 -> {
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        us.registrarUsuario(nombre, email);
                        System.out.println("Usuario registrado.");
                    }
                    case 2 -> us.obtenerUsuarios().forEach(u -> System.out.println(u.getId() + ": " + u.getNombre() + " - " + u.getEmail()));
                    case 3 -> {
                        System.out.print("ID Usuario: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Fecha (YYYY-MM-DD): ");
                        String fecha = sc.nextLine();
                        System.out.print("Hora (HH:MM): ");
                        String hora = sc.nextLine();
                        rs.crearReserva(id, fecha, hora);
                        System.out.println("Reserva creada.");
                    }
                    case 4 -> rs.obtenerReservas().forEach(r -> System.out.println("ID: " + r.getId() + " - Usuario: " + r.getIdUsuario() + " - " + r.getFecha() + " " + r.getHora()));
                    case 5 -> System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
