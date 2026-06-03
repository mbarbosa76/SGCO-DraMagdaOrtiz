package com.sgco;

import com.sgco.dao.PacienteDAO;
import com.sgco.model.Paciente;

import java.sql.Date;

public class TestInsertPaciente {

    public static void main(String[] args) {

        Paciente paciente = new Paciente();

        paciente.setDocumento("9999999999");
        paciente.setNombre("Miguel");
        paciente.setApellido("Barbosa");
        paciente.setCorreo("miguel@test.com");
        paciente.setTelefono("3001234567");

        paciente.setFechaNacimiento(
                Date.valueOf("2000-01-01")
        );

        paciente.setDireccion(
                "Bogotá"
        );

        paciente.setFechaRegistro(
                Date.valueOf("2026-06-03")
        );

        PacienteDAO dao =
                new PacienteDAO();

        dao.insertarPaciente(paciente);
    }
}