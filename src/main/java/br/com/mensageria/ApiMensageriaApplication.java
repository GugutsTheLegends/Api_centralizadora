package br.com.mensageria;



import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
/**
* Ponto de entrada: sobe o contexto Spring (web, JPA, etc.).
* O "scan" de componentes começa neste pacote e subpacotes.
*/
@SpringBootApplication
public class ApiMensageriaApplication {
public static void main(String[] args) {
SpringApplication.run(ApiMensageriaApplication.class, args);
}
}