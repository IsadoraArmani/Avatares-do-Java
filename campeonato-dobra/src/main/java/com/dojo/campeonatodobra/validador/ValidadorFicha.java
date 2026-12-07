package com.dojo.campeonatodobra.validador;

import com.dojo.campeonatodobra.model.Equipe;
import com.dojo.campeonatodobra.model.Habilidade;
import com.dojo.campeonatodobra.model.Lutador;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ValidadorFicha {

    public boolean equipeValida(Equipe equipe) {
        if (equipe.getLutadores().size() != 3) {
            return false;
        }
        for (Lutador lutador : equipe.getLutadores()) {
            if (!lutadorValido(lutador)) {
                return false;
            }
        }
        return true;
    }

    public boolean lutadorValido(Lutador lutador) {
        if (lutador.getElemento() == null) {
            return false;
        }
        if (!habilidadesValidas(lutador)) {
            return false;
        }
        return ordemCombateValida(lutador.getOrdemCombate());
    }

    public boolean habilidadesValidas(Lutador lutador) {
        List<Integer> valoresEsperados = new ArrayList<>();
        valoresEsperados.add(50);
        valoresEsperados.add(60);
        valoresEsperados.add(70);
        valoresEsperados.add(85);
        valoresEsperados.add(100);

        for (Habilidade habilidade : Habilidade.values()) {
            Integer valor = lutador.getHabilidades().get(habilidade);
            if (valor == null || !valoresEsperados.contains(valor)) {
                return false;
            }
            valoresEsperados.remove(valor);
        }
        return valoresEsperados.isEmpty();
    }

    public boolean ordemCombateValida(List<Habilidade> ordemCombate) {
        if (ordemCombate.size() != 3) {
            return false;
        }
        List<Habilidade> usadas = new ArrayList<>();
        for (Habilidade habilidade : ordemCombate) {
            if (usadas.contains(habilidade)) {
                return false;
            }
            usadas.add(habilidade);
        }
        return true;
    }
}
