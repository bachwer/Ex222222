package org.example.ex2;

import org.example.ex2.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class SecurityAspectIntegrationTest {

    @Autowired
    private ProductService productService;

    @Test
    void addMethod_shouldBeBlockedByAspect() {
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> productService.addProduct("Laptop"));

        org.junit.jupiter.api.Assertions.assertTrue(ex.getMessage().contains("TRUY CẬP BỊ TỪ CHỐI"));
    }

    @Test
    void nonAddMethod_shouldNotBeBlockedByAspect() {
        assertDoesNotThrow(() -> productService.getProduct("Laptop"));
    }
}

