package org.example.ex2;

import org.example.ex2.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@SpringBootTest(properties = "app.security.current-role=ADMIN")
class SecurityAspectAdminIntegrationTest {

    @Autowired
    private ProductService productService;

    @Test
    void addMethod_shouldBeAllowedForAdmin() {
        assertDoesNotThrow(() -> productService.addProduct("Laptop"));
    }
}

