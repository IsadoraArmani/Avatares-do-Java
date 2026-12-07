package com.dojo.campeonatodobra.model;

import java.util.List;
import java.util.Map;

public class Lutador {

    private Long id;
    private String nome;
    private Elemento elemento;
    private Map<Habilidade, Integer> habilidades;
    private List<Habilidade> ordemCombate;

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

    public Elemento getElemento() {
        return elemento;
    }

    public void setElemento(Elemento elemento) {
        this.elemento = elemento;
    }

    public Map<Habilidade, Integer> getHabilidades() {
        return habilidades;
    }

    public void setHabilidades(Map<Habilidade, Integer> habilidades) {
        this.habilidades = habilidades;
    }

    public List<Habilidade> getOrdemCombate() {
        return ordemCombate;
    }

    public void setOrdemCombate(List<Habilidade> ordemCombate) {
        this.ordemCombate = ordemCombate;
    }
}
