package com.taller.tallermecanico.repository;

import com.taller.tallermecanico.enums.EstadoUso;
import com.taller.tallermecanico.model.HerramientaAsignada;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class HerramientaAsignadaRepository
        implements DAO<HerramientaAsignada> {

    private final JdbcTemplate jdbcTemplate;

    public HerramientaAsignadaRepository(
            JdbcTemplate jdbcTemplate) {

        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<HerramientaAsignada> listar() {

        String sql =
                "SELECT * FROM herramienta_asignada";

        return jdbcTemplate.query(sql,
                new HerramientaAsignadaRowMapper());
    }

    @Override
    public HerramientaAsignada buscarPorId(
            Long id) {

        String sql = """
                SELECT * FROM herramienta_asignada
                WHERE id = ?
                """;

        List<HerramientaAsignada> resultados =

                jdbcTemplate.query(sql,

                        new HerramientaAsignadaRowMapper(),

                        id);

        if (resultados.isEmpty()) {
            return null;
        }

        return resultados.get(0);
    }

    @Override
    public void guardar(
            HerramientaAsignada asignacion) {

        String sql = """
                INSERT INTO herramienta_asignada
                (
                mecanico_id,
                herramienta_id,
                fecha_asignacion,
                estado_uso,
                prioridad_uso
                )
                VALUES (?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(sql,

                asignacion.getMecanicoId(),

                asignacion.getHerramientaId(),

                asignacion.getFechaAsignacion(),

                asignacion.getEstadoUso()
                        .name(),

                asignacion.getPrioridadUso());
    }

    @Override
    public void actualizar(
            HerramientaAsignada asignacion) {

        String sql = """
                UPDATE herramienta_asignada
                SET mecanico_id = ?,
                    herramienta_id = ?,
                    fecha_asignacion = ?,
                    estado_uso = ?,
                    prioridad_uso = ?
                WHERE id = ?
                """;

        jdbcTemplate.update(sql,

                asignacion.getMecanicoId(),

                asignacion.getHerramientaId(),

                asignacion.getFechaAsignacion(),

                asignacion.getEstadoUso()
                        .name(),

                asignacion.getPrioridadUso(),

                asignacion.getId());
    }

    @Override
    public void eliminar(Long id) {

        String sql = """
                DELETE FROM herramienta_asignada
                WHERE id = ?
                """;

        jdbcTemplate.update(sql, id);
    }

    public List<HerramientaAsignada>
    listarPorMecanico(Long mecanicoId) {

        String sql = """
                SELECT * FROM herramienta_asignada
                WHERE mecanico_id = ?
                """;

        return jdbcTemplate.query(sql,

                new HerramientaAsignadaRowMapper(),

                mecanicoId);
    }

    public static class
    HerramientaAsignadaRowMapper

            implements RowMapper<HerramientaAsignada> {

        @Override
        public HerramientaAsignada mapRow(
                ResultSet rs,
                int rowNum)
                throws SQLException {

            HerramientaAsignada asignacion =

                    new HerramientaAsignada();

            asignacion.setId(
                    rs.getLong("id"));

            asignacion.setMecanicoId(
                    rs.getLong("mecanico_id"));

            asignacion.setHerramientaId(
                    rs.getLong("herramienta_id"));

            asignacion.setFechaAsignacion(

                    rs.getDate(
                                    "fecha_asignacion")
                            .toLocalDate());

            asignacion.setEstadoUso(

                    EstadoUso.valueOf(

                            rs.getString(
                                    "estado_uso")
                    )
            );

            asignacion.setPrioridadUso(

                    rs.getString(
                            "prioridad_uso"));

            return asignacion;
        }
    }
}