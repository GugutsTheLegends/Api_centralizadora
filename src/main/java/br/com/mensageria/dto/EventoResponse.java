package br.com.mensageria.dto;

import br.com.mensageria.entity.Evento;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.Instant;

public record EventoResponse(
    Long id,
    JsonNode payload, // Mantemos JsonNode para o Postman receber um JSON bonito
    Evento.StatusEvento status,
    String resultado,
    Instant criadoEm,
    Instant processadoEm
) {
    // ObjectMapper estático para conversão de String para JSON
    private static final ObjectMapper mapper = new ObjectMapper();

    public static EventoResponse from(Evento evento) {
        JsonNode jsonPayload = null;
        try {
            // Converte a String do banco de volta para objeto JSON
            jsonPayload = mapper.readTree(evento.getPayload());
        } catch (Exception e) {
            // Caso falhe, cria um nó de texto simples
            jsonPayload = mapper.valueToTree(evento.getPayload());
        }

        return new EventoResponse(
            evento.getId(),
            jsonPayload,
            evento.getStatus(),
            evento.getResultado(),
            evento.getCriadoEm(),
            evento.getProcessadoEm()
        );
    }
}
