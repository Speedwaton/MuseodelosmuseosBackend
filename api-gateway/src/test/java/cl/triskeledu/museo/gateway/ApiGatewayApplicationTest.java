package cl.triskeledu.museo.gateway;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.gateway.route.Route;
import org.springframework.cloud.gateway.route.RouteLocator;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

// Comprueba que el Gateway carga las 3 rutas hacia los microservicios (sin conectarse a Eureka).
@SpringBootTest(properties = "eureka.client.enabled=false")
class ApiGatewayApplicationTest {

    @Autowired
    RouteLocator rutas;

    @Test
    void cargaLasRutasDeLosTresMicroservicios() {
        List<Route> lista = rutas.getRoutes().collectList().block();
        assertThat(lista).extracting(Route::getId).containsExactlyInAnyOrder("ms-usuarios", "ms-museos", "ms-tienda");
        assertThat(lista).extracting(r -> r.getUri().toString())
                .containsExactlyInAnyOrder("lb://ms-usuarios", "lb://ms-museos", "lb://ms-tienda");
    }
}
