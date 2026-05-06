package meu_worker;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import org.json.JSONObject; // Importação da biblioteca JSON [cite: 366]

public class Main {

    public static void main(String[] args) {
        // 1. Configurações iniciais [cite: 318, 319]
        String baseUrl = System.getenv("API_BASE_URL") != null 
            ? System.getenv("API_BASE_URL") 
            : "http://localhost:8080";

        // 2. Criando o HttpClient (ponto de entrada para comunicação) [cite: 324, 327]
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        try {
            // 3. Construindo a requisição para buscar o próximo item [cite: 331, 332, 333]
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/eventos/primeiro")) // Ajuste o endpoint conforme sua API
                    .timeout(Duration.ofSeconds(20))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            // 4. Enviando a requisição e lendo a resposta [cite: 346, 351, 352]
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // 5. Verificando o status da resposta [cite: 355, 358]
            if (response.statusCode() == 204 || response.statusCode() == 404) {
                System.out.println("Fila vazia. Aguardando próximo ciclo.");
                return;
            }

            if (response.statusCode() != 200) {
                System.err.println("Erro inesperado da API: " + response.statusCode());
                return;
            }

            // 6. Lendo e parseando o JSON da resposta [cite: 368, 369, 371]
            JSONObject evento = new JSONObject(response.body());
            int id = evento.getInt("id");
            
            // O payload no seu projeto centralizador é um JsonNode (objeto), não uma String [cite: 82, 173]
            JSONObject dados = evento.getJSONObject("payload");

            // 7. Lógica de processamento (Exemplo) [cite: 425, 429]
            boolean sucesso = processarItem(dados);

            // 8. Montando o corpo do PATCH para atualizar o status [cite: 377, 379, 383, 385]
            JSONObject resultado = new JSONObject();
            if (sucesso) {
                resultado.put("status", "CONCLUIDO");
                resultado.put("resultado", "Processado com sucesso");
            } else {
                resultado.put("status", "FALHOU");
                resultado.put("resultado", "Erro no processamento");
            }

            // 9. Enviando o PATCH com o resultado [cite: 387, 388, 391, 392]
            HttpRequest patchRequest = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/eventos/" + id + "/resultado"))
                    .timeout(Duration.ofSeconds(20))
                    .header("Content-Type", "application/json")
                    .method("PATCH", HttpRequest.BodyPublishers.ofString(resultado.toString()))
                    .build();

            HttpResponse<String> patchResponse = client.send(patchRequest, HttpResponse.BodyHandlers.ofString());
            System.out.println("Status da atualização (PATCH): " + patchResponse.statusCode());

        } catch (IOException e) {
            System.err.println("Erro de comunicação: " + e.getMessage()); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Execução interrompida: " + e.getMessage()); 
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage()); 
        }
    }

    // Método auxiliar para simular o processamento [cite: 425, 429]
    private static boolean processarItem(JSONObject dados) {
        try {
            System.out.println("Processando dados: " + dados.toString());
            // Coloque sua regra de negócio aqui
            return true; 
        } catch (Exception e) {
            return false;
        }
    }
}
