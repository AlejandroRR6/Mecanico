package com.taller.tallermecanico.repository;

import com.taller.tallermecanico.model.Herramienta;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class HerramientaRepository
        implements DAO<Herramienta> {

    private final JdbcTemplate jdbcTemplate;

    public HerramientaRepository(
            JdbcTemplate jdbcTemplate) {

        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Herramienta> listar() {

        String sql =
                "SELECT * FROM herramienta";

        return jdbcTemplate.query(sql,
                new HerramientaRowMapper());
    }

    @Override
    public Herramienta buscarPorId(
            Long id) {

        String sql = """
                SELECT * FROM herramienta
                WHERE id = ?
                """;

        List<Herramienta> resultados =
                jdbcTemplate.query(sql,
                        new HerramientaRowMapper(),
                        id);

        if (resultados.isEmpty()) {
            return null;
        }

        return resultados.get(0);
    }

    @Override
    public void guardar(
            Herramienta herramienta) {

        String sql = """
                INSERT INTO herramienta
                (
                nombre_herramienta,
                marca,
                tipo_herramienta,
                disponible
                )
                VALUES (?, ?, ?, ?)
                """;

        jdbcTemplate.update(sql,

                herramienta.getNombreHerramienta(),

                herramienta.getMarca(),

                herramienta.getTipoHerramienta(),

                herramienta.getDisponible());
    }

    @Override
    public void actualizar(
            Herramienta herramienta) {

        String sql = """
                UPDATE herramienta
                SET nombre_herramienta = ?,
                    marca = ?,
                    tipo_herramienta = ?,
                    disponible = ?
                WHERE id = ?
                """;

        jdbcTemplate.update(sql,

                herramienta.getNombreHerramienta(),

                herramienta.getMarca(),

                herramienta.getTipoHerramienta(),

                herramienta.getDisponible(),

                herramienta.getId());
    }

    @Override
    public void eliminar(Long id) {

        String sql = """
                DELETE FROM herramienta
                WHERE id = ?
                """;

        jdbcTemplate.update(sql, id);
    }

    public static class HerramientaRowMapper
            implements RowMapper<Herramienta> {

        @Override
        public Herramienta mapRow(
                ResultSet rs,
                int rowNum)
                throws SQLException {

            Herramienta herramienta =
                    new Herramienta();

            herramienta.setId(
                    rs.getLong("id"));

            herramienta.setNombreHerramienta(
                    rs.getString(
                            "nombre_herramienta"));

            herramienta.setMarca(
                    rs.getString("marca"));

            herramienta.setTipoHerramienta(
                    rs.getString(
                            "tipo_herramienta"));

            herramienta.setDisponible(
                    rs.getBoolean(
                            "disponible"));

            return herramienta;
        }
    }
}