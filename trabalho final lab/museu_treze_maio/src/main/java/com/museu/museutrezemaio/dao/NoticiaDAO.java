package com.museu.museutrezemaio.dao;

import com.museu.museutrezemaio.db.Db;
import com.museu.museutrezemaio.model.Categoria;
import com.museu.museutrezemaio.model.Noticia;
import com.museu.museutrezemaio.model.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NoticiaDAO implements CrudDAO<Noticia> {

    @Override
    public void inserir(Noticia n) throws SQLException {
        String sql = "INSERT INTO noticia (titulo, resumo, texto, imagem_capa, situacao, destaque, data_publicacao, id_categoria, id_autor) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, n.getTitulo());
            ps.setString(2, n.getResumo());
            ps.setString(3, n.getTexto());
            ps.setString(4, n.getImagemCapa());
            ps.setString(5, n.getSituacao());
            ps.setBoolean(6, n.isDestaque());
            ps.setTimestamp(7, n.getDataPublicacao() != null ? Timestamp.valueOf(n.getDataPublicacao()) : null);
            ps.setInt(8, n.getCategoria().getId());
            ps.setInt(9, n.getAutor().getId());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) n.setId(rs.getInt(1));
            }
        }
    }

    @Override
    public void atualizar(Noticia n) throws SQLException {
        String sql = "UPDATE noticia SET titulo=?, resumo=?, texto=?, imagem_capa=?, situacao=?, destaque=?, data_publicacao=?, id_categoria=? WHERE id=?";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, n.getTitulo());
            ps.setString(2, n.getResumo());
            ps.setString(3, n.getTexto());
            ps.setString(4, n.getImagemCapa());
            ps.setString(5, n.getSituacao());
            ps.setBoolean(6, n.isDestaque());
            ps.setTimestamp(7, n.getDataPublicacao() != null ? Timestamp.valueOf(n.getDataPublicacao()) : null);
            ps.setInt(8, n.getCategoria().getId());
            ps.setInt(9, n.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM noticia WHERE id = ?";
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public Noticia buscarPorId(int id) throws SQLException {
        String sql = "SELECT n.*, c.nome AS cat_nome, u.nome AS autor_nome " +
                "FROM noticia n " +
                "INNER JOIN categoria c ON n.id_categoria = c.id " +
                "INNER JOIN usuario u ON n.id_autor = u.id " +
                "WHERE n.id = ?";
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
    public List<Noticia> listar() throws SQLException {
        String sql = "SELECT n.*, c.nome AS cat_nome, u.nome AS autor_nome " +
                "FROM noticia n " +
                "INNER JOIN categoria c ON n.id_categoria = c.id " +
                "INNER JOIN usuario u ON n.id_autor = u.id " +
                "ORDER BY n.id DESC";
        List<Noticia> lista = new ArrayList<>();
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(map(rs));
        }
        return lista;
    }

    public List<Noticia> listarFeed(Integer idCategoria, String termoBusca) throws SQLException {
        StringBuilder sql = new StringBuilder(
                "SELECT n.*, c.nome AS cat_nome, u.nome AS autor_nome " +
                        "FROM noticia n " +
                        "INNER JOIN categoria c ON n.id_categoria = c.id " +
                        "INNER JOIN usuario u ON n.id_autor = u.id " +
                        "WHERE n.situacao = 'PUBLICADA' "
        );

        if (idCategoria != null) {
            sql.append("AND n.id_categoria = ? ");
        }
        if (termoBusca != null && !termoBusca.isBlank()) {
            sql.append("AND (n.titulo LIKE ? OR n.resumo LIKE ? OR n.texto LIKE ?) ");
        }
        sql.append("ORDER BY n.destaque DESC, n.data_publicacao DESC");

        List<Noticia> lista = new ArrayList<>();
        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            int idx = 1;
            if (idCategoria != null) {
                ps.setInt(idx++, idCategoria);
            }
            if (termoBusca != null && !termoBusca.isBlank()) {
                String filtro = "%" + termoBusca.trim() + "%";
                ps.setString(idx++, filtro);
                ps.setString(idx++, filtro);
                ps.setString(idx++, filtro);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(map(rs));
            }
        }
        return lista;
    }

    private Noticia map(ResultSet rs) throws SQLException {
        Noticia n = new Noticia();
        n.setId(rs.getInt("id"));
        n.setTitulo(rs.getString("titulo"));
        n.setResumo(rs.getString("resumo"));
        n.setTexto(rs.getString("texto"));
        n.setImagemCapa(rs.getString("imagem_capa"));
        n.setSituacao(rs.getString("situacao"));
        n.setDestaque(rs.getBoolean("destaque"));

        Timestamp ts = rs.getTimestamp("data_publicacao");
        if (ts != null) n.setDataPublicacao(ts.toLocalDateTime());

        Categoria c = new Categoria();
        c.setId(rs.getInt("id_categoria"));
        c.setNome(rs.getString("cat_nome"));
        n.setCategoria(c);

        Usuario u = new Usuario();
        u.setId(rs.getInt("id_autor"));
        u.setNome(rs.getString("autor_nome"));
        n.setAutor(u);

        return n;
    }
}