package com.dojo.campeonatodobra.cliente;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class EnviarEquipe {

    static final String ARENA = "https://quiver-value-subtype.ngrok-free.dev/api/equipes";

    public static void main(String[] args) throws Exception {
        String json = """
                {
                  "nome": "Avatares do Java",
                  "teamKey": "Avatares-do-java",
                  "lutadores": [
                    {
                      "nome": "LUTADOR 1",
                      "elemento": "FOGO",
                      "habilidades": {
                        "FORCA": 50,
                        "VELOCIDADE": 60,
                        "STAMINA": 85,
                        "INTELIGENCIA": 100,
                        "DOMINIO_TECNICA": 70
                      },
                      "ordemCombate": ["INTELIGENCIA", "STAMINA", "DOMINIO_TECNICA"]
                    },
                    {
                      "nome": "LUTADOR 2",
                      "elemento": "AGUA",
                      "habilidades": {
                        "FORCA": 100,
                        "VELOCIDADE": 85,
                        "STAMINA": 70,
                        "INTELIGENCIA": 60,
                        "DOMINIO_TECNICA": 50 "FORCA", "VELOCIDADE", "STAMINA"
                      },
                      "ordemCombate": ["FORCA", "VELOCIDADE", "STAMINA"]
                    },
                    {
                      "nome": "LUTADOR 3",
                      "elemento": "TERRA",
                      "habilidades": {
                        "FORCA": 50
                        "VELOCIDADE": 85
                        "STAMINA":  100
                        "INTELIGENCIA": 70
                        "DOMINIO_TECNICA": 60
                      },
                      "ordemCombate": ["STAMINA", "VELOCIDADE", "INTELIGENCIA"]
                    }
                  ]
                }
                """;

        HttpRequest req = HttpRequest.newBuilder(URI.create(ARENA + "/api/equipes"))
                .header("Content-Type", "application/json")
                .header("X-Team-Key", "Avatares-do-java")
                .header("X-Tunnel-Skip-AntiPhishing-Page", "true")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> resp = HttpClient.newHttpClient()
                .send(req, HttpResponse.BodyHandlers.ofString());
        System.out.println(resp.statusCode() + " " + resp.body());
    }
}
