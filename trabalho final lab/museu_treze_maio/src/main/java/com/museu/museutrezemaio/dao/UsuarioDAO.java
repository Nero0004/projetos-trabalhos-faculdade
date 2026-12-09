package com.museu.museutrezemaio.dao;

import com.museu.museutrezemaio.db.Db;
import com.museu.museutrezemaio.model.Usuario;
import com.museu.museutrezemaio.util.SegurancaUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO implements CrudDAO<Usuario> {

    public Usuario autenticar(String email, String senhaTextoPuro) throws SQLException {
        String sql = "SELECT id, nome, email, senha, perfil, ativo FROM usuario WHERE email = ? AND ativo = true";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String hashBanco = rs.getString("senha");
                    String hashDigitado = SegurancaUtil.gerarHashSha256(senhaTextoPuro);
                    if (hashBanco.equals(hashDigitado)) {
                        return map(rs);
                    }
                }
            }
        }
        return null;
    }

    @Override
    public void inserir(Usuario u) throws SQLException {
        String sql = "INSERT INTO usuario (nome, email, senha, perfil, ativo) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, u.getNome());
            ps.setString(2, u.getEmail());
            ps.setString(3, SegurancaUtil.gerarHashSha256(u.getSenha()));
            ps.setString(4, u.getPerfil());
            ps.setBoolean(5, u.isAtivo());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) u.setId(rs.getInt(1));
            }
        }
    }

    @Override
    public void atualizar(Usuario u) throws SQLException {
        boolean alterarSenha = u.getSenha() != null && !u.getSenha().isBlank();
        String sql = alterarSenha
                ? "UPDATE usuario SET nome = ?, email = ?, senha = ?, perfil = ?, ativo = ? WHERE id = ?"
                : "UPDATE usuario SET nome = ?, email = ?, perfil = ?, ativo = ? WHERE id = ?";

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getNome());
            ps.setString(2, u.getEmail());
            if (alterarSenha) {
                ps.setString(3, SegurancaUtil.gerarHashSha256(u.getSenha()));
                ps.setString(4, u.getPerfil());
                ps.setBoolean(5, u.isAtivo());
                ps.setInt(6, u.getId());
            } else {
                ps.setString(3, u.getPerfil());
                ps.setBoolean(4, u.isAtivo());
                ps.setInt(5, u.getId());
            }
            ps.executeUpdate();
        }
    }

    @Override
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM usuario WHERE id = ?";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public Usuario buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, email, senha, perfil, ativo FROM usuario WHERE id = ?";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    @Override
    public List<Usuario> listar() throws SQLException {
        String sql = "SELECT id, nome, email, senha, perfil, ativo FROM usuario ORDER BY nome";
        List<Usuario> lista = new ArrayList<>();
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        }
        return lista;
    }

    private Usuario map(ResultSet rs) throws SQLException {
        return new Usuario(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("email"),
                rs.getString("senha"),
                rs.getString("perfil"),
                rs.getBoolean("ativo")
        );
    }
}
