package br.com.mensageria.dto;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.constraints.NotNull;
/**
* Record = DTO imutável. O JSON do cliente deve ter forma { "payload": { ... } }.
* @NotNull garante que "payload" veio no JSON (validação antes do service).
*/
public record NovoEventoRequest(
@NotNull(message = "Payload é obrigatório")
Object payload
) {}