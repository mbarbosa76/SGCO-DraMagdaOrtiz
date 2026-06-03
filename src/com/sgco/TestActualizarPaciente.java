package com.sgco;

import com.sgco.dao.PacienteDAO;
import com.sgco.model.Paciente;

import java.sql.Date;

public class TestActualizarPaciente {

    public static void main(String[] args) {

        Paciente paciente = new Paciente();

        paciente.setIdPaciente(31);

        paciente.setDocumento("9999999999");
        paciente.setNombre("Miguel Angel");
        paciente.setApellido("Barbosa");
        paciente.setCorreo("miguel.actualizado@test.com");
        paciente.setTelefono("3119998888");

        paciente.setFechaNacimiento(
                Date.valueOf("2000-01-01")
        );

        paciente.setDireccion(
                "Bogotá D.C."
        );

        paciente.setFechaRegistro(
                Date.valueOf("2026-06-03")
        );

        PacienteDAO dao =
                new PacienteDAO();

        dao.actualizarPaciente(paciente);
    }
}