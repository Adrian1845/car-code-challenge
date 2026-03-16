# Car Availability Search Challenge

Code Challenge, desarrollado con **Java 25** y **Spring Boot 4**, implementando **Arquitectura Hexagonal** y procesamiento asíncrono con **Kafka**.

---

## Cómo ejecutar la aplicación (Docker-first)
El proyecto está diseñado para compilarse y ejecutarse íntegramente dentro de Docker, cumpliendo con el requisito de no necesitar herramientas locales.

```bash
# Levantar la infraestructura (PostgreSQL, Kafka) y compilar/ejecutar el servicio
docker-compose up --build
```
---

## Acceso a la API
Swagger UI (Documentación): http://localhost:8080/swagger-ui.html
Base de Datos: PostgreSQL (Puerto 5432)
Broker: Kafka (Puerto 9092)
---

## Especificación de Endpoints
1. Registrar Búsqueda

POST /search
Registra los criterios de búsqueda, genera un ID único y publica el evento en Kafka.

Request Body:
```json
{
  "carId": "1234aBc",
  "checkIn": "29/12/2023",
  "checkOut": "31/12/2023",
  "ages": [30, 29, 1, 3]
}
```
Response (200 OK):
```json
{
  "searchId": "d4f90616-6c30-4662-8bc2-3224d7cee9cb"
}
```

2. Obtener Contador de Búsquedas


GET /count?searchId=d4f90616-6c30-4662-8bc2-3224d7cee9cb
Devuelve el detalle de la búsqueda y el conteo de peticiones idénticas (mismo carId, fechas y edades en el mismo orden).

Response (200 OK):
```json
{
  "searchId": "d4f90616-6c30-4662-8bc2-3224d7cee9cb", 
  "search": {
    "carId": "1234aBc", 
    "checkIn": "29/12/2023", 
    "checkOut": "31/12/2023", 
    "ages": [30, 29, 1, 3]
    }, 
  "count": 100
}
```
---

## Arquitectura y Diseño

Se ha implementado una Arquitectura Hexagonal (Ports & Adapters) para garantizar que el núcleo de negocio sea independiente de la infraestructura:

    Domain: Contiene los modelos de negocio y reglas de validación. Implementado con Java Records para garantizar la inmutabilidad profunda.

    Application (Ports): Define las interfaces de entrada (Use Cases) y salida (Repositories/Events).

    Infrastructure (Adapters): * Input REST: Controlador con validación de esquemas y documentación OpenAPI.
    
        Input Messaging: Consumidor de Kafka que procesa y persiste las búsquedas.
    
        Output Persistence: Repositorio en PostgreSQL con optimización de queries nativas.
    
        Output Messaging: Productor de Kafka para eventos de disponibilidad.
---

## Decisiones Técnicas Destacadas

    Inmutabilidad y Thread-Safety: Se utilizan records en todas las capas. En las colecciones (como la lista de edades), se realizan copias defensivas (List.copyOf) en los constructores para evitar mutaciones accidentales.

    Lógica de Conteo (PostgreSQL): Para cumplir con que el orden de las edades influye, se utiliza una comparación de arrays en PostgreSQL, validando el grupo familiar exacto.

    Seguridad (Anti-SQL Injection): Todas las consultas están parametrizadas mediante Spring Data JPA. No se realiza concatenación manual de strings en las queries.

    Validación de Datos: Triple validación:

        Sintáctica: Jackson para formatos de fecha (dd/MM/yyyy).

        Declarativa: Bean Validation (@NotBlank, @NotEmpty).

        Negocio: Validación en constructor (ej: checkIn debe ser anterior a checkOut).

    Clean Code: Ausencia total de Lombok. Se han aplicado principios SOLID y ALID.

    Sin capa de "Application" extra: Para un challenge de este tamaño, no he querido meter más carpetas que no aportan valor al código. He unido la orquestación directamente con los casos de uso del dominio, así el código es más directo, hay menos clases vacías y es más fácil de seguir. Se conoce como "hexagonal simple".

    Independencia: Si el día de mañana queremos cambiar Kafka por RabbitMQ o Postgres por MongoDB, solo hay que tocar la carpeta de infrastructure. El resto del código no se entera.
---

## Dockerización

Se utiliza un Dockerfile multi-stage para asegurar la integridad del entorno de compilación:

    Build Stage: Base eclipse-temurin:25-jdk para compilar con Maven Wrapper.

    Runtime Stage: Base eclipse-temurin:25-jre para ejecución segura con un usuario no-root.
---

## Cobertura de Tests (JaCoCo)

El proyecto incluye una suite de tests unitarios y de integración para cumplir con el 80% de cobertura en líneas, métodos y ramas.
Cómo generar el reporte

Si desea regenerar el análisis de cobertura localmente, ejecute:
```bash
./mvnw clean test jacoco:report
```
Cómo consumir el reporte adjunto

El reporte ya ha sido generado y se incluye en la entrega dentro de la carpeta:
target/site/jacoco/

Para visualizarlo:

    Navega a la ruta target/site/jacoco/.

    Abre el archivo index.html en cualquier navegador web.

    Puede explorar el desglose por paquetes, clases y ver el cumplimiento del 80% de cobertura.