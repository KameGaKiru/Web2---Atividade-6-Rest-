package com.pao.kentin.controller;

import com.pao.kentin.model.entities.Pao;
import com.pao.kentin.model.repositories.RepositoryFacade;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/paes")
public class PaoController {

    @Autowired
    private RepositoryFacade facade;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Pao pao) {
        try {
            facade.salvarPao(pao);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping
    public ResponseEntity<?> update(@RequestBody Pao pao) {
        try {
            facade.atualizarPao(pao);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Erro ao atualizar pão", e);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pao> read(@PathVariable int id) {
        try {
            Pao p = facade.buscarPaoPorId(id);
            if (p == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pão não encontrado");
            }
            return ResponseEntity.ok(p);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Erro ao buscar pão", e);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) {
        try {
            Pao p = facade.buscarPaoPorId(id);
            if (p == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pão não encontrado");
            }
            facade.deletarPao(p);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Erro ao deletar pão", e);
        }
    }

    @GetMapping
    public ResponseEntity<List<Pao>> readAll() {
        try {
            List<Pao> paes = facade.listarPaes();
            return ResponseEntity.ok(paes);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Erro ao listar pães", e);
        }
    }
}
