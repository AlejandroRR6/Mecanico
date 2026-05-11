package com.taller.tallermecanico.repository;

import com.taller.tallermecanico.enums.EstadoOrden;
import com.taller.tallermecanico.model.OrdenReparacion;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class OrdenReparacionRepository
        implements DAO<OrdenReparacion> {

    private final JdbcTemplate jdbcTemplate;

    public OrdenReparacionRepository(
            JdbcTemplate jdbcTemplate) {

        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<OrdenReparacion> listar() {

        String sql =
                "SELECT * FROM orden_reparacion";

        return jdbcTemplate.query(sql,
                new OrdenRowMapper());
    }

    @Override
    public OrdenReparacion buscarPorId(
            Long id) {

        String sql = """
                SELECT * FROM orden_reparacion
                WHERE id = ?
                """;

        List<OrdenReparacion> resultados =
                jdbcTemplate.query(sql,
                        new OrdenRowMapper(),
                        id);

        if (resultados.isEmpty()) {
            return null;
        }

        return resultados.get(0);
    }

    @Override
    public void guardar(
            OrdenReparacion orden) {

        String sql = """
                INSERT INTO orden_reparacion
                (
                mecanico_id,
                numero_orden,
                descripcion,
                estado_orden,
                fecha_asignacion
                )
                VALUES (?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(sql,

                orden.getMecanicoId(),

                orden.getNumeroOrden(),

                orden.getDescripcion(),

                orden.getEstadoOrden()
                        .name(),

                orden.getFechaAsignacion());
    }

    @Override
    public void actualizar(
            OrdenReparacion orden) {

        String sql = """
                UPDATE orden_reparacion
                SET mecanico_id = ?,
                    numero_orden = ?,
                    descripcion = ?,
                    estado_orden = ?,
                    fecha_asignacion = ?
                WHERE id = ?
                """;

        jdbcTemplate.update(sql,

                orden.getMecanicoId(),

                orden.getNumeroOrden(),

                orden.getDescripcion(),

                orden.getEstadoOrden()
                        .name(),

                orden.getFechaAsignacion(),

                orden.getId());
    }

    @Override
    public void eliminar(Long id) {

        String sql = """
                DELETE FROM orden_reparacion
                WHERE id = ?
                """;

        jdbcTemplate.update(sql, id);
    }

    public List<OrdenReparacion>
    listarPorMecanico(Long mecanicoId) {

        String sql = """
                SELECT * FROM orden_reparacion
                WHERE mecanico_id = ?
                """;

        return jdbcTemplate.query(sql,

                new OrdenRowMapper(),

                mecanicoId);
    }

    public static class OrdenRowMapper
            implements RowMapper<OrdenReparacion> {

        @Override
        public OrdenReparacion mapRow(
                ResultSet rs,
                int rowNum)
                throws SQLException {

            OrdenReparacion orden =
                    new OrdenReparacion();

            orden.setId(
                    rs.getLong("id"));

            orden.setMecanicoId(
                    rs.getLong("mecanico_id"));

            orden.setNumeroOrden(
                    rs.getString(
                            "numero_orden"));

            orden.setDescripcion(
                    rs.getString(
                            "descripcion"));

            orden.setEstadoOrden(

                    EstadoOrden.valueOf(

                            rs.getString(
                                    "estado_orden")
                    )
            );

            orden.setFechaAsignacion(

                    rs.getDate(
                                    "fecha_asignacion")
                            .toLocalDate());

            return orden;
        }
    }
}