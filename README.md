# 🛡️ Identity Shield API
![Identity Shield Logo](assets/escudo.png)

Identity Shield es una implementación de microservicio seguro utilizando el ecosistema de Spring Boot 3 y Keycloak. Este proyecto demuestra cómo gestionar identidades de forma descentralizada y aplicar seguridad granular basada en roles (RBAC).

---

## 🚀 Características Principales

- Autenticación OIDC: Integración total con Keycloak para manejo de usuarios.
- Seguridad JWT: Validación de firmas criptográficas RS256.
- Control de Acceso (RBAC): Restricción de endpoints según roles de usuario (ADMIN, USER).
- Documentación de Seguridad: Flujo de validación de tokens probado y verificado.

---

## 🏗️ Arquitectura de Seguridad

El flujo de autenticación sigue el estándar de OAuth2 Resource Server:

1. El cliente solicita un token a Keycloak.
2. Keycloak valida las credenciales y emite un JWT firmado.
3. El cliente envía el JWT en la cabecera Authorization: Bearer.
4. La API (Spring Boot) valida la firma con la clave pública y verifica los roles.

---

### 🐳 Levantar el Entorno con Docker

Para iniciar el servidor de identidad Keycloak rápidamente, utiliza el archivo Docker Compose incluido:

1. **Iniciar el contenedor:**
   ```bash
   docker-compose up -d

2. Acceder al panel de Keycloak:

    - URL: http://localhost:8180

    - Usuario: admin

    - Password: admin

3. Configuración del Realm: 
   - Asegúrate de importar el archivo de configuración CloudShield-realm.json o configurar el Realm CloudShield manualmente con el cliente cloud-shield-api.

---

### 🛠️ Configuración Rápida

Requisitos

- Java 17+
- Keycloak (Docker o Local) en puerto 8180
- Realm: CloudShield

Propiedades del Servidor (application.properties)
```
Properties

spring.security.oauth2.resourceserver.jwt.issuer-uri=http://127.0.0.1:8180/realms/CloudShield
spring.security.oauth2.resourceserver.jwt.jwk-set-uri=http://127.0.0.1:8180/realms/CloudShield/protocol/openid-connect/certs
```

---

### 🚦 Endpoints de la API

| Método | Endpoint | Acceso | Descripción |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/test/hello` | 🟢 Cualquier Token Válido | Saludo con datos del perfil del usuario (nombre, email e ID). |
| `GET` | `/api/test/admin/dashboard` | 🔴 Solo `ROLE_ADMIN` | Panel con metadata técnica del JWT (algoritmo, expiración y roles). |

---

### 🧪 Pruebas de Seguridad (CURL)

Obtener Token de Acceso

```
PowerShell

curl.exe -X POST "http://127.0.0.1:8180/realms/CloudShield/protocol/openid-connect/token" `
-H "Content-Type: application/x-www-form-urlencoded" `
-d "grant_type=password" -d "client_id=cloud-shield-api" `
-d "client_secret=TU_SECRET" -d "username=tester" -d "password=1234"
```

Probar Acceso Protegido

```
PowerShell

curl.exe -H "Authorization: Bearer TU_TOKEN" http://127.0.0.1:9001/api/test/admin/dashboard
```

---

### 📝 Notas de Desarrollo

- Desafío Superado: Se resolvió el conflicto de Invalid Signature asegurando la consistencia entre la IP del Issuer (127.0.0.1) y el Resource Server.
- Validación: Se probó exitosamente el error 403 Forbidden al intentar acceder sin privilegios suficientes.

---

Desarrollado con ❤️ por Davide. 🛡️✨