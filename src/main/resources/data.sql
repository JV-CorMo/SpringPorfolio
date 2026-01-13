/*
 Este archivo SQL, Spring Boot lo ejecuta automáticamente al arrancar la aplicación.
 Es empleado para cargar datos iniciales en la base de datos.
*/
/*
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
) VALUES ('NOMBRE_LENGUAJE_O_TECNOLOGIA','RUTA_O_URL_ICONO'),
         ('NOMBRE_LENGUAJE_O_TECNOLOGIA','RUTA_O_URL_ICONO'),
         ('NOMBRE_LENGUAJE_O_TECNOLOGIA','RUTA_O_URL_ICONO'),
         ('NOMBRE_LENGUAJE_O_TECNOLOGIA','RUTA_O_URL_ICONO'),
         ('NOMBRE_LENGUAJE_O_TECNOLOGIA','RUTA_O_URL_ICONO'),
         ('NOMBRE_LENGUAJE_O_TECNOLOGIA','RUTA_O_URL_ICONO'),
         ('NOMBRE_LENGUAJE_O_TECNOLOGIA','RUTA_O_URL_ICONO'),
         ('NOMBRE_LENGUAJE_O_TECNOLOGIA','RUTA_O_URL_ICONO'),
         ('NOMBRE_LENGUAJE_O_TECNOLOGIA','RUTA_O_URL_ICONO'),
         ('NOMBRE_LENGUAJE_O_TECNOLOGIA','RUTA_O_URL_ICONO');



INSERT INTO proyecto_lenguaje (
    proyecto_id,
    lenguaje_id
) VALUES (
             ID_PROYECTO,
             ID_LENGUAJE
         );

*/