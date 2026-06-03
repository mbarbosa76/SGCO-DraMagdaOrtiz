package com.sgco;

import com.sgco.dao.CitaDAO;

public class TestListarCitas {

    public static void main(String[] args) {

        CitaDAO dao =
                new CitaDAO();

        dao.listarCitas();
    }
}