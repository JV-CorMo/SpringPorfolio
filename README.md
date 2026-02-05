# Portfolio – Proyecto Académico Spring Boot

## Autor: JvCorMo 
#### Enero 2026

## Descripción general

Este proyecto consiste en el desarrollo de un **portfolio personal** utilizando **Spring Boot**, **Spring Data JPA**, **Thymeleaf** y **MySQL** (ejecutado en un contenedor Docker).

El objetivo principal es demostrar el dominio de:
- Arquitectura MVC
- Persistencia con JPA/Hibernate
- Relaciones entre entidades
- Integración backend–frontend
- Buenas prácticas en el diseño de bases de datos
- Control de acceso mediante Spring Security
- Implementación de Starter Spring Boot para el enviar correos

---

## Consideraciones sobre los datos (importante)

Los datos utilizados en este proyecto son **ficticios o genéricos**, aunque **verosímiles**.

### ❗ Motivo
Al tratarse de un proyecto académico que puede:
- ser entregado al centro
- almacenarse en documentación
- subirse a repositorios públicos (GitHub)

he optado por **no utilizar datos personales reales**, siguiendo buenas prácticas de:
- privacidad
- ética digital
- protección de datos

> Este enfoque es habitual en entornos profesionales, donde los datos reales **no se usan en desarrollo ni en pruebas**.

---

## 🗄️ Base de datos
Para probar el funcionamiento de este proyecto puedes emplear 
la siguiente estructura básica.

Sustituye y rellena los datos genéricos puestos en los ( INSERT INTO ) por datos
a tu elección. 

> Puedes añadir en la gerarquía del proyecto un fichero _data.sql_ para cargar 
> los datos en memoria emplando H2 si lo prefieres.

### Explicación _data.sql_
Este archivo SQL, Spring Boot lo ejecuta automáticamente al arrancar la aplicación.

Es empleado para cargar datos iniciales en la base de datos.

_ESTE ARCHIVO SE EJECUTA CADA VEZ QUE ARRANCA LA APLICACIÓN_

Empleado principalmente para:
- Pruebas
- Datos Iniciales
- Desarrollo

**Importante**

Los nombres de tablas y columnas deben coincidir exactamente
con los que genera JPA/Hibernate.

Al usar _@Entity_, Spring crea la tabla y luego ejecuta _data.sql_

#### Con H2 consigues
- Spring arranca
- Crea las tablas
- Ejecuta _data.sql_

--- 

### Crea una base de datos SQL

