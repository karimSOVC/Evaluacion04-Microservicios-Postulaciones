# Evaluación 04: Sistema de gestión de postulaciones

Una empresa publica vacantes y recibe postulaciones. El sistema está dividido en **3 microservicios** con Spring Boot, cada uno con su propio puerto y su propia base de datos MySQL. Se integran con **Eureka Server** (registro y descubrimiento), un **API Gateway** (punto de entrada único), **OpenFeign** (comunicación entre servicios) y **Resilience4j** (Circuit Breaker con Fallback).

## Arquitectura

| Proyecto | Función | Puerto | Base de datos |
|---|---|---|---|
| `eureka-server` | Registro y descubrimiento de servicios | 8761 | — |
| `api-gateway` | Punto de entrada único, rutas `lb://` por nombre en Eureka | 8080 | — |
| `empresa-service` | CRUD de empresas | 8081 (prod 9091) | `bd_empresa` |
| `vacante-service` | CRUD de vacantes (guarda el `idEmpresa`) | 8082 (prod 9092) | `bd_vacante` |
| `postulacion-service` | CRUD de postulaciones (guarda el `idVacante`); consulta la vacante con OpenFeign | 8083 (prod 9093) | `bd_postulacion` |

```
Postman ──> api-gateway (8080) ──> empresa-service (8081)
                 │             ├─> vacante-service (8082)
                 │             └─> postulacion-service (8083) ──OpenFeign──> vacante-service
                 └── todos se registran en eureka-server (8761)
```

## Requisitos
- Java 25
- Maven
- MySQL (XAMPP) en `localhost:3306`, usuario `root` sin contraseña
- IntelliJ IDEA y Postman

Versiones: Spring Boot 4.1.0 y Spring Cloud 2025.1.5.

## Instalación y ejecución
1. Encender MySQL en el panel de XAMPP.
2. Ejecutar `bd_postulaciones.sql` en SQLyog. Crea `bd_empresa`, `bd_vacante` y `bd_postulacion` con sus tablas y datos de prueba.
3. Abrir la carpeta `Evaluacion04-Microservicios-Postulaciones` en IntelliJ (el `pom.xml` raíz agrupa los 5 proyectos).
4. Ejecutar las clases principales **en este orden**:
   1. `EurekaServerApplication`
   2. `EmpresaServiceApplication`
   3. `VacanteServiceApplication`
   4. `PostulacionServiceApplication`
   5. `ApiGatewayApplication`
5. Abrir `http://localhost:8761` y verificar que aparezcan los 4 servicios en estado **UP**.
6. Importar en Postman la colección `Evaluacion04-Postulaciones.postman_collection.json`. Todas las solicitudes usan el puerto del Gateway (8080).

## Rutas del API Gateway (`http://localhost:8080`)

| Ruta | Servicio destino |
|---|---|
| `/api/empresas/**` | `lb://empresa-service` |
| `/api/vacantes/**` | `lb://vacante-service` |
| `/api/postulaciones/**` | `lb://postulacion-service` |

Cada servicio tiene los endpoints `GET`, `GET /{id}`, `POST`, `PUT /{id}` y `DELETE /{id}`.

## OpenFeign
En `postulacion-service`:
- `client/VacanteClient`: `@FeignClient(name = "vacante-service")` llama a `GET /api/vacantes/{id}` usando el nombre registrado en Eureka.
- `GET /api/postulaciones/{id}` devuelve la postulación con los datos de su vacante.
- Al registrar una postulación se verifica que la vacante exista; si no existe responde `404`.

## Resilience4j (Circuit Breaker)
En `postulacion-service`:
- `services/VacanteCircuitService`: `@CircuitBreaker(name = "vacanteService", fallbackMethod = "vacanteFallback")`.
- Si `vacante-service` no responde, el Fallback devuelve la vacante con el título **"Vacante temporal no disponible"** y la consulta sigue respondiendo `200`.
- Configuración en `application.yml`: `slidingWindowSize: 5`, `minimumNumberOfCalls: 3`, `failureRateThreshold: 50`, `waitDurationInOpenState: 10s`.

Prueba: detener `vacante-service` en IntelliJ y ejecutar `GET http://localhost:8080/api/postulaciones/1`.

## Validaciones y respuestas de error
| Caso | Respuesta |
|---|---|
| Empresa con RUC de menos de 11 dígitos, razón social vacía o correo inválido | `400` con el mensaje de cada campo |
| Vacante sin fecha de cierre | `400` `{"fechaCierre": "La fecha de cierre es obligatoria"}` |
| Postulación con una vacante que no existe | `404` `{"codigo": "404", "mensaje": "Vacante no encontrada con id: 999"}` |
| ID que no existe | `404` |

## Perfiles dev y prod
`application.yml` activa el perfil (`spring.profiles.active: dev`). Para producción se cambia a `prod`.

| Valor | dev | prod |
|---|---|---|
| Puerto | 8081 / 8082 / 8083 | 9091 / 9092 / 9093 |
| Servidor MySQL | `localhost` | MySQL de Railway (variables `DB_URL`, `DB_USER`, `DB_PASSWORD`) |
| `ddl-auto` | `update` | `update` (en Railway crea las tablas al arrancar) |
| `show-sql` | `true` | `false` |
