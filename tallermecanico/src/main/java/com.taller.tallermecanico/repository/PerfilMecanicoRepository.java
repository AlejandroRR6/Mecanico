package com.taller.tallermecanico.repository;

import com.taller.tallermecanico.model.PerfilMecanico;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class PerfilMecanicoRepository
        implements DAO<PerfilMecanico> {

    private final JdbcTemplate jdbcTemplate;

    public PerfilMecanicoRepository(
            JdbcTemplate jdbcTemplate) {

        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<PerfilMecanico> listar() {

        String sql =
                "SELECT * FROM perfil_mecanico";

        return jdbcTemplate.query(sql,
                new PerfilRowMapper());
    }

    @Override
    public PerfilMecanico buscarPorId(Long id) {

        String sql =
                "SELECT * FROM perfil_mecanico WHERE id = ?";

        List<PerfilMecanico> resultados =
                jdbcTemplate.query(sql,
                        new PerfilRowMapper(),
                        id);

        if (resultados.isEmpty()) {
            return null;
        }

        return resultados.get(0);
    }

    @Override
    public void guardar(
            PerfilMecanico perfil) {

        String sql = """
                INSERT INTO perfil_mecanico
                (direccion, telefono,
                 correo, mecanico_id)
                VALUES (?, ?, ?, ?)
                """;

        jdbcTemplate.update(sql,
                perfil.getDireccion(),
                perfil.getTelefono(),
                perfil.getCorreo(),
                perfil.getMecanicoId());
    }

    @Override
    public void actualizar(
            PerfilMecanico perfil) {

        String sql = """
                UPDATE perfil_mecanico
                SET direccion = ?,
                    telefono = ?,
                    correo = ?,
                    mecanico_id = ?
                WHERE id = ?
                """;

        jdbcTemplate.update(sql,
                perfil.getDireccion(),
                perfil.getTelefono(),
                perfil.getCorreo(),
                perfil.getMecanicoId(),
                perfil.getId());
    }

    @Override
    public void eliminar(Long id) {

        String sql =
                "DELETE FROM perfil_mecanico WHERE id = ?";

        jdbcTemplate.update(sql, id);
    }

    public static class PerfilRowMapper
            implements RowMapper<PerfilMecanico> {

        @Override
        public PerfilMecanico mapRow(
                ResultSet rs,
                int rowNum)
                throws SQLException {

            PerfilMecanico perfil =
                    new PerfilMecanico();

            perfil.setId(rs.getLong("id"));

            perfil.setDireccion(
                    rs.getString("direccion"));

            perfil.setTelefono(
                    rs.getString("telefono"));

            perfil.setCorreo(
                    rs.getString("correo"));

            perfil.setMecanicoId(
                    rs.getLong("mecanico_id"));

            return perfil;
        }
    }
}