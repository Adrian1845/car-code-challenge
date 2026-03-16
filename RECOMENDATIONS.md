# ESPAÑOL

No utilizar dependencias innecesarias y las usadas deben estar en la versión estable más reciente

No agregar dependencias innecesarias para el cliente kafka

Implementar arquitectura hexagonal, las dependencias no deben ser globales para todos los módulos

Objeto SearchRequestDTO tiene que ser completamente Inmutable

Validar que el check in sea anterior al check out

Al generar el ID no se debe acceder a la base de datos

Evitar malas prácticas como concatenación de Strings con +

Corroborar que las peticiones son thread safe

Cerciorarse que las peticiones no permitan la inyección SQL

Hacer énfasis en la inmutabilidad de clases (propiedades private final y objetos mutables con referencia al valor y
no al objeto, no hacer conversión de datos en getters sino en constructor) o usar record.

Utilizar últimas versiones y features de Spring boot , Java, Junit, etc

Comprobar performancia tanto en clases como en test

Dockerizar la solución completa con docker-compose. Quien levante la aplicación no debe tener nada más instalado
que docker-compose. Realizar la compilación de la aplicación con docker.

Utilizar Swagger u OpenAPI para la documentación de las colecciones. Crear un README con el paso a paso para
levantar el aplicativo (comandos de docker necesarios), mencionar la url de Swagger y hacer referencia a los endpoints
desarrollados. Agregar en el README lo que crea relevante.

Utilizar alguna herramienta de análisis de cobertura, como JaCoCo u otra, para obtener un reporte de cobertura de los
tests, y agregar las indicaciones en el README para obtener el reporte.

Crear la mínima cantidad de objetos en los test y reutilizarlos en cada caso de prueba de caso feliz y excepciones
(corroborar varias condiciones a la vez con AssertAll)

Mínimo 80% de cobertura en los test

No usar Date para el manejo de fechas, mejor usar LocalDate.

Aplicar principios SOLID y ALID

Tener bien separadas las clases que es consumidor y productor de kafka

No tener dependencias sin usar o innecesarias

Utilizar arquitectura hexagonal

---

# ENGLISH

Do not use unnecessary dependencies; all used libraries must be at their latest stable version.

Avoid adding redundant or unnecessary dependencies for the Kafka client.

Implement a hexagonal architecture where dependencies are not global across all modules.

Object SearchRequestDTO must be completely immutable.

Validate that the check-in date is strictly before the check-out date.

Do not access the database to generate unique identifiers.

Avoid poor coding practices, such as string concatenation using the + operator.

Ensure that all requests are thread-safe.

Verify that requests are protected against SQL injection.

Emphasize class immutability (using private final properties and ensuring mutable objects store value references rather than object references). Do not perform data conversion in getters; do it in the constructor or use Java Records.

Use the latest versions and features of Spring Boot, Java, JUnit, etc.

Monitor and ensure high performance in both application classes and tests.

Provide a full solution using docker-compose. The user should not need anything installed except Docker. The application compilation must be handled within the Docker process.

Use Swagger or OpenAPI for API documentation. Include a README with step-by-step instructions (Docker commands), the Swagger URL, and a reference to the developed endpoints. Add any other relevant information to the README.

Use a coverage analysis tool like JaCoCo. Include instructions in the README on how to generate and view the coverage report.

Create the minimum number of objects in tests and reuse them across happy path and exception test cases (using assertAll to verify multiple conditions at once).

Achieve a minimum of 80% test coverage.

Do not use the Date class; use LocalDate instead.

Apply SOLID and ALID principles.

Clearly separate Kafka consumer and producer classes.

Ensure there are no unused or unnecessary dependencies.

Adhere strictly to hexagonal architecture.