package com.taller.tallermecanico.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.taller.tallermecanico.enums.TipoEspecialidad;
import com.taller.tallermecanico.model.Mecanico;

@Repository
public class MecanicoRepository implements DAO<Mecanico> {

    private final JdbcTemplate jdbcTemplate;

    public MecanicoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Mecanico> listar() {

        String sql = "SELECT * FROM mecanico";

        return jdbcTemplate.query(sql, new MecanicoRowMapper());

    }

    public List<Mecanico> listarPaginados(
            int pagina,
            int tamaño) {

        int inicio = pagina * tamaño;

        String sql = """
            SELECT *
            FROM mecanico
            LIMIT ?, ?
            """;

        return jdbcTemplate.query(
                sql,
                new MecanicoRowMapper(),
                inicio,
                tamaño);
    }

    @Override
    public Mecanico buscarPorId(Long id) {

        String sql = "SELECT * FROM mecanico WHERE id = ?";

        List<Mecanico> resultados =
                jdbcTemplate.query(sql,
                        new MecanicoRowMapper(),
                        id);

        if (resultados.isEmpty()) {
            return null;
        }

        return resultados.get(0);

    }

    @Override
    public void guardar(Mecanico mecanico) {

        String sql = """
                INSERT INTO mecanico
                (nombre_completo, fecha_contratacion,
                tipo_especialidad, activo)
                VALUES (?, ?, ?, ?)
                """;

        jdbcTemplate.update(sql,
                mecanico.getNombreCompleto(),
                mecanico.getFechaContratacion(),
                mecanico.getTipoEspecialidad().name(),
                mecanico.getActivo());

    }

    @Override
    public void actualizar(Mecanico mecanico) {

        String sql = """
                UPDATE mecanico
                SET nombre_completo = ?,
                    fecha_contratacion = ?,
                    tipo_especialidad = ?,
                    activo = ?
                WHERE id = ?
                """;

        jdbcTemplate.update(sql,
                mecanico.getNombreCompleto(),
                mecanico.getFechaContratacion(),
                mecanico.getTipoEspecialidad().name(),
                mecanico.getActivo(),
                mecanico.getId());

    }

    @Override
    public void eliminar(Long id) {

        // eliminar certificados relacionados

        String sqlCertificados = """
            DELETE FROM certificado_mecanico
            WHERE mecanico_id = ?
            """;

        jdbcTemplate.update(sqlCertificados, id);

        // eliminar órdenes relacionadas

        String sqlOrdenes = """
            DELETE FROM orden_reparacion
            WHERE mecanico_id = ?
            """;

        jdbcTemplate.update(sqlOrdenes, id);

        // eliminar asignaciones relacionadas

        String sqlAsignaciones = """
            DELETE FROM herramienta_asignada
            WHERE mecanico_id = ?
            """;

        jdbcTemplate.update(sqlAsignaciones, id);

        // ahora sí eliminar mecánico

        String sqlMecanico = """
            DELETE FROM mecanico
            WHERE id = ?
            """;

        jdbcTemplate.update(sqlMecanico, id);
    }

    public static class MecanicoRowMapper implements RowMapper<Mecanico> {

        @Override
        public Mecanico mapRow(ResultSet rs, int rowNum) throws SQLException {

            Mecanico mecanico = new Mecanico();

            mecanico.setId(rs.getLong("id"));

            mecanico.setNombreCompleto(
                    rs.getString("nombre_completo"));

            mecanico.setFechaContratacion(
                    rs.getDate("fecha_contratacion").toLocalDate());

            mecanico.setTipoEspecialidad(
                    TipoEspecialidad.valueOf(
                            rs.getString("tipo_especialidad")));

            mecanico.setActivo(
                    rs.getBoolean("activo"));

            return mecanico;

        }
    }



}