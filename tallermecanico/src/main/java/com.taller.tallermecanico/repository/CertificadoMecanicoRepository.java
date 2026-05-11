package com.taller.tallermecanico.repository;

import com.taller.tallermecanico.enums.EstadoCertificado;
import com.taller.tallermecanico.model.CertificadoMecanico;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class CertificadoMecanicoRepository
        implements DAO<CertificadoMecanico> {

    private final JdbcTemplate jdbcTemplate;

    public CertificadoMecanicoRepository(
            JdbcTemplate jdbcTemplate) {

        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<CertificadoMecanico> listar() {

        String sql =
                "SELECT * FROM certificado_mecanico";

        return jdbcTemplate.query(sql,
                new CertificadoRowMapper());
    }

    @Override
    public CertificadoMecanico buscarPorId(
            Long id) {

        String sql = """
                SELECT * FROM certificado_mecanico
                WHERE id = ?
                """;

        List<CertificadoMecanico> resultados =
                jdbcTemplate.query(sql,
                        new CertificadoRowMapper(),
                        id);

        if (resultados.isEmpty()) {
            return null;
        }

        return resultados.get(0);
    }

    @Override
    public void guardar(
            CertificadoMecanico certificado) {

        String sql = """
                INSERT INTO certificado_mecanico
                (
                mecanico_id,
                numero_certificado,
                fecha_vencimiento,
                estado_certificado,
                nivel_certificacion
                )
                VALUES (?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(sql,

                certificado.getMecanicoId(),

                certificado.getNumeroCertificado(),

                certificado.getFechaVencimiento(),

                certificado.getEstadoCertificado()
                        .name(),

                certificado.getNivelCertificacion());
    }

    @Override
    public void actualizar(
            CertificadoMecanico certificado) {

        String sql = """
                UPDATE certificado_mecanico
                SET mecanico_id = ?,
                    numero_certificado = ?,
                    fecha_vencimiento = ?,
                    estado_certificado = ?,
                    nivel_certificacion = ?
                WHERE id = ?
                """;

        jdbcTemplate.update(sql,

                certificado.getMecanicoId(),

                certificado.getNumeroCertificado(),

                certificado.getFechaVencimiento(),

                certificado.getEstadoCertificado()
                        .name(),

                certificado.getNivelCertificacion(),

                certificado.getId());
    }

    @Override
    public void eliminar(Long id) {

        String sql = """
                DELETE FROM certificado_mecanico
                WHERE id = ?
                """;

        jdbcTemplate.update(sql, id);
    }

    public static class CertificadoRowMapper
            implements RowMapper<CertificadoMecanico> {

        @Override
        public CertificadoMecanico mapRow(
                ResultSet rs,
                int rowNum)
                throws SQLException {

            CertificadoMecanico certificado =
                    new CertificadoMecanico();

            certificado.setId(
                    rs.getLong("id"));

            certificado.setMecanicoId(
                    rs.getLong("mecanico_id"));

            certificado.setNumeroCertificado(
                    rs.getString(
                            "numero_certificado"));

            certificado.setFechaVencimiento(
                    rs.getDate(
                                    "fecha_vencimiento")
                            .toLocalDate());

            certificado.setEstadoCertificado(

                    EstadoCertificado.valueOf(

                            rs.getString(
                                    "estado_certificado")
                    )
            );

            certificado.setNivelCertificacion(
                    rs.getString(
                            "nivel_certificacion"));

            return certificado;
        }
    }
}