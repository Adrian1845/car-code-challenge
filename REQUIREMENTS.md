# ESPAÑOL
Desarrollo de aplicación con Spring Boot.

La aplicación debe proveer de dos llamadas REST:

Llamada POST al path /search con la siguiente estructura:

```json
{
  "carId": "1234aBc",
  "checkIn": "29/12/2023",
  "checkOut": "31/12/2023",
  "ages": [30, 29, 1, 3]
}
```
- Devolverá un identificador atribuido a esta búsqueda:
```json
{
  "searchId": "xxxxx"
}
```
- Llamada GET al path /count con un único parámetro llamado
  searchId. Este parámetro contendrá el valor devuelto por la petición
  POST /search anterior y nos devolverá el número de búsquedas
  Iguales
```json
{
  "searchId": "xxxxx",
  "search": {
    "carId": "1234aBc",
    "checkIn": "29/12/2023",
    "checkOut": "31/12/2023",
    "ages": [3, 29, 30, 1]
  },
  "count": 100
}
```
La llamada a /search debe realizar las siguientes acciones:

    Validar el payload remitido

    El payload debe ser recibido en un objeto inmutable

    Debe enviarse ese payload al topic de Kafka car_availability_searches
    
    Se debe agregar un consumidor del topic de Kafka car_availability_searches dónde recoja los mensajes y los persista en una base de datos (Mongo o Postgresql)

Notas importantes
   
    No puede utilizarse Lombok

    La aplicación debe incluir tests coverage del 80% tanto branch como líneas, sentencias y métodos, con Jacoco.

    Versión LTS Spring 4 y Java 25.

    Validar requests.

    El orden de las edades influye en el count.

    Dockerizar por completo

    Aplicar arquitectura hexagonal (no usar modulos)

    No se permite el uso de AI
---

# ENGLISH

Spring Boot Application Development.

The application must provide two REST endpoints:

POST request to /search with the following structure:

```json
{
  "carId": "1234aBc",
  "checkIn": "29/12/2023",
  "checkOut": "31/12/2023",
  "ages": [30, 29, 1, 3]
}
```
It will return a unique identifier assigned to this search:
```json
{
  "searchId": "xxxxx"
}
```
GET request to /count with a single parameter named searchId. This parameter will contain the value returned by the previous POST /search request and will return the number of identical searches:

```json
{
  "searchId": "xxxxx",
  "search": {
    "carId": "1234aBc",
    "checkIn": "29/12/2023",
    "checkOut": "31/12/2023",
    "ages": [3, 29, 30, 1]
  },
  "count": 100
}
```
The /search call must perform the following actions:

    Validate the submitted payload.

    Receive the payload into an immutable object.

    Send the payload to the Kafka topic: car_availability_searches.

    A Kafka consumer for the car_availability_searches topic must be implemented to collect messages and persist them in a database (MongoDB or PostgreSQL).

Important Notes

    Lombok is strictly prohibited.

    The application must achieve 80% test coverage (branches, lines, statements, and methods) using JaCoCo.

    Use Spring 4 LTS and Java 25.

    Validate all incoming requests.

    The order of ages affects the count.

    Complete Dockerization of the solution.

    Apply Hexagonal Architecture (without using modules).

    The use of AI is not allowed.