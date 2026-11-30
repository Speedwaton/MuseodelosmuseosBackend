package cl.triskeledu.museo.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// API Gateway (puerto 8080): una sola dirección para toda la API.
// Las rutas están en application.properties: según el camino (/api/usuarios, /api/museos...) reenvía al microservicio.
@SpringBootApplication
public class ApiGatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}
