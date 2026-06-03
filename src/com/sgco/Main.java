package com.sgco;

import com.sgco.dao.PacienteDAO;
import com.sgco.model.Paciente;
import com.sgco.dao.CitaDAO;
import com.sgco.model.Cita;
import java.sql.Date;
import java.sql.Time;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        PacienteDAO pacienteDAO =
                new PacienteDAO();

        CitaDAO citaDAO =
                new CitaDAO();

        int opcion;

        do {

            System.out.println("\n==============================");
            System.out.println(" SGCO - DRA. MAGDA ORTIZ ");
            System.out.println("==============================");
            System.out.println("1. Listar pacientes");
            System.out.println("2. Buscar paciente");
            System.out.println("3. Registrar paciente");
            System.out.println("4. Actualizar paciente");
            System.out.println("5. Eliminar paciente");
            System.out.println("6. Listar citas");
            System.out.println("7. Buscar cita");
            System.out.println("8. Registrar cita");
            System.out.println("9. Actualizar cita");
            System.out.println("10. Eliminar cita");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {

                case 1:

                    pacienteDAO.listarPacientes();

                    break;

                case 2:

                    System.out.print(
                            "Ingrese ID del paciente: ");

                    int idPaciente =
                            scanner.nextInt();

                    pacienteDAO.buscarPacientePorId(
                            idPaciente);

                    break;
                case 3:

    scanner.nextLine();

    Paciente nuevoPaciente =
            new Paciente();

    System.out.print(
            "Documento: ");
    nuevoPaciente.setDocumento(
            scanner.nextLine());

    System.out.print(
            "Nombre: ");
    nuevoPaciente.setNombre(
            scanner.nextLine());

    System.out.print(
            "Apellido: ");
    nuevoPaciente.setApellido(
            scanner.nextLine());

    System.out.print(
            "Correo: ");
    nuevoPaciente.setCorreo(
            scanner.nextLine());

    System.out.print(
            "Telefono: ");
    nuevoPaciente.setTelefono(
            scanner.nextLine());

    nuevoPaciente.setFechaNacimiento(
            java.sql.Date.valueOf(
                    "2000-01-01"));

    System.out.print(
            "Direccion: ");
    nuevoPaciente.setDireccion(
            scanner.nextLine());

    nuevoPaciente.setFechaRegistro(
            new java.sql.Date(
                    System.currentTimeMillis()));

    pacienteDAO.insertarPaciente(
            nuevoPaciente);

    break;

                case 4:

    scanner.nextLine();

    Paciente pacienteActualizar =
            new Paciente();

    System.out.print(
            "ID Paciente: ");

    pacienteActualizar.setIdPaciente(
            scanner.nextInt());

    scanner.nextLine();

    System.out.print(
            "Documento: ");

    pacienteActualizar.setDocumento(
            scanner.nextLine());

    System.out.print(
            "Nombre: ");

    pacienteActualizar.setNombre(
            scanner.nextLine());

    System.out.print(
            "Apellido: ");

    pacienteActualizar.setApellido(
            scanner.nextLine());

    System.out.print(
            "Correo: ");

    pacienteActualizar.setCorreo(
            scanner.nextLine());

    System.out.print(
            "Telefono: ");

    pacienteActualizar.setTelefono(
            scanner.nextLine());

    pacienteActualizar.setFechaNacimiento(
            java.sql.Date.valueOf(
                    "2000-01-01"));

    System.out.print(
            "Direccion: ");

    pacienteActualizar.setDireccion(
            scanner.nextLine());

    pacienteActualizar.setFechaRegistro(
            new java.sql.Date(
                    System.currentTimeMillis()));

    pacienteDAO.actualizarPaciente(
            pacienteActualizar);

    break;

                case 5:

    System.out.print(
            "ID Paciente a eliminar: ");

    int idEliminarPaciente =
            scanner.nextInt();

    pacienteDAO.eliminarPaciente(
            idEliminarPaciente);

    break;

                case 6:

                    citaDAO.listarCitas();

                    break;

                case 7:

                    System.out.print(
                            "Ingrese ID de la cita: ");

                    int idCita =
                            scanner.nextInt();

                    citaDAO.buscarCitaPorId(
                            idCita);

                    break;

                    case 8:

    Cita nuevaCita = new Cita();

    System.out.print("ID Paciente: ");
    nuevaCita.setIdPaciente(
            scanner.nextInt());

    System.out.print("ID Profesional: ");
    nuevaCita.setIdProfesional(
            scanner.nextInt());

    System.out.print("ID Servicio: ");
    nuevaCita.setIdServicio(
            scanner.nextInt());

    scanner.nextLine();

    System.out.print("Fecha (AAAA-MM-DD): ");
    nuevaCita.setFecha(
            Date.valueOf(
                    scanner.nextLine()));

    System.out.print("Hora (HH:MM:SS): ");
    nuevaCita.setHoraInicio(
            Time.valueOf(
                    scanner.nextLine()));

    System.out.print("Duración en minutos: ");
    nuevaCita.setDuracionMin(
            scanner.nextInt());

    scanner.nextLine();

    System.out.print("Sala: ");
    nuevaCita.setSala(
            scanner.nextLine());

    System.out.print("Estado: ");
    nuevaCita.setEstado(
            scanner.nextLine());

    System.out.print("Observación: ");
    nuevaCita.setObservacion(
            scanner.nextLine());

    System.out.print("Usuario crea: ");
    nuevaCita.setUsuarioCrea(
            scanner.nextInt());

    scanner.nextLine();

    System.out.print("Fecha creación (AAAA-MM-DD): ");
    nuevaCita.setFechaCreacion(
            Date.valueOf(
                    scanner.nextLine()));

    System.out.print("Fecha modificación (AAAA-MM-DD): ");
    nuevaCita.setFechaModificacion(
            Date.valueOf(
                    scanner.nextLine()));

    citaDAO.insertarCita(
            nuevaCita);

    break;

                case 9:

    Cita citaActualizar = new Cita();

    System.out.print("ID de la cita a actualizar: ");
    citaActualizar.setIdCita(
            scanner.nextInt());

    System.out.print("ID Paciente: ");
    citaActualizar.setIdPaciente(
            scanner.nextInt());

    System.out.print("ID Profesional: ");
    citaActualizar.setIdProfesional(
            scanner.nextInt());

    System.out.print("ID Servicio: ");
    citaActualizar.setIdServicio(
            scanner.nextInt());

    scanner.nextLine();

    System.out.print("Fecha (AAAA-MM-DD): ");
    citaActualizar.setFecha(
            Date.valueOf(
                    scanner.nextLine()));

    System.out.print("Hora (HH:MM:SS): ");
    citaActualizar.setHoraInicio(
            Time.valueOf(
                    scanner.nextLine()));

    System.out.print("Duración en minutos: ");
    citaActualizar.setDuracionMin(
            scanner.nextInt());

    scanner.nextLine();

    System.out.print("Sala: ");
    citaActualizar.setSala(
            scanner.nextLine());

    System.out.print("Estado: ");
    citaActualizar.setEstado(
            scanner.nextLine());

    System.out.print("Observación: ");
    citaActualizar.setObservacion(
            scanner.nextLine());

    System.out.print("Usuario crea: ");
    citaActualizar.setUsuarioCrea(
            scanner.nextInt());

    scanner.nextLine();

    System.out.print("Fecha creación (AAAA-MM-DD): ");
    citaActualizar.setFechaCreacion(
            Date.valueOf(
                    scanner.nextLine()));

    System.out.print("Fecha modificación (AAAA-MM-DD): ");
    citaActualizar.setFechaModificacion(
            Date.valueOf(
                    scanner.nextLine()));

    citaDAO.actualizarCita(
            citaActualizar);

    break;

                case 10:

    System.out.print(
            "Ingrese ID de la cita a eliminar: "
    );

    int idCitaEliminar =
            scanner.nextInt();

    scanner.nextLine();

    citaDAO.eliminarCita(
            idCitaEliminar
    );

    break;

                case 0:

                    System.out.println(
                            "Saliendo del sistema...");

                    break;

                default:

                    System.out.println(
                            "Opción no válida");
            }

        } while (opcion != 0);

        scanner.close();
    }
}