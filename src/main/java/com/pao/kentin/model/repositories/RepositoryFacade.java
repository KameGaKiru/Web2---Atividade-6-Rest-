package com.pao.kentin.model.repositories;

import com.pao.kentin.model.entities.Fornada;
import com.pao.kentin.model.entities.Pao;

import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class RepositoryFacade {

    private GenericRepository<Integer, Pao> rPao;
    private GenericRepository<Integer, Fornada> rFornada;

    public RepositoryFacade() {
        this.rPao = new PaoRepository();
        this.rFornada = new FornadaRepository();
    }

    // --- Métodos de Pão ---
    public void salvarPao(Pao pao) throws SQLException, ClassNotFoundException {
        rPao.create(pao);
    }

    public Pao buscarPaoPorId(int id) throws SQLException, ClassNotFoundException {
        return rPao.read(id);
    }

    public List<Pao> listarPaes() throws SQLException, ClassNotFoundException {
        return rPao.readAll();
    }

    public void atualizarPao(Pao pao) throws SQLException, ClassNotFoundException {
        rPao.update(pao);
    }

    public void deletarPao(Pao pao) throws SQLException, ClassNotFoundException {
        rPao.delete(pao);
    }

    // --- Métodos de Fornada ---
    public void salvarFornada(Fornada fornada) throws SQLException, ClassNotFoundException {
        rFornada.create(fornada);
    }

    public Fornada buscarFornadaPorId(int id) throws SQLException, ClassNotFoundException {
        return rFornada.read(id);
    }

    public List<Fornada> listarFornadas() throws SQLException, ClassNotFoundException {
        return rFornada.readAll();
    }

    public void atualizarFornada(Fornada fornada) throws SQLException, ClassNotFoundException {
        rFornada.update(fornada);
    }

    public void deletarFornada(Fornada fornada) throws SQLException, ClassNotFoundException {
        rFornada.delete(fornada);
    }
}
