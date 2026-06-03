package com.sgco.dao;

import com.sgco.config.ConexionBD;
import com.sgco.model.Cita;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class CitaDAO {

    // LISTAR CITAS
    public void listarCitas() {

        String sql = "SELECT * FROM cita";

        try {

            Connection con =
                    ConexionBD.obtenerConexion();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id_cita")
                        + " - Paciente: "
                        + rs.getInt("id_paciente")
                        + " - Fecha: "
                        + rs.getDate("fecha")
                        + " - Estado: "
                        + rs.getString("estado")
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

    // BUSCAR CITA POR ID
    public void buscarCitaPorId(int id) {

        String sql =
                "SELECT * FROM cita WHERE id_cita = ?";

        try {

            Connection con =
                    ConexionBD.obtenerConexion();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        rs.getInt("id_cita")
                        + " - Paciente: "
                        + rs.getInt("id_paciente")
                        + " - Fecha: "
                        + rs.getDate("fecha")
                );

            } else {

                System.out.println(
                        "Cita no encontrada"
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

    // INSERTAR CITA
    public void insertarCita(Cita cita) {

        String sql =
                "INSERT INTO cita "
                + "(id_paciente, id_profesional, id_servicio, "
                + "fecha, hora_inicio, duracion_min, sala, "
                + "estado, observacion, usuario_crea, "
                + "fecha_creacion, fecha_modificacion) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {

            Connection con =
                    ConexionBD.obtenerConexion();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, cita.getIdPaciente());
            ps.setInt(2, cita.getIdProfesional());
            ps.setInt(3, cita.getIdServicio());

            ps.setDate(4, cita.getFecha());
            ps.setTime(5, cita.getHoraInicio());

            ps.setInt(6, cita.getDuracionMin());

            ps.setString(7, cita.getSala());
            ps.setString(8, cita.getEstado());
            ps.setString(9, cita.getObservacion());

            ps.setInt(10, cita.getUsuarioCrea());

            ps.setDate(11, cita.getFechaCreacion());
            ps.setDate(12, cita.getFechaModificacion());

            ps.executeUpdate();

            System.out.println(
                    "Cita guardada correctamente"
            );

            con.close();

        } catch (Exception e) {

            System.out.println(
                    "Error: "
                            + e.getMessage()
            );
        }
    }

    // ELIMINAR CITA
public void eliminarCita(int id) {

    String sql =
            "DELETE FROM cita "
            + "WHERE id_cita = ?";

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
                    "Cita eliminada correctamente"
            );

        } else {

            System.out.println(
                    "Cita no encontrada"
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

    // ACTUALIZAR CITA
public void actualizarCita(Cita cita) {

    String sql =
            "UPDATE cita SET "
            + "id_paciente=?, "
            + "id_profesional=?, "
            + "id_servicio=?, "
            + "fecha=?, "
            + "hora_inicio=?, "
            + "duracion_min=?, "
            + "sala=?, "
            + "estado=?, "
            + "observacion=?, "
            + "usuario_crea=?, "
            + "fecha_creacion=?, "
            + "fecha_modificacion=? "
            + "WHERE id_cita=?";

    try {

        Connection con =
                ConexionBD.obtenerConexion();

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setInt(1, cita.getIdPaciente());
        ps.setInt(2, cita.getIdProfesional());
        ps.setInt(3, cita.getIdServicio());

        ps.setDate(4, cita.getFecha());
        ps.setTime(5, cita.getHoraInicio());

        ps.setInt(6, cita.getDuracionMin());

        ps.setString(7, cita.getSala());
        ps.setString(8, cita.getEstado());
        ps.setString(9, cita.getObservacion());

        ps.setInt(10, cita.getUsuarioCrea());

        ps.setDate(11, cita.getFechaCreacion());
        ps.setDate(12, cita.getFechaModificacion());

        ps.setInt(13, cita.getIdCita());

        int filas =
                ps.executeUpdate();

        if (filas > 0) {

            System.out.println(
                    "Cita actualizada correctamente"
            );

        } else {

            System.out.println(
                    "Cita no encontrada"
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