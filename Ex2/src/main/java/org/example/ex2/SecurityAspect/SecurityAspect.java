package org.example.ex2.SecurityAspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    private final String currentUserRole;

    public SecurityAspect(@Value("${app.security.current-role:VIP}") String currentUserRole) {
        this.currentUserRole = currentUserRole;
    }

    @Before("execution(* org.example.ex2.service.ProductService.add*(..))")
    public void verifyUser() {
        if (!"ADMIN".equals(currentUserRole)) {
            throw new RuntimeException("!! TRUY CẬP BỊ TỪ CHỐI !! User không có quyền.");
        }
    }
}