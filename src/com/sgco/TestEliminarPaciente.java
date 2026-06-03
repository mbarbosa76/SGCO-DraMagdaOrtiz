package com.sgco;

import com.sgco.dao.PacienteDAO;

public class TestEliminarPaciente {

    public static void main(String[] args) {

        PacienteDAO dao =
                new PacienteDAO();

        dao.eliminarPaciente(31);

    }
}