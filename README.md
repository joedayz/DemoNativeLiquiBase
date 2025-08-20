# Demo Native LiquiBase - Spring WebFlux

Este proyecto es una aplicación Spring Boot que utiliza Spring WebFlux para crear una API REST reactiva con las siguientes características:

## Tecnologías utilizadas

- **Spring Boot 3.3.0** - Framework principal
- **Spring WebFlux** - Para programación reactiva
- **Spring Data R2DBC** - Para acceso reactivo a la base de datos
- **H2 Database** - Base de datos en memoria con soporte R2DBC
- **Liquibase** - Para gestión de migraciones de base de datos
- **GraalVM Native Image** - Para compilación nativa

## Características principales

- **API REST reactiva** - Todos los endpoints devuelven `Mono` o `Flux`
- **Programación no bloqueante** - Utiliza Project Reactor para operaciones asíncronas
- **Base de datos reactiva** - Usa R2DBC para acceso no bloqueante a la base de datos
- **Migraciones automáticas** - Liquibase maneja la creación de tablas
- **Compilación nativa** - Soporte para GraalVM Native Image

## Endpoints disponibles

- `GET /api/persons` - Obtener todas las personas
- `GET /api/persons/{id}` - Obtener una persona por ID
- `POST /api/persons` - Crear una nueva persona
- `PUT /api/persons/{id}` - Actualizar una persona existente
- `DELETE /api/persons/{id}` - Eliminar una persona
- `GET /api/persons/health` - Verificar el estado de la API

## Ejecución

### Ejecución normal
```bash
./gradlew bootRun
```

### Ejecución nativa
```bash
./gradlew nativeCompile
./build/native/nativeCompile/demo
```

### Ejecución con script
```bash
./run-native.sh
```

## Estructura del proyecto

```
src/main/java/com/example/demo/
├── DemoApplication.java      # Clase principal de Spring Boot
├── Person.java              # Entidad de dominio
├── PersonRepository.java    # Repositorio reactivo
├── PersonService.java       # Servicio de negocio
└── PersonController.java    # Controlador REST

src/main/resources/
├── application.yml          # Configuración de la aplicación
├── data.sql                # Datos iniciales
└── db/
    ├── changelog/          # Archivos de Liquibase
    └── migration/          # Migraciones SQL
```

## Diferencias con Spring Web tradicional

1. **Dependencias**: Usa `spring-boot-starter-webflux` en lugar de `spring-boot-starter-web`
2. **Base de datos**: Usa `spring-boot-starter-data-r2dbc` en lugar de `spring-boot-starter-data-jdbc`
3. **Repositorios**: Extiende `ReactiveCrudRepository` en lugar de `CrudRepository`
4. **Controladores**: Devuelven `Mono<T>` o `Flux<T>` en lugar de tipos síncronos
5. **Servicios**: Implementan lógica reactiva usando Project Reactor
6. **Configuración**: Usa R2DBC para conexiones reactivas a la base de datos

## Ventajas de Spring WebFlux

- **Escalabilidad**: Maneja más conexiones concurrentes con menos recursos
- **No bloqueante**: Las operaciones I/O no bloquean hilos
- **Backpressure**: Manejo automático de la presión de datos
- **Funcional**: Programación funcional y declarativa
- **Event-driven**: Arquitectura basada en eventos

## Ejemplos de uso con curl

### Obtener todas las personas
```bash
curl http://localhost:8080/api/persons
```

### Crear una nueva persona
```bash
curl -X POST http://localhost:8080/api/persons \
  -H "Content-Type: application/json" \
  -d '{"name": "Nuevo Usuario"}'
```

### Obtener una persona específica
```bash
curl http://localhost:8080/api/persons/1
```

### Actualizar una persona
```bash
curl -X PUT http://localhost:8080/api/persons/1 \
  -H "Content-Type: application/json" \
  -d '{"name": "Usuario Modificado"}'
```

### Eliminar una persona
```bash
curl -X DELETE http://localhost:8080/api/persons/1
``` 