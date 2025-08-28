package com.pao.kentin.model.repositories;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.pao.kentin.model.entities.Pao;

public class PaoRepository implements GenericRepository<Integer, Pao> {

    @Override
    public void create(Pao p) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO pao (nome, descricao, cor, tempo_preparo_minutos) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getDescricao());
            stmt.setString(3, p.getCor());
            stmt.setInt(4, p.getTempoPreparoMinutos());            
            stmt.executeUpdate();
        }
    }

    @Override
    public void update(Pao p) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE pao SET nome=?, descricao=?, cor=?, tempo_preparo_minutos=? WHERE id=?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getDescricao());
            stmt.setString(3, p.getCor());
            stmt.setInt(4, p.getTempoPreparoMinutos());
            stmt.setInt(5, p.getId());
            stmt.executeUpdate();
        }
    }

    @Override
public Pao read(Integer id) throws SQLException, ClassNotFoundException {
    String sql = "SELECT * FROM pao WHERE id=?";
    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            Pao p = new Pao();
            p.setId(rs.getInt("id"));
            p.setNome(rs.getString("nome"));
            p.setDescricao(rs.getString("descricao"));
            p.setCor(rs.getString("cor"));
            p.setTempoPreparoMinutos(rs.getInt("tempo_preparo_minutos"));
            return p;
        }
    }
    return null;
}

    @Override
    public void delete(Pao p) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM pao WHERE id=?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, p.getId());
            stmt.executeUpdate();
        }
    }

    @Override
    public List<Pao> readAll() throws SQLException, ClassNotFoundException {
        List<Pao> lista = new ArrayList<>();
        String sql = "SELECT * FROM pao";
        try (Connection conn = ConnectionManager.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
            Pao p = new Pao();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setDescricao(rs.getString("descricao"));
                p.setCor(rs.getString("cor"));
                p.setTempoPreparoMinutos(rs.getInt("tempo_preparo_minutos"));
                lista.add(p);
        }
    }
    return lista;
    }
        
}
