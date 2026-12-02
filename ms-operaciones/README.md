# ms-operaciones

Microservicio de usuarios, alertas y acciones correctivas del proyecto
App Cloro. Puerto por defecto **8082** (configurable con `SERVER_PORT`).

Estado: implementado y probado con **14 pruebas automáticas**
(JUnit 5 + MockMvc).

## Funcionalidades

- Login simple con correo y contraseña (sin JWT).
- Usuarios semilla con roles `OPERARIO`, `SUPERVISOR` y `JEFATURA`.
- Alertas: listar, filtrar por granja/estado, crear, obtener y resolver.
- Acciones correctivas: crear, listar, actualizar, eliminar y validar
  por supervisor.
- Validaciones de entrada, errores JSON uniformes y CORS para pruebas
  locales.
- Base de datos H2 en archivo, independiente de `ms-mediciones`.

## Requisitos

- JDK 21
- Maven Wrapper incluido (`mvnw` / `mvnw.cmd`)

## Ejecutar

```powershell
cd Backend/ms-operaciones
.\mvnw.cmd spring-boot:run
```

En Linux/macOS:

```bash
cd Backend/ms-operaciones
./mvnw spring-boot:run
```

Probar:

```text
http://localhost:8082/api/health
http://localhost:8082/api/usuarios
http://localhost:8082/api/alertas
http://localhost:8082/api/acciones
```

Consola H2:

```text
http://localhost:8082/h2-console
JDBC URL: jdbc:h2:file:./data/operaciones
Usuario: sa
Contraseña: (vacía)
```

## Usuarios semilla

| Rol | Correo | Contraseña | Granja asignada |
|---|---|---|---|
| OPERARIO | `operario@appcloro.cl` | `123456` | Granja Melipilla |
| SUPERVISOR | `supervisor@appcloro.cl` | `123456` | Granja Melipilla |
| OPERARIO | `javier@appcloro.cl` | `123456` | Granja Paine |
| JEFATURA | `jefatura@appcloro.cl` | `123456` | Todas las granjas |

Las contraseñas se guardan como hash SHA-256 (suficiente para la demo;
en producción se recomienda BCrypt + JWT + HTTPS).

## Endpoints

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/health` | Estado del servicio |
| POST | `/api/auth/login` | Login con correo y contraseña |
| GET | `/api/usuarios` | Lista de usuarios (sin contraseña) |
| GET | `/api/alertas?granja=Granja%20Melipilla&resuelta=false` | Lista de alertas |
| GET | `/api/alertas/{id}` | Una alerta |
| POST | `/api/alertas` | Crear alerta |
| PATCH | `/api/alertas/{id}/resolver` | Marcar alerta como resuelta |
| GET | `/api/acciones?puntoId=G1-P1&alertaId=ALT-1` | Lista de acciones |
| GET | `/api/acciones/{id}` | Una acción |
| POST | `/api/acciones` | Crear acción correctiva |
| PUT | `/api/acciones/{id}` | Actualizar acción |
| DELETE | `/api/acciones/{id}` | Eliminar acción |
| PATCH | `/api/acciones/{id}/validar` | Validar por supervisor |

Los filtros `granja`, `resuelta`, `puntoId` y `alertaId` son opcionales.

### Login

```json
POST /api/auth/login
{
  "correo": "operario@appcloro.cl",
  "contrasena": "123456"
}
```

Respuesta:

```json
{
  "id": "USR-1",
  "nombre": "Carlos Operario",
  "correo": "operario@appcloro.cl",
  "rol": "OPERARIO",
  "granjaAsignada": "Granja Melipilla"
}
```

Credenciales incorrectas devuelven **401**; datos inválidos devuelven
**400**; recursos inexistentes devuelven **404**.

### Crear alerta

```json
POST /api/alertas
{
  "puntoId": "G1-P4",
  "granja": "Granja Melipilla",
  "galpon": "Galpón 4",
  "nivelPpm": 1.85,
  "tipoDesviacion": "CLORO_INSUFICIENTE",
  "nivelGravedad": "CRITICO",
  "fechaHora": "2026-12-02 19:00"
}
```

`tipoDesviacion`: `CLORO_INSUFICIENTE` o `CLORO_EXCESIVO`.
`nivelGravedad`: `ADVERTENCIA` o `CRITICO`.
Si `fechaHora` se omite, se usa la hora actual del servidor.

### Crear acción correctiva

```json
POST /api/acciones
{
  "alertaId": "ALT-1",
  "puntoId": "G1-P1",
  "descripcion": "Se reajustó la dosificación de cloro",
  "responsable": "Carlos Operario",
  "nuevoNivelPpm": 3.6,
  "fechaHora": "2026-12-02 19:05"
}
```

## Pruebas

```powershell
cd Backend/ms-operaciones
.\mvnw.cmd test
```

- `AuthControllerTest`: login correcto, credenciales inválidas y validación.
- `AlertaControllerTest`: listar, filtrar, crear, resolver y 404.
- `AccionCorrectivaControllerTest`: crear, listar, actualizar, validar y eliminar.
- `HealthControllerTest`: health 200 y ruta inexistente 404.

Las pruebas usan H2 en memoria (`src/test/resources/application.yml`), por lo
que no tocan la base de datos real.

## Integración con la app Android

- La app lee la URL desde `App/local.properties`:
  `API_HOST`, `API_OPS_PORT=8082`.
- En el emulador el host es `10.0.2.2`; en un celular físico, la IP LAN del PC.
- La app crea una alerta cuando una medición queda fuera del rango normal
  (3.00 a 5.00 ppm), tanto al registrar a mano como al sincronizar sensores.
- Al registrar una acción correctiva se resuelve la alerta asociada.
- El botón de validar acción solo se muestra a `SUPERVISOR` y `JEFATURA`.
- Si `ms-operaciones` no está disponible, la app sigue funcionando con Room
  como caché local.

## Base de datos

H2 en archivo:

- `ms-operaciones/data/operaciones.mv.db`

La carpeta `data/` está en `.gitignore`. Los usuarios y alertas semilla se
crean solo si las tablas están vacías. Para reiniciar los datos, detener el
servicio y borrar la carpeta `data/`.

## Notas para la defensa

- El microservicio no valida roles en el servidor: la restricción de las
  acciones por rol está en la app. Es una simplificación consciente del
  alcance de la evaluación.
- `ms-operaciones` y `ms-mediciones` no comparten base de datos; se comunican
  a través de la app.
