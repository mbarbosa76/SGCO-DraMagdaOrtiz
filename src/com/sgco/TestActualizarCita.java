package com.sgco;

import com.sgco.dao.CitaDAO;
import com.sgco.model.Cita;

import java.sql.Date;
import java.sql.Time;

public class TestActualizarCita {

    public static void main(String[] args) {

        Cita cita = new Cita();

        cita.setIdCita(15);

        cita.setIdPaciente(15);
        cita.setIdProfesional(3);
        cita.setIdServicio(11);

        cita.setFecha(
                Date.valueOf("2025-06-03"));

        cita.setHoraInicio(
                Time.valueOf("09:30:00"));

        cita.setDuracionMin(90);

        cita.setSala("Consultorio 1");

        cita.setEstado("Cancelada");

        cita.setObservacion(
                "Cita actualizada desde Java");

        cita.setUsuarioCrea(2);

        cita.setFechaCreacion(
                Date.valueOf("2025-05-10"));

        cita.setFechaModificacion(
                new Date(
                        System.currentTimeMillis()));

        CitaDAO dao =
                new CitaDAO();

        dao.actualizarCita(cita);
    }
}