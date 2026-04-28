# Sistema de Autenticación de Clientes — MVC con Java

Aplicación web Java que autentica usuarios contra una base de datos MySQL, implementada con el patrón **Modelo-Vista-Controlador (MVC)** usando Servlets, JSP y JDBC.

## Tecnologías

- Java 8+
- Servlets 4.0 / JSP
- JDBC (MySQL Connector/J 8.0)
- MySQL
- Apache Tomcat 9.x
- Maven

## Estructura del Proyecto

```
├── pom.xml
├── sql/
│   └── init.sql                          # Script para crear la BD y datos de prueba
├── src/main/java/com/autenticacion/
│   ├── modelo/
│   │   ├── Cliente.java                  # Entidad POJO (8 atributos)
│   │   ├── ClienteDAO.java              # Acceso a datos (patrón DAO)
│   │   └── ConexionBD.java              # Conexión JDBC centralizada
│   └── controlador/
│       └── LoginServlet.java             # Servlet controlador MVC
├── src/main/webapp/
│   ├── vista/
│   │   ├── login.jsp                     # Formulario de inicio de sesión
│   │   └── resultado.jsp                 # Página de resultado
│   ├── css/
│   │   └── estilos.css                   # Estilos de la interfaz
│   └── WEB-INF/
│       └── web.xml                       # Descriptor de despliegue
```

## Patrón MVC

| Capa           | Paquete / Carpeta | Responsabilidad |
|----------------|-------------------|-----------------|
| **Modelo**     | `com.autenticacion.modelo` | Entidad Cliente, acceso a datos (DAO), conexión JDBC |
| **Vista**      | `webapp/vista/` | Páginas JSP (login y resultado) |
| **Controlador**| `com.autenticacion.controlador` | Servlet que coordina peticiones entre Vista y Modelo |

## Requisitos Previos

- JDK 8 o superior
- Apache Tomcat 9.x
- MySQL Server
- Maven
- IntelliJ IDEA (recomendado)

## Instalación y Ejecución

### 1. Configurar la Base de Datos

Ejecutar el script `sql/init.sql` en MySQL (phpMyAdmin, DBeaver, o línea de comandos):

```sql
-- Crea la base de datos clientes_db, la tabla Cliente
-- e inserta 3 registros de prueba
source sql/init.sql
```

### 2. Configurar la Conexión

Editar `src/main/java/com/autenticacion/modelo/ConexionBD.java` si tu MySQL tiene credenciales diferentes a las por defecto:

```java
private static final String URL = "jdbc:mysql://localhost:3306/clientes_db";
private static final String USUARIO = "root";
private static final String CONTRASENA = "";  // Cambiar si tiene contraseña
```

### 3. Compilar

```bash
mvn clean package
```

### 4. Desplegar en Tomcat

- **IntelliJ IDEA**: Configurar Tomcat en Run Configurations → Deployment → agregar artifact `war exploded`
- **Manual**: Copiar el archivo `target/autenticacion-cliente-mvc-1.0-SNAPSHOT.war` a la carpeta `webapps/` de Tomcat

### 5. Acceder

Abrir en el navegador: `http://localhost:8080/vista/login.jsp`

## Usuarios de Prueba

| Usuario   | Contraseña | Nombre         |
|-----------|------------|----------------|
| jperez    | clave123   | Juan Pérez     |
| mlopez    | clave456   | María López    |
| cgarcia   | clave789   | Carlos García  |

## Patrones de Diseño Aplicados

- **MVC**: Separación en tres capas (Modelo, Vista, Controlador)
- **DAO (Data Access Object)**: `ClienteDAO` encapsula el acceso a la base de datos
- **PreparedStatement**: Prevención de inyección SQL en las consultas
