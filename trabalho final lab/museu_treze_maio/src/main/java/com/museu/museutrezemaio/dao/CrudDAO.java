package com.museu.museutrezemaio.dao;

import java.sql.SQLException;
import java.util.List;

public interface CrudDAO<V> {
    void inserir(V entidade) throws SQLException;
    void atualizar(V entidade) throws SQLException;
    void excluir(int id) throws SQLException;
    V buscarPorId(int id) throws SQLException;
    List<V> listar() throws SQLException;
}