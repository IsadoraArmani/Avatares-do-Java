package com.dojo.campeonatodobra.controller;

import com.dojo.campeonatodobra.model.Equipe;
import com.dojo.campeonatodobra.model.Lutador;
import com.dojo.campeonatodobra.repositorio.EquipeRepositorio;
import com.dojo.campeonatodobra.validador.ValidadorFicha;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/equipes")
public class EquipeController {

    private final EquipeRepositorio repositorio;
    private final ValidadorFicha validador;

    public EquipeController(EquipeRepositorio repositorio, ValidadorFicha validador) {
        this.repositorio = repositorio;
        this.validador = validador;
    }

    @PostMapping
    public ResponseEntity<Object> criar(@RequestHeader("X-Team-Key") String teamKey,
                                        @RequestBody Equipe equipe) {
        if (!validador.equipeValida(equipe)) {
            return ResponseEntity.status(400).body("Ficha fora da regra");
        }
        if (!teamKey.equals(equipe.getTeamKey())) {
            return ResponseEntity.status(403).body("X-Team-Key diferente do teamKey do corpo");
        }
        if (repositorio.buscarPorTeamKey(equipe.getTeamKey()) != null) {
            return ResponseEntity.status(409).body("Ja existe uma equipe com essa teamKey");
        }
        return ResponseEntity.status(201).body(repositorio.salvar(equipe));
    }

    @GetMapping
    public List<Equipe> listar() {
        return repositorio.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> buscar(@PathVariable Long id) {
        Equipe equipe = repositorio.buscarPorId(id);
        if (equipe == null) {
            return ResponseEntity.status(404).body("Equipe nao encontrada");
        }
        return ResponseEntity.ok(equipe);
    }

    @GetMapping("/{id}/lutadores")
    public ResponseEntity<Object> listarLutadores(@PathVariable Long id) {
        Equipe equipe = repositorio.buscarPorId(id);
        if (equipe == null) {
            return ResponseEntity.status(404).body("Equipe nao encontrada");
        }
        return ResponseEntity.ok(equipe.getLutadores());
    }

    @PostMapping("/{id}/lutadores")
    public ResponseEntity<Object> adicionarLutador(@PathVariable Long id,
                                                   @RequestHeader("X-Team-Key") String teamKey,
                                                   @RequestBody Lutador lutador) {
        Equipe equipe = repositorio.buscarPorId(id);
        if (equipe == null) {
            return ResponseEntity.status(404).body("Equipe nao encontrada");
        }
        if (!equipe.getTeamKey().equals(teamKey)) {
            return ResponseEntity.status(403).body("A chave nao confere");
        }
        if (!validador.lutadorValido(lutador)) {
            return ResponseEntity.status(400).body("Ficha fora da regra");
        }
        if (equipe.getLutadores().size() >= 3) {
            return ResponseEntity.status(422).body("A equipe ja tem 3 lutadores");
        }
        return ResponseEntity.status(201).body(repositorio.adicionarLutador(equipe, lutador));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> remover(@PathVariable Long id,
                                          @RequestHeader("X-Team-Key") String teamKey) {
        Equipe equipe = repositorio.buscarPorId(id);
        if (equipe == null) {
            return ResponseEntity.status(404).body("Equipe nao encontrada");
        }
        if (!equipe.getTeamKey().equals(teamKey)) {
            return ResponseEntity.status(403).body("A chave nao confere");
        }
        repositorio.removerEquipe(equipe);
        return ResponseEntity.noContent().build();
    }
}
