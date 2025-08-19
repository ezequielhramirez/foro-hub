# Foro Hub - API REST con Spring Boot

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.1.0-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![JWT](https://img.shields.io/badge/JWT-Auth-yellow)
![Status](https://img.shields.io/badge/Status-En%20Desarrollo-red)

## 📝 Descripción del Proyecto

Foro Hub es una API REST desarrollada con Spring Boot que permite a los usuarios crear, consultar, actualizar y eliminar tópicos en un foro de discusión. Este proyecto forma parte del Challenge Back End de Alura Latam.

La API proporciona endpoints para gestionar tópicos, con autenticación basada en JWT para garantizar la seguridad de las operaciones.

## 🚀 Estado del Proyecto

El proyecto se encuentra en fase de desarrollo. Se ha implementado la estructura básica y se han configurado los componentes principales.

## ✅ Funcionalidades Implementadas

### Funcionalidades Core (CRUD de Tópicos)
- [x] Estructura básica del proyecto
- [x] Crear un nuevo tópico
- [x] Mostrar todos los tópicos creados
- [x] Mostrar un tópico específico
- [x] Actualizar un tópico
- [x] Eliminar un tópico

### Seguridad
- [x] Autenticación de usuarios con Spring Security
- [x] Generación de tokens JWT
- [x] Control de acceso a las rutas

### Base de Datos
- [x] Configuración de base de datos MySQL
- [x] Migraciones con Flyway
- [x] Modelo de entidades

## 📋 Funcionalidades Pendientes

### Funcionalidades Opcionales
- [ ] CRUD completo de usuarios
- [ ] CRUD de respuestas
- [ ] Documentación con Swagger

## 🛠️ Tecnologías Utilizadas

- **Java 17**: Lenguaje de programación principal
- **Spring Boot 3.1.0**: Framework para desarrollo de aplicaciones Java
- **Spring Web**: Para crear la API REST
- **Spring Data JPA**: Para acceso a datos y mapeo objeto-relacional
- **Spring Security**: Para la autenticación y autorización
- **MySQL**: Sistema de gestión de bases de datos
- **Flyway**: Para control de migraciones de base de datos
- **Lombok**: Para reducir código boilerplate
- **Validation**: Para validar datos de entrada
- **JWT (Java Web Token)**: Para autenticación basada en tokens

## 📊 Estructura del Proyecto

```
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── forohub/
│   │           ├── controller/        # Controladores REST
│   │           ├── dto/               # Objetos de transferencia de datos
│   │           ├── model/             # Entidades JPA
│   │           ├── repository/        # Repositorios JPA
│   │           ├── security/          # Configuración de seguridad y JWT
│   │           ├── service/           # Lógica de negocio
│   │           └── ForoHubApplication.java  # Clase principal
│   └── resources/
│       ├── application.properties     # Configuración de la aplicación
│       └── db/
│           └── migration/             # Scripts SQL para migraciones
└── pom.xml                            # Dependencias Maven
```

## 🗃️ Modelado de Base de Datos

### Tabla de Tópicos
- **id**: Identificador único (PK)
- **titulo**: Título del tópico
- **mensaje**: Contenido del tópico
- **fecha_creacion**: Fecha de creación del tópico
- **status**: Estado del tópico (NO_RESPONDIDO, etc.)
- **autor**: Autor del tópico
- **curso**: Curso relacionado con el tópico

### Tabla de Usuarios
- **id**: Identificador único (PK)
- **username**: Nombre de usuario (único)
- **password**: Contraseña (cifrada)
- **nombre**: Nombre completo
- **email**: Correo electrónico (único)

## 🔗 Endpoints de la API

### Autenticación
- `POST /login` - Autenticación de usuarios y generación de token JWT

### Tópicos
- `GET /topicos` - Listar todos los tópicos
- `GET /topicos/{id}` - Detallar un tópico específico
- `POST /topicos` - Crear un nuevo tópico
- `PUT /topicos/{id}` - Actualizar un tópico
- `DELETE /topicos/{id}` - Eliminar un tópico

## 📌 Reglas de Negocio

- Todos los campos de los tópicos son obligatorios
- No se permiten tópicos duplicados (con el mismo título y mensaje)
- Solo usuarios autenticados pueden interactuar con la API
- Validación de token JWT en cada solicitud

## 🔧 Instrucciones de Instalación

### Prerrequisitos
- Java JDK 17 o superior
- MySQL 8.0 o superior
- Maven 4.0 o superior

### Pasos para Instalar
1. Clonar el repositorio:
   ```
   git clone https://github.com/tu-usuario/foro-hub.git
   cd foro-hub
   ```

2. Configurar la base de datos MySQL:
   - Crear una base de datos llamada `forohub`
   - Actualizar `application.properties` con tus credenciales si es necesario

3. Compilar y ejecutar la aplicación:
   ```
   mvn clean install
   mvn spring-boot:run
   ```

4. La API estará disponible en: `http://localhost:8080`

## 📝 Ejemplos de Uso

### Autenticación

```bash
curl -X POST http://localhost:8080/login -H "Content-Type: application/json" -d '{"username":"usuario","password":"clave"}'
```

### Listar Tópicos (con token JWT)

```bash
curl -X GET http://localhost:8080/topicos -H "Authorization: Bearer {tu-token-jwt}"
```

### Crear Tópico (con token JWT)

```bash
curl -X POST http://localhost:8080/topicos -H "Content-Type: application/json" -H "Authorization: Bearer {tu-token-jwt}" -d '{"titulo":"Nuevo Tema","mensaje":"Contenido del tema","autor":"Usuario","curso":"Spring Boot"}'
```

## 👨‍💻 Autor

[Tu Nombre]

## 📄 Licencia

Este proyecto está bajo la Licencia [nombre de la licencia].
