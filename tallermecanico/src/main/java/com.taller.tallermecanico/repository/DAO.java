package com.taller.tallermecanico.repository;

import java.util.List;

public interface DAO<T> {

    List<T> listar();

    T buscarPorId(Long id);

    void guardar(T objeto);

    void actualizar(T objeto);

    void eliminar(Long id);

}