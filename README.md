# Backend App Cloro

Microservicios Spring Boot para la aplicación móvil de monitoreo de cloro en granjas avícolas.

## Integrantes

- Benjamin (MisterT-1505): `ms-mediciones` + integración de la app + Open-Meteo + APK.
- Javier: `ms-operaciones` + integración de login/alertas/acciones + pruebas.

## Estado actual

| Módulo | Estado |
|---|---|
| `ms-mediciones` | Terminado y probado (10 pruebas automáticas) |
| `ms-operaciones` | Terminado y probado (14 pruebas automáticas) |
| App Android | Conectada a ambos microservicios y a Open-Meteo; Room queda como caché local |

## Estructura

```
Backend/
├── ms-mediciones/   -> puerto 6767 (Benjamin)
│   ├── granjas
│   ├── puntos de medición
│   └── mediciones de cloro
├── ms-operaciones/  -> puerto 8082 (Javier)
│   ├── usuarios / login
│   ├── alertas
│   └── acciones correctivas
└── README.md
```

Cada microservicio tiene su propia base de datos H2 en archivo y no comparte
tablas con el otro.

## Requisitos

- JDK 21
- Maven Wrapper incluido (`mvnw` / `mvnw.cmd`)
- No se necesita instalar Maven ni MySQL.

## Abrir en IntelliJ IDEA

El `pom.xml` de la raíz (`Backend/pom.xml`) es un **agregador Maven**: no tiene
código, solo sirve para que el IDE importe los módulos y sus dependencias.

1. `File > Open` y seleccionar `Backend/pom.xml` → **Open as Project**.
   Si el proyecto ya está abierto: clic derecho en `pom.xml` →
   **Add as Maven Project**.
2. `Settings > Build, Execution, Deployment > Build Tools > Maven`:
   - Maven home: **Use Maven wrapper** (o el Maven incluido en el IDE).
   - JDK for importer: **21**.
3. `File > Project Structure > Project`: SDK **21** y language level **21**.
4. En la ventana **Maven**, pulsar **Reload All Maven Projects**.
5. Esperar a que termine "Resolving dependencies" y ejecutar
   `MsMedicionesApplication` (6767) y/o `MsOperacionesApplication` (8082).

Si el wrapper falla, revisar
`ms-mediciones/.mvn/wrapper/maven-wrapper.properties` (Maven 3.9.9) y borrar
`C:\Users\<usuario>\.m2\wrapper\dists\` si quedó una descarga corrupta.

## Puerto

`application.yml` usa `server.port: ${SERVER_PORT:6767}`. El valor por defecto
es **6767**; para usar otro puerto sin editar el archivo, define la variable
`SERVER_PORT` en la configuración de ejecución de IntelliJ.

`ms-operaciones` usa el mismo esquema: `server.port: ${SERVER_PORT:8082}`,
con **8082** por defecto.

La app lee el puerto desde `App/local.properties` (`API_MED_PORT`), así que si
cambias el puerto del backend también debes cambiarlo ahí.

## Ejecutar ms-mediciones

```bash
cd ms-mediciones
./mvnw spring-boot:run
```

En Windows:

```powershell
cd ms-mediciones
.\mvnw.cmd spring-boot:run
```

Probar:

```text
http://localhost:6767/api/health
http://localhost:6767/api/granjas
http://localhost:6767/api/puntos
http://localhost:6767/api/mediciones
```

Consola H2:

```text
http://localhost:6767/h2-console
JDBC URL: jdbc:h2:file:./data/mediciones
Usuario: sa
Contraseña: (vacía)
```

## Pruebas de ms-mediciones

```powershell
cd ms-mediciones
.\mvnw.cmd test
```

Incluye:

- `CloroCalculatorTest`: reglas de Normal / Advertencia / Crítico.
- `MsMedicionesApplicationTests`: carga del contexto Spring.
- `MedicionApiIntegrationTest`: catálogo, últimas por punto, simulación,
  creación de medición y error 404.

## Ejecutar ms-operaciones

```powershell
cd ms-operaciones
.\mvnw.cmd spring-boot:run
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

Credenciales semilla (contraseña `123456`):

| Rol | Correo |
|---|---|
| OPERARIO | `operario@appcloro.cl` |
| SUPERVISOR | `supervisor@appcloro.cl` |
| OPERARIO | `javier@appcloro.cl` |
| JEFATURA | `jefatura@appcloro.cl` |

El detalle de endpoints, ejemplos y notas está en
[`ms-operaciones/README.md`](ms-operaciones/README.md).

## Pruebas de ms-operaciones

```powershell
cd ms-operaciones
.\mvnw.cmd test
```

Incluye 14 pruebas con JUnit 5 + MockMvc:

- `AuthControllerTest`: login correcto, credenciales inválidas y validación.
- `AlertaControllerTest`: listar, filtrar, crear, resolver y 404.
- `AccionCorrectivaControllerTest`: crear, listar, actualizar, validar y eliminar.
- `HealthControllerTest`: health 200 y ruta inexistente 404.

