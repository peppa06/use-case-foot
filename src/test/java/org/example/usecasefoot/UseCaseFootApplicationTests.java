package org.example.usecasefoot;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertTrue;


@ActiveProfiles("test")
@SpringBootTest
class UseCaseFootApplicationTests {

    @Test
    void contextLoads() {
        assertTrue(true, "Ce test devrait toujours réussir");
    }

}
