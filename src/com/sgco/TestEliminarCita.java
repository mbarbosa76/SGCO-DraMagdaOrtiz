package com.sgco;

import com.sgco.dao.CitaDAO;

public class TestEliminarCita {

    public static void main(String[] args) {

        CitaDAO dao =
                new CitaDAO();

        dao.eliminarCita(39);

    }
}