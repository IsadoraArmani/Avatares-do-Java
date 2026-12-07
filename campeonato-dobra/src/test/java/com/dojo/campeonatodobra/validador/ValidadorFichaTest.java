package com.dojo.campeonatodobra.validador;

import com.dojo.campeonatodobra.model.Elemento;
import com.dojo.campeonatodobra.model.Equipe;
import com.dojo.campeonatodobra.model.Habilidade;
import com.dojo.campeonatodobra.model.Lutador;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ValidadorFichaTest {

    private ValidadorFicha validador = new ValidadorFicha();

    private Lutador criarLutadorValido() {
        Map<Habilidade, Integer> habilidades = new HashMap<>();
        habilidades.put(Habilidade.FORCA, 100);
        habilidades.put(Habilidade.VELOCIDADE, 85);
        habilidades.put(Habilidade.STAMINA, 70);
        habilidades.put(Habilidade.INTELIGENCIA, 60);
        habilidades.put(Habilidade.DOMINIO_TECNICA, 50);

        List<Habilidade> ordemCombate = new ArrayList<>();
        ordemCombate.add(Habilidade.FORCA);
        ordemCombate.add(Habilidade.VELOCIDADE);
        ordemCombate.add(Habilidade.STAMINA);

        Lutador lutador = new Lutador();
        lutador.setNome("NOME");
        lutador.setElemento(Elemento.FOGO);
        lutador.setHabilidades(habilidades);
        lutador.setOrdemCombate(ordemCombate);
        return lutador;
    }

    private Equipe criarEquipe(int quantidadeLutadores) {
        Equipe equipe = new Equipe();
        equipe.setNome("Nome da Equipe");
        equipe.setTeamKey("nome-da-equipe");
        for (int i = 0; i < quantidadeLutadores; i++) {
            equipe.getLutadores().add(criarLutadorValido());
        }
        return equipe;
    }

    @Test
    void lutadorValidoDeveSerAceito() {
        assertTrue(validador.lutadorValido(criarLutadorValido()));
    }

    @Test
    void equipeComTresLutadoresDeveSerAceita() {
        assertTrue(validador.equipeValida(criarEquipe(3)));
    }

    @Test
    void equipeComDoisLutadoresDeveSerRecusada() {
        assertFalse(validador.equipeValida(criarEquipe(2)));
    }

    @Test
    void equipeComQuatroLutadoresDeveSerRecusada() {
        assertFalse(validador.equipeValida(criarEquipe(4)));
    }

    @Test
    void elementoVazioDeveSerRecusado() {
        Lutador lutador = criarLutadorValido();
        lutador.setElemento(null);
        assertFalse(validador.lutadorValido(lutador));
    }

    @Test
    void valoresRepetidosDevemSerRecusados() {
        Lutador lutador = criarLutadorValido();
        lutador.getHabilidades().put(Habilidade.FORCA, 100);
        lutador.getHabilidades().put(Habilidade.VELOCIDADE, 100);
        lutador.getHabilidades().put(Habilidade.STAMINA, 70);
        lutador.getHabilidades().put(Habilidade.INTELIGENCIA, 50);
        lutador.getHabilidades().put(Habilidade.DOMINIO_TECNICA, 45);
        assertFalse(validador.lutadorValido(lutador));
    }

    @Test
    void faltandoHabilidadeDeveSerRecusado() {
        Lutador lutador = criarLutadorValido();
        lutador.getHabilidades().remove(Habilidade.DOMINIO_TECNICA);
        assertFalse(validador.lutadorValido(lutador));
    }

    @Test
    void ordemCombateRepetidaDeveSerRecusada() {
        Lutador lutador = criarLutadorValido();
        List<Habilidade> ordemCombate = new ArrayList<>();
        ordemCombate.add(Habilidade.FORCA);
        ordemCombate.add(Habilidade.FORCA);
        ordemCombate.add(Habilidade.STAMINA);
        lutador.setOrdemCombate(ordemCombate);
        assertFalse(validador.lutadorValido(lutador));
    }

    @Test
    void ordemCombateComDuasHabilidadesDeveSerRecusada() {
        Lutador lutador = criarLutadorValido();
        lutador.getOrdemCombate().remove(2);
        assertFalse(validador.lutadorValido(lutador));
    }
}
