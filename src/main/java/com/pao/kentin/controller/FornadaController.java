package com.pao.kentin.controller;

import com.pao.kentin.model.entities.Fornada;
import com.pao.kentin.model.repositories.RepositoryFacade;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/fornadas")
public class FornadaController {

    @Autowired
    private RepositoryFacade facade;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Fornada fornada) {
        try {
            facade.salvarFornada(fornada);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping
    public ResponseEntity<?> update(@RequestBody Fornada fornada) {
        try {
            facade.atualizarFornada(fornada);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Erro ao atualizar fornada", e);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Fornada> read(@PathVariable int id) {
        try {
            Fornada f = facade.buscarFornadaPorId(id);
            if (f == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Fornada não encontrada");
            }
            return ResponseEntity.ok(f);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Erro ao buscar fornada", e);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) {
        try {
            Fornada f = facade.buscarFornadaPorId(id);
            if (f == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Fornada não encontrada");
            }
            facade.deletarFornada(f);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Erro ao deletar fornada", e);
        }
    }

    @GetMapping
    public ResponseEntity<List<Fornada>> readAll() {
        try {
            List<Fornada> fornadas = facade.listarFornadas();
            return ResponseEntity.ok(fornadas);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Erro ao listar fornadas", e);
        }
    }
}
