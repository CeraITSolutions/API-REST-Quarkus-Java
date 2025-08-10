# Autenticación JWT en APIWEB

## Descripción
Este proyecto implementa autenticación JWT (JSON Web Tokens) usando Quarkus Security y SmallRye JWT.

## Endpoints de Autenticación

### 1. Registro de Usuario
```http
POST /auth/register?password=tuPassword
Content-Type: application/json

{
  "login": "usuario@ejemplo.com",
  "nombre": "Juan",
  "primerApellido": "Pérez",
  "segundoApellido": "García"
}
```

**Respuesta exitosa (201):**
```json
{
  "token": "eyJhbGciOiJSUzI1NiJ9...",
  "refreshToken": "eyJhbGciOiJSUzI1NiJ9...",
  "usuario": {
    "id": 1,
    "login": "usuario@ejemplo.com",
    "nombre": "Juan",
    "primerApellido": "Pérez",
    "segundoApellido": "García"
  }
}
```

### 2. Login
```http
POST /auth/login
Content-Type: application/json

{
  "login": "usuario@ejemplo.com",
  "password": "tuPassword"
}
```

**Respuesta exitosa (200):**
```json
{
  "token": "eyJhbGciOiJSUzI1NiJ9...",
  "refreshToken": "eyJhbGciOiJSUzI1NiJ9...",
  "usuario": {
    "id": 1,
    "login": "usuario@ejemplo.com",
    "nombre": "Juan",
    "primerApellido": "Pérez",
    "segundoApellido": "García"
  }
}
```

## Endpoints Protegidos

Todos los endpoints de la API requieren autenticación JWT, excepto:
- `/auth/login` - Login
- `/auth/register` - Registro
- `/auth/health` - Estado del servicio
- `/public/*` - Endpoints públicos

### Cómo usar el Token

1. **Obtener el token** mediante login o registro
2. **Incluir el token** en el header Authorization:
```http
Authorization: Bearer eyJhbGciOiJSUzI1NiJ9...
```

### Ejemplo de uso con cURL

```bash
# 1. Login
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"login":"usuario@ejemplo.com","password":"tuPassword"}'

# 2. Usar el token para acceder a endpoints protegidos
curl -X GET http://localhost:8080/usuarios \
  -H "Authorization: Bearer eyJhbGciOiJSUzI1NiJ9..."
```

## Endpoints Disponibles

### Usuarios (Protegidos)
- `GET /usuarios` - Listar todos los usuarios
- `GET /usuarios/{id}` - Buscar usuario por ID
- `POST /usuarios` - Crear usuario
- `PUT /usuarios/{id}` - Actualizar usuario
- `DELETE /usuarios/{id}` - Eliminar usuario

### Contactos (Protegidos)
- `GET /contactos` - Listar todos los contactos
- `GET /contactos/{id}` - Buscar contacto por ID
- `GET /contactos/usuario/{idUsuario}` - Listar contactos por usuario
- `GET /contactos/buscar/nombre/{nombre}` - Buscar por nombre
- `GET /contactos/buscar/apellidos?primerApellido=X&segundoApellido=Y` - Buscar por apellidos
- `GET /contactos/buscar/apodo/{apodo}` - Buscar por apodo
- `POST /contactos` - Crear contacto
- `PUT /contactos/{id}` - Actualizar contacto
- `DELETE /contactos/{id}` - Eliminar contacto

### Medios de Contacto (Protegidos)
- `GET /medios-contacto` - Listar todos los medios
- `GET /medios-contacto/{id}` - Buscar medio por ID
- `GET /medios-contacto/contacto/{idContacto}` - Listar por contacto
- `GET /medios-contacto/tipo/{idTipo}` - Listar por tipo
- `GET /medios-contacto/buscar/valor/{valor}` - Buscar por valor
- `GET /medios-contacto/buscar/contacto-tipo?idContacto=X&idTipo=Y` - Buscar por contacto y tipo
- `POST /medios-contacto` - Crear medio de contacto
- `PUT /medios-contacto/{id}` - Actualizar medio de contacto
- `DELETE /medios-contacto/{id}` - Eliminar medio de contacto

### Tipos de Medio de Contacto (Protegidos)
- `GET /tipos-medio-contacto` - Listar todos los tipos
- `GET /tipos-medio-contacto/{id}` - Buscar tipo por ID
- `GET /tipos-medio-contacto/nombre/{nombre}` - Buscar por nombre exacto
- `GET /tipos-medio-contacto/buscar/nombre/{nombre}` - Buscar por nombre (parcial)
- `GET /tipos-medio-contacto/buscar/descripcion/{descripcion}` - Buscar por descripción
- `POST /tipos-medio-contacto` - Crear tipo de medio
- `PUT /tipos-medio-contacto/{id}` - Actualizar tipo de medio
- `DELETE /tipos-medio-contacto/{id}` - Eliminar tipo de medio

### Endpoints Públicos
- `GET /public/health` - Estado de la API
- `GET /public/info` - Información de la API

## Configuración

La configuración JWT se encuentra en `src/main/resources/application.properties`:

```properties
# Configuración JWT
mp.jwt.verify.publickey.algorithm=RS256
mp.jwt.verify.issuer=https://apiweb.com
quarkus.smallrye-jwt.enabled=true
quarkus.smallrye-jwt.sign.enabled=true
```

## Seguridad

- Los tokens JWT expiran en 24 horas
- Los refresh tokens expiran en 7 días
- Las contraseñas se almacenan en texto plano (en producción usar BCrypt)
- Todos los endpoints están protegidos con `@RolesAllowed("user")`