**Nombre de la base de datos:** `PORTFOLIO`
```
CREATE DATABASE PORFOLIO 
```
### Crear tablas básicas para el proyecto
**Tabla Info**
- Información personal básica para un solo registro.
```
CREATE TABLE info (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(255) NOT NULL,
    descripcion TEXT,
    foto_url VARCHAR(255),
    email VARCHAR(255) NOT NULL,
    linkedin VARCHAR(255),
    github VARCHAR(255)
);
```
**Tabla Experiencia**
- Experiencias laborales o profesionales.
```
CREATE TABLE experiencia (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    puesto VARCHAR(255) NOT NULL,
    empresa VARCHAR(255) NOT NULL,
    descripcion TEXT,
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE
);
```
**Tabla Estudios**
- Formación académica.
```
CREATE TABLE estudios (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    titulo VARCHAR(255) NOT NULL,
    institucion VARCHAR(255) NOT NULL,
    descripcion TEXT,
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE
);
```
**Tabla Proyectos**
- Proyectos realizados.
```
CREATE TABLE proyectos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(255) NOT NULL,
    descripcion TEXT,
    github_url VARCHAR(255),
    imagen_url VARCHAR(255),
    fecha DATE
);
```
**Tabla Lenguajes**
- Lenguajes de programacíon y tecnologías.
```
CREATE TABLE lenguajes (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    icono_url VARCHAR(255)
);
```
**Tabla relacional _proyecto_lenguaje_**
- Relación N:M entre proyectos y lenguajes.
```
CREATE TABLE proyecto_lenguaje (
    proyecto_id BIGINT NOT NULL,
    lenguaje_id BIGINT NOT NULL,
    PRIMARY KEY (proyecto_id, lenguaje_id),
    FOREIGN KEY (proyecto_id) REFERENCES proyectos(id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (lenguaje_id) REFERENCES lenguajes(id)
        ON DELETE CASCADE ON UPDATE CASCADE
);
```
### Insertar datos
**INSERT INTO - Genéricos para ser implementados**
- Sustituye los valores por datos a tu elección.
```
INSERT INTO info (
    nombre,
    descripcion,
    foto_url,
    email,
    linkedin,
    github
) VALUES (
    'NOMBRE_COMPLETO',
    'DESCRIPCION_PERSONAL',
    'RUTA_O_URL_FOTO',
    'EMAIL@DOMINIO.COM',
    'https://linkedin.com/in/USUARIO',
    'https://github.com/USUARIO'
);

INSERT INTO experiencia (
    puesto,
    empresa,
    descripcion,
    fecha_inicio,
    fecha_fin
) VALUES (
    'PUESTO_DE_TRABAJO',
    'NOMBRE_EMPRESA',
    'DESCRIPCION_DE_RESPONSABILIDADES_Y_LOGROS',
    'YYYY-MM-DD',
    'YYYY-MM-DD' -- o NULL si es actual
);

INSERT INTO estudios (
    titulo,
    institucion,
    descripcion,
    fecha_inicio,
    fecha_fin
) VALUES (
    'TITULO_O_CERTIFICACION',
    'NOMBRE_INSTITUCION',
    'DESCRIPCION_DEL_PROGRAMA',
    'YYYY-MM-DD',
    'YYYY-MM-DD' -- o NULL si está en curso
);

INSERT INTO proyectos (
    nombre,
    descripcion,
    github_url,
    imagen_url,
    fecha
) VALUES (
    'NOMBRE_DEL_PROYECTO',
    'DESCRIPCION_DETALLADA_DEL_PROYECTO',
    'https://github.com/USUARIO/REPO',
    'RUTA_O_URL_IMAGEN',
    'YYYY-MM-DD'
);

INSERT INTO lenguajes (
    nombre,
    icono_url
) VALUES (
    'NOMBRE_LENGUAJE_O_TECNOLOGIA',
    'RUTA_O_URL_ICONO'
);

INSERT INTO proyecto_lenguaje (
    proyecto_id,
    lenguaje_id
) VALUES (
    ID_PROYECTO,
    ID_LENGUAJE
);
```
---
> Nota: 
> 
> También puedes ahorrar tiempo si manejas la creación de las tablas 
> mediante _entidades_ de los modelos de datos en la aplicación.
> 
> Con JPA / Hibernate + Entidades (@Entity) 
> 
> El proyecto ya integra generar tablas automáticamente.
> 
> _Si pretendes lanzar a producción asegurate de cambiar en propiedades_
> _( spring.jpa.hibernate.ddl-auto ) de update a none_ 

```
> Ejemplo:

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue
    private Long id;
    private String email;
}
```
--- 
### 🚷 Spring Security 
**Manejar la seguridad de la aplicación**
- Veridicar la identidad del usuario.
- Autorizaciones de acceso.

Al analizar el código, podrás comprobar que he eliminado la posibilidad de _login_ de usuarios.
El planteamiento inicialmente adoptado es que los datos del usuario o usuarios con acceso al _área privada_ 
estén ya dados de alta en la BD para permitir acceso.

Así mismo, para facilitar que Spring Security realíce las comprobaciones de _hash_ válidos para el password, he creado un peño 
test donde podrás crear los hash aleatorios necesarios para realizar con ellos el INSERT INTO correspondiente.

> Nostante si tu enfoque es permitir el login de usuarios, fichea el código que parte de la implementación para 
> ello está comentada.
> 
> También deberás rectificar y adecuar las _rutas_ en el archivo SecurityConfig

---
### 📧 Emails en Spring Boot
**Integración del _starter_ de configuración automática**

El proyecto integra las dependencias y los componentes necesarios para trabajar 
como cliente SMTP, que apriori evitará configuraciones manuales complejas.

> Deberás realizar para su utilización las configuraciones necesarias en _application.propertes_

**Con las consideraciones de**
- El proveedor (Gmail, Outlook, SMTP propio) debe existir previamente.
- Para correos reales, se recomienda usar contraseñas de aplicación.
- Ideal separar la lógica de envío en un servicio dedicado.

---




