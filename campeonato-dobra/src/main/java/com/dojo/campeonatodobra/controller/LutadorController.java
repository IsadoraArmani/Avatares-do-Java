package com.dojo.campeonatodobra.controller;

import com.dojo.campeonatodobra.model.Equipe;
import com.dojo.campeonatodobra.model.Habilidade;
import com.dojo.campeonatodobra.model.Lutador;
import com.dojo.campeonatodobra.repositorio.EquipeRepositorio;
import com.dojo.campeonatodobra.validador.ValidadorFicha;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/lutadores")
public class LutadorController {

    private final EquipeRepositorio repositorio;
    private final ValidadorFicha validador;

    public LutadorController(EquipeRepositorio repositorio, ValidadorFicha validador) {
        this.repositorio = repositorio;
        this.validador = validador;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> buscar(@PathVariable Long id) {
        Lutador lutador = repositorio.buscarLutadorPorId(id);
        if (lutador == null) {
            return ResponseEntity.status(404).body("Lutador nao encontrado");
        }
        return ResponseEntity.ok(lutador);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> atualizar(@PathVariable Long id,
                                            @RequestHeader("X-Team-Key") String teamKey,
                                            @RequestBody Lutador novaFicha) {
        Equipe equipe = repositorio.buscarEquipeDoLutador(id);
        if (equipe == null) {
            return ResponseEntity.status(404).body("Lutador nao encontrado");
        }
        if (!equipe.getTeamKey().equals(teamKey)) {
            return ResponseEntity.status(403).body("A chave nao confere");
        }
        if (!validador.lutadorValido(novaFicha)) {
            return ResponseEntity.status(400).body("Ficha fora da regra");
        }
        Lutador lutador = repositorio.buscarLutadorPorId(id);
        lutador.setNome(novaFicha.getNome());
        lutador.setElemento(novaFicha.getElemento());
        lutador.setHabilidades(novaFicha.getHabilidades());
        lutador.setOrdemCombate(novaFicha.getOrdemCombate());
        return ResponseEntity.ok(lutador);
    }

    @PutMapping("/{id}/ordem-combate")
    public ResponseEntity<Object> atualizarOrdemCombate(@PathVariable Long id,
                                                        @RequestHeader("X-Team-Key") String teamKey,
                                                        @RequestBody List<Habilidade> ordemCombate) {
        Equipe equipe = repositorio.buscarEquipeDoLutador(id);
        if (equipe == null) {
            return ResponseEntity.status(404).body("Lutador nao encontrado");
        }
        if (!equipe.getTeamKey().equals(teamKey)) {
            return ResponseEntity.status(403).body("A chave nao confere");
        }
        if (!validador.ordemCombateValida(ordemCombate)) {
            return ResponseEntity.status(422).body("Ordem de combate precisa de 3 habilidades diferentes");
        }
        Lutador lutador = repositorio.buscarLutadorPorId(id);
        lutador.setOrdemCombate(ordemCombate);
        return ResponseEntity.ok(lutador);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> remover(@PathVariable Long id,
                                          @RequestHeader("X-Team-Key") String teamKey) {
        Equipe equipe = repositorio.buscarEquipeDoLutador(id);
        if (equipe == null) {
            return ResponseEntity.status(404).body("Lutador nao encontrado");
        }
        if (!equipe.getTeamKey().equals(teamKey)) {
            return ResponseEntity.status(403).body("A chave nao confere");
        }
        Lutador lutador = repositorio.buscarLutadorPorId(id);
        equipe.getLutadores().remove(lutador);
        return ResponseEntity.noContent().build();
    }
}
