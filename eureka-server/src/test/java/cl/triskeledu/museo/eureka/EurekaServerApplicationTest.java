package cl.triskeledu.museo.eureka;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// Comprueba que el servidor Eureka arranca con su configuración.
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class EurekaServerApplicationTest {

    @Test
    void arranca() {
    }
}
