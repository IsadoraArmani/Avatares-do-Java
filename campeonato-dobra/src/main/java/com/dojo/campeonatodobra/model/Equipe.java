package com.dojo.campeonatodobra.model;

import java.util.ArrayList;
import java.util.List;

public class Equipe {

    private Long id;
    private String nome;
    private String teamKey;
    private List<Lutador> lutadores = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTeamKey() {
        return teamKey;
    }

    public void setTeamKey(String teamKey) {
        this.teamKey = teamKey;
    }

    public List<Lutador> getLutadores() {
        return lutadores;
    }

    public void setLutadores(List<Lutador> lutadores) {
        this.lutadores = lutadores;
    }
}
