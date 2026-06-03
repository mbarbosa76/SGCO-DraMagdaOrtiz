package com.sgco;

import com.sgco.dao.PacienteDAO;

public class TestPaciente {

    public static void main(String[] args) {

        PacienteDAO dao =
                new PacienteDAO();

        dao.buscarPacientePorId(5);

    }
}