package com.pao.kentin.model.repositories;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.pao.kentin.model.entities.Fornada;

public class FornadaRepository implements GenericRepository<Integer, Fornada> {

    @Override
    public void create(Fornada f) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO fornada (pao_id, data_hora_inicio) VALUES (?, ?)";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, f.getPaoId());
            stmt.setTimestamp(2, f.getDataHoraInicio());
            stmt.executeUpdate();
        }
    }

    @Override
    public void update(Fornada f) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE fornada SET pao_id=?, data_hora_inicio=? WHERE id=?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, f.getPaoId());
            stmt.setTimestamp(2, f.getDataHoraInicio());
            stmt.setInt(3, f.getId());
            stmt.executeUpdate();
        }
    }

    @Override
public Fornada read(Integer id) throws SQLException, ClassNotFoundException {
    String sql = "SELECT * FROM fornada WHERE id=?";
    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            Fornada f = new Fornada();
            f.setId(rs.getInt("id"));
            f.setPaoId(rs.getInt("pao_id"));
            f.setDataHoraInicio(rs.getTimestamp("data_hora_inicio"));
            return f;
        }
    }
    return null;
}

    @Override
    public void delete(Fornada f) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM fornada WHERE id=?";
        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, f.getId());
            stmt.executeUpdate();
        }
    }

    @Override
public List<Fornada> readAll() throws SQLException, ClassNotFoundException {
    List<Fornada> lista = new ArrayList<>();
    String sql = "SELECT * FROM fornada";
    try (Connection conn = ConnectionManager.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {
        while (rs.next()) {
            Fornada f = new Fornada();
            f.setId(rs.getInt("id"));
            f.setPaoId(rs.getInt("pao_id"));
            f.setDataHoraInicio(rs.getTimestamp("data_hora_inicio"));
            lista.add(f);
        }
    }
    return lista;
}
}
