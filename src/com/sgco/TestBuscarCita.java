package com.sgco;

import com.sgco.dao.CitaDAO;

public class TestBuscarCita {

    public static void main(String[] args) {

        CitaDAO dao =
                new CitaDAO();

        dao.buscarCitaPorId(15);

    }
}