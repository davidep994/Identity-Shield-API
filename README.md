# Identity Shield API

A Spring Boot OAuth2 resource server demonstrating Keycloak integration, RS256 JWT validation and role-based access control.

> Status: legacy learning project. The concepts are now covered more deeply by Helvetia, RechnungPilot and CloudShield Market, so this repository is kept as a focused security reference.

## Features

- OAuth2/OpenID Connect integration with Keycloak
- RS256 JWT signature validation
- Role-based access control for `USER` and `ADMIN`
- Protected profile and admin endpoints
- Docker Compose for the local identity provider

## Flow

1. The client requests a token from Keycloak.
2. Keycloak authenticates the user and issues a signed JWT.
3. The client sends the token in the `Authorization: Bearer` header.
4. Spring Security validates the signature, issuer and roles before the controller runs.

## Local Setup

Start Keycloak:

```powershell
docker compose up -d
```

Configure a local realm and client in Keycloak, then set the issuer and JWK set URI in `application.properties`:

```properties
spring.security.oauth2.resourceserver.jwt.issuer-uri=http://127.0.0.1:8180/realms/<your-realm>
spring.security.oauth2.resourceserver.jwt.jwk-set-uri=http://127.0.0.1:8180/realms/<your-realm>/protocol/openid-connect/certs
```

Keep client secrets and user passwords in environment variables or a secret manager. Never commit them to Git or paste them into documentation.

## Endpoints

| Method | Endpoint | Access | Description |
|---|---|---|---|
| `GET` | `/api/test/hello` | Any valid token | Returns profile data from the JWT |
| `GET` | `/api/test/admin/dashboard` | `ROLE_ADMIN` | Returns technical JWT metadata |

## Author

Davide Pinna — Java and Spring Boot developer in Zürich.
