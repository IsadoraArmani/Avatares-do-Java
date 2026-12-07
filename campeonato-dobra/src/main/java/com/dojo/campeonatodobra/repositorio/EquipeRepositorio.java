package com.dojo.campeonatodobra.repositorio;

import com.dojo.campeonatodobra.model.Equipe;
import com.dojo.campeonatodobra.model.Lutador;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EquipeRepositorio {

    private List<Equipe> equipes = new ArrayList<>();
    private long proximoIdEquipe = 1;
    private long proximoIdLutador = 1;

    public Equipe salvar(Equipe equipe) {
        equipe.setId(proximoIdEquipe);
        proximoIdEquipe++;
        for (Lutador lutador : equipe.getLutadores()) {
            lutador.setId(proximoIdLutador);
            proximoIdLutador++;
        }
        equipes.add(equipe);
        return equipe;
    }

    public Lutador adicionarLutador(Equipe equipe, Lutador lutador) {
        lutador.setId(proximoIdLutador);
        proximoIdLutador++;
        equipe.getLutadores().add(lutador);
        return lutador;
    }

    public List<Equipe> listar() {
        return equipes;
    }

    public Equipe buscarPorId(Long id) {
        for (Equipe equipe : equipes) {
            if (equipe.getId().equals(id)) {
                return equipe;
            }
        }
        return null;
    }

    public Equipe buscarPorTeamKey(String teamKey) {
        for (Equipe equipe : equipes) {
            if (equipe.getTeamKey().equals(teamKey)) {
                return equipe;
            }
        }
        return null;
    }

    public Lutador buscarLutadorPorId(Long id) {
        for (Equipe equipe : equipes) {
            for (Lutador lutador : equipe.getLutadores()) {
                if (lutador.getId().equals(id)) {
                    return lutador;
                }
            }
        }
        return null;
    }

    public Equipe buscarEquipeDoLutador(Long idLutador) {
        for (Equipe equipe : equipes) {
            for (Lutador lutador : equipe.getLutadores()) {
                if (lutador.getId().equals(idLutador)) {
                    return equipe;
                }
            }
        }
        return null;
    }

    public void removerEquipe(Equipe equipe) {
        equipes.remove(equipe);
    }
}
