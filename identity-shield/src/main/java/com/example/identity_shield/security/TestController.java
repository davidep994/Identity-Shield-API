package com.example.identity_shield.security;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/hello")
    @PreAuthorize("hasRole('ADMIN')")
    public String hello(@AuthenticationPrincipal Jwt jwt) {
        // Extraemos datos del token
        String username = jwt.getClaimAsString("preferred_username");
        String email = jwt.getClaimAsString("email");
        String nombre = jwt.getClaimAsString("name");

        return String.format(
                "¡Hola %s! 👋%n" +
                        "Tu usuario en Keycloak es: %s%n" +
                        "Tu email registrado es: %s%n" +
                        "ID de Usuario (sub): %s%n" +
                        "Identity Shield te ha validado correctamente. 🛡️✨",
                nombre, username, email, jwt.getSubject()
        );
    }

    @GetMapping("/admin/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> adminDashboard(@AuthenticationPrincipal Jwt jwt) {
        Map<String, Object> details = new HashMap<>();

        details.put("mensaje", "Bienvenido al Panel de Control de Identity Shield");
        details.put("usuario_id", jwt.getSubject());

        details.put("roles_realm", jwt.getClaim("realm_access"));

        details.put("algoritmo_firma", jwt.getHeaders().get("alg"));

        details.put("expira_en", jwt.getExpiresAt());
        details.put("emitido_el", jwt.getIssuedAt());

        return details;
    }
}