Las pruebas usan H2 en memoria y no modifican `data/`.

## Cobertura de pruebas (JaCoCo)

Ambos microservicios tienen `jacoco-maven-plugin` en su `pom.xml`. El reporte
se genera automáticamente al correr `test` (o `verify`):

```powershell
cd ms-mediciones
.\mvnw.cmd clean test
start target\site\jacoco\index.html

cd ..\ms-operaciones
.\mvnw.cmd clean test
start target\site\jacoco\index.html
```

Cobertura medida el 2026-12-04 con JaCoCo 0.8.16:

| Servicio | Instrucciones | Ramas | Líneas | Pruebas |
|---|---:|---:|---:|---:|
| `ms-mediciones` | 69,4 % | 61,7 % | 66,8 % | 10 |
| `ms-operaciones` | 79,4 % | 44,6 % | 81,9 % | 14 |

`CloroCalculator` (regla de negocio del cloro) tiene **100 %** de líneas, al
igual que `AuthService` y `AccionCorrectivaController` en operaciones. Lo no
cubierto corresponde a caminos de error y operaciones CRUD secundarias.

![Reporte JaCoCo de ms-mediciones](docs/jacoco/ms-mediciones.jpg)

![Reporte JaCoCo de ms-operaciones](docs/jacoco/ms-operaciones.jpg)

## Endpoints de ms-mediciones

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/granjas` | Lista las granjas |
| GET | `/api/granjas/{granjaId}/puntos` | Puntos de una granja (acepta ID o nombre) |
| GET | `/api/puntos?granja=G1` | Lista de puntos (filtro opcional, acepta ID o nombre) |
| GET | `/api/puntos/{puntoId}` | Detalle de un punto |
| GET | `/api/mediciones?granja=G1&puntoId=G1-P1` | Historial con filtros (acepta ID o nombre) |
| GET | `/api/mediciones/ultimas?granja=G1` | Última medición por punto (acepta ID o nombre) |
| GET | `/api/mediciones/punto/{puntoId}` | Historial de un punto |
| GET | `/api/mediciones/{id}` | Una medición |
| POST | `/api/mediciones` | Crear medición |
| PUT | `/api/mediciones/{id}` | Actualizar medición |
| DELETE | `/api/mediciones/{id}` | Eliminar medición |
| POST | `/api/mediciones/simular?granja=G1` | Simular lectura de sensores (acepta ID o nombre) |
| GET | `/api/health` | Estado del servicio |

### Detalles importantes

- El parámetro `granja` acepta el ID (`G1`) o el nombre (`Granja Melipilla`),
  porque la app trabaja con nombres y las pruebas con IDs.
- En `POST /api/mediciones` el backend toma la granja y el galpón desde el
  punto (`puntoId`), calcula el `estado` y actualiza el punto. Los campos
  `granja` y `galpon` del body son opcionales.
- Si `fechaHora` viene vacía se usa la hora actual del servidor.
- Los errores se devuelven como JSON con `timestamp`, `status`, `error` y
  `message`.

### Ejemplo de creación

```json
POST /api/mediciones
{
  "puntoId": "G1-P1",
  "nivelCloroPpm": 3.75,
  "fechaHora": "2026-11-26T10:15:00"
}
```

La respuesta incluye el `id`, el `estado` calculado y la fecha en ISO-8601:

```json
{
  "id": 13,
  "puntoId": "G1-P1",
  "granja": "Granja Melipilla",
  "galpon": "Galpón 1",
  "nivelCloroPpm": 3.75,
  "estado": "Normal",
  "fechaHora": "2026-11-26T10:15:00"
}
```

## Regla de estados

- Normal: 3.00 a 5.00 ppm
- Advertencia: 2.00 a <3.00 ppm y >5.00 a 6.00 ppm
- Crítico: <2.00 ppm o >6.00 ppm

## Datos semilla

- Granja Melipilla (G1), 4 galpones
- Granja Paine (G2), 4 galpones
- Granja Talagante (G3), 4 galpones

Total: 12 puntos de medición, cada uno con su primera medición.

`ms-operaciones` agrega 4 usuarios (operario, supervisor, dos operarios) y
3 alertas de ejemplo asociadas a puntos de Melipilla y Paine.

## Base de datos

H2 en archivo, una base por microservicio:

- `ms-mediciones/data/mediciones.mv.db`
- `ms-operaciones/data/operaciones.mv.db`

Las carpetas `data/` están en `.gitignore`; se crean solas al iniciar cada
microservicio. Si se necesita reiniciar los datos, detener el servicio y
borrar la carpeta `data/` correspondiente.

## Notas

- `AUTO_SERVER=TRUE` permite abrir la consola H2 mientras el servicio está
  corriendo.
- Para producción se recomienda cambiar H2 por MySQL/PostgreSQL y usar HTTPS.
- La app usa HTTP local (`usesCleartextTraffic`) solo para pruebas; el
  release final debería apuntar a HTTPS.
