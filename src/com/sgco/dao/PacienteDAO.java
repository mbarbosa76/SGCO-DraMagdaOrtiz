package com.sgco.dao;

import com.sgco.config.ConexionBD;
import com.sgco.model.Paciente;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;

public class PacienteDAO {

    // LISTAR PACIENTES
    public void listarPacientes() {

        String sql = "SELECT * FROM paciente";

        try {

            Connection con =
                    ConexionBD.obtenerConexion();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id_paciente")
                        + " - "
                        + rs.getString("nombre")
                        + " "
                        + rs.getString("apellido")
                );
            }

            con.close();

        } catch (Exception e) {

            System.out.println(
                    "Error: "
                    + e.getMessage()
            );
        }
    }

    public void actualizarPaciente(Paciente paciente) {

    String sql =
            "UPDATE paciente SET "
            + "documento=?, "
            + "nombre=?, "
            + "apellido=?, "
            + "correo=?, "
            + "telefono=?, "
            + "fecha_nacimiento=?, "
            + "direccion=?, "
            + "fecha_registro=? "
            + "WHERE id_paciente=?";

    try {

        Connection con =
                ConexionBD.obtenerConexion();

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setString(1,
                paciente.getDocumento());

        ps.setString(2,
                paciente.getNombre());

        ps.setString(3,
                paciente.getApellido());

        ps.setString(4,
                paciente.getCorreo());

        ps.setString(5,
                paciente.getTelefono());

        ps.setDate(6,
                paciente.getFechaNacimiento());

        ps.setString(7,
                paciente.getDireccion());

        ps.setDate(8,
                paciente.getFechaRegistro());

        ps.setInt(9,
                paciente.getIdPaciente());

        int filas =
                ps.executeUpdate();

        if (filas > 0) {

            System.out.println(
                    "Paciente actualizado correctamente"
            );

        } else {

            System.out.println(
                    "Paciente no encontrado"
            );
        }

        con.close();

    } catch (Exception e) {

        System.out.println(
                "Error: "
                + e.getMessage()
        );
    }
}
    // BUSCAR PACIENTE POR ID
    public void buscarPacientePorId(int id) {

        String sql =
                "SELECT * FROM paciente "
                + "WHERE id_paciente = " + id;

        try {

            Connection con =
                    ConexionBD.obtenerConexion();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            if (rs.next()) {

                System.out.println(
                        rs.getInt("id_paciente")
                        + " - "
                        + rs.getString("nombre")
                        + " "
                        + rs.getString("apellido")
                );

            } else {

                System.out.println(
                        "Paciente no encontrado"
                );
            }

            con.close();

        } catch (Exception e) {

            System.out.println(
                    "Error: "
                    + e.getMessage()
            );
        }
    }

    // INSERTAR PACIENTE
    public void insertarPaciente(Paciente paciente) {

        String sql =
                "INSERT INTO paciente "
                + "(documento, nombre, apellido, correo, telefono, "
                + "fecha_nacimiento, direccion, fecha_registro) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {

            Connection con =
                    ConexionBD.obtenerConexion();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
                    1,
                    paciente.getDocumento());

            ps.setString(
                    2,
                    paciente.getNombre());

            ps.setString(
                    3,
                    paciente.getApellido());

            ps.setString(
                    4,
                    paciente.getCorreo());

            ps.setString(
                    5,
                    paciente.getTelefono());

            ps.setDate(
                    6,
                    paciente.getFechaNacimiento());

            ps.setString(
                    7,
                    paciente.getDireccion());

            ps.setDate(
                    8,
                    paciente.getFechaRegistro());

            ps.executeUpdate();

            System.out.println(
                    "Paciente guardado correctamente"
            );

            con.close();

        } catch (Exception e) {

            System.out.println(
                    "Error: "
                    + e.getMessage()
            );
        }
    }
    // ELIMINAR PACIENTE
public void eliminarPaciente(int id) {

    String sql =
            "DELETE FROM paciente "
            + "WHERE id_paciente = ?";

    try {

        Connection con =
                ConexionBD.obtenerConexion();

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setInt(1, id);

        int filas =
                ps.executeUpdate();

        if (filas > 0) {

            System.out.println(
                    "Paciente eliminado correctamente"
            );

        } else {

            System.out.println(
                    "Paciente no encontrado"
            );
        }

        con.close();

    } catch (Exception e) {

        System.out.println(
                "Error: "
                + e.getMessage()
        );
    }
}
}