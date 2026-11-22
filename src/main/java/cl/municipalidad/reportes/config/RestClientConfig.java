package cl.municipalidad.reportes.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    private static final String GATEWAY_SECRET = "ClaveUltraSecretaEInviolableParaLaMunicipalidad2026!";

    @Bean(name = "restClientPagos")
    public RestClient restClientPagos(@Value("${REPORTES_PAGOS_BASE_URL:http://localhost:8088}") String baseUrl) {
        return RestClient.builder()
                .baseUrl(baseUrl)
                .requestInterceptor(new JwtInterceptor())
                .defaultHeader("Content-Type", "application/json")
                .defaultHeader("X-Gateway-Secret", GATEWAY_SECRET)
                .build();
    }

    @Bean(name = "restClientReservas")
    public RestClient restClientReservas(@Value("${REPORTES_RESERVAS_BASE_URL:http://localhost:8084}") String baseUrl) {
        return RestClient.builder()
                .baseUrl(baseUrl)
                .requestInterceptor(new JwtInterceptor())
                .defaultHeader("Content-Type", "application/json")
                .defaultHeader("X-Gateway-Secret", GATEWAY_SECRET)
                .build();
    }
}
