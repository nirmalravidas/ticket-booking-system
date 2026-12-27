package com.nirmalravidas.ticketbookingsystem.configserver;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ConfigServerApplicationTest {

    /**
     * A successful context startup verifies that the
     * Config Server application is correctly configured.
     */
    @Test
    void contextLoads(){
        // Spring Boot starts the application context before this test.
    }
}
