# Proyecto de Gestión de Usuarios y Búsqueda (Prueba)

Este proyecto es una aplicación Spring Boot diseñada siguiendo la Arquitectura Hexagonal (Clean Architecture). Proporciona funcionalidades para la gestión de usuarios y búsquedas externas, asegurando la separación de responsabilidades y la facilidad de mantenimiento.

## 🚀 Tecnologías Usadas

*   **Java 21**: Lenguaje de programación principal.
*   **Spring Boot 4.0.2**: Framework para el desarrollo de la aplicación.
*   **Maven**: Herramienta de gestión de dependencias y construcción.
*   **MySQL**: Base de datos relacional.
*   **Spring Data JPA**: Abstracción para la persistencia de datos.
*   **Spring Security**: Gestión de autenticación y autorización.
*   **Lombok**: Librería para reducir el código repetitivo (getters, setters, etc.).
*   **MapStruct**: Librería para el mapeo de objetos (DTOs a Entidades y viceversa).

## 📋 Requisitos Previos

Asegúrate de tener instalado lo siguiente en tu entorno local:

*   Java Development Kit (JDK) 21
*   Apache Maven
*   MySQL Server

## ⚙️ Instalación y Configuración

1.  **Clonar el repositorio:**

    ```bash
    git clone <url-del-repositorio>
    cd prueba
    ```

2.  **Configuración de la Base de Datos:**

    Asegúrate de tener un servidor MySQL corriendo. Por defecto, la aplicación espera una base de datos llamada `users` accesible en `localhost:3306`.

    Puedes cambiar la configuración en `src/main/resources/application.properties` si es necesario:

    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/users
    spring.datasource.username=root
    spring.datasource.password=root
    ```

    *Nota: La aplicación está configurada con `spring.jpa.hibernate.ddl-auto=update`, por lo que las tablas se crearán/actualizarán automáticamente.*

    **Inicialización de Datos:**

    El proyecto incluye un script `src/main/resources/data.sql` que se ejecuta automáticamente al iniciar la aplicación para poblar la tabla `users` con datos de prueba.

    Para asegurar su correcta ejecución con MySQL, se han añadido las siguientes configuraciones en `application.properties`:
    *   `spring.jpa.defer-datasource-initialization=true`: Espera a que Hibernate termine de crear/actualizar el esquema.
    *   `spring.sql.init.mode=always`: Fuerza la ejecución del script SQL.

3.  **Construir el proyecto:**

    Ejecuta el siguiente comando para limpiar y compilar el proyecto:

    ```bash
    mvn clean install
    ```

## ▶️ Ejecución

Para iniciar la aplicación, utiliza el comando de Maven o el wrapper incluido:

```bash
./mvnw spring-boot:run
```

O si tienes Maven instalado globalmente:

```bash
mvn spring-boot:run
```

La aplicación se iniciará por defecto en el puerto `8080`.

## 🔌 Uso de la API (Endpoints)

La aplicación expone una API REST para interactuar con los recursos.

### Autenticación

Algunos endpoints están protegidos y requieren autenticación **HTTP Basic Auth**.
Se ha configurado un usuario en memoria para facilitar las pruebas:

*   **Usuario**: `admin`
*   **Contraseña**: `admin123`

### Usuarios (`/api/users`)

*   **Crear Usuario**
    *   **Método**: `POST`
    *   **URL**: `/api/users`
    *   **Seguridad**: Requiere Autenticación
    *   **Body**: JSON con los datos del usuario.

*   **Listar Usuarios**
    *   **Método**: `GET`
    *   **URL**: `/api/users`
    *   **Seguridad**: Pública

*   **Obtener Usuario por Email**
    *   **Método**: `GET`
    *   **URL**: `/api/users/{email}`
    *   **Seguridad**: Pública

*   **Eliminar Usuario**
    *   **Método**: `DELETE`
    *   **URL**: `/api/users/{id}`
    *   **Seguridad**: Requiere Autenticación

### Búsqueda Externa (`/api/external`)

*   **Realizar Búsqueda**
    *   **Método**: `POST`
    *   **URL**: `/api/external/search?param={valor}` (1-9)
    *   **Seguridad**: Requiere Autenticación (cualquier request que no sea GET a users está protegida)

## 🏗️ Estructura del Proyecto

El proyecto sigue una estructura modular basada en dominios y arquitectura hexagonal:

*   `src/main/java/com/ionix/prueba`
    *   `auth`: Configuración de seguridad e infraestructura relacionada.
    *   `users`: Módulo de gestión de usuarios.
        *   `domain`: Entidades y puertos (interfaces) del núcleo de negocio.
        *   `application`: Casos de uso y lógica de aplicación.
        *   `infrastructure`: Adaptadores (Controladores REST, Repositorios JPA, Configuraciones).
    *   `search`: Módulo de búsquedas.
        *   Sigue la misma estructura de capas (`domain`, `application`, `infrastructure`).
