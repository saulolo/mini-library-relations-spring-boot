# 📚 GUÍA RÁPIDA DEL PROYECTO: BIBLIOTECA SPRING BOOT 🍃
Este proyecto es una aplicación web de gestión de libros para una pequeña biblioteca, desarrollada con **Java 17** y el 
framework **Spring Boot**. Utiliza **Thymeleaf** para una interfaz de usuario dinámica y **Bootstrap** para un diseño 
sencillo y responsivo.

El propósito principal de esta aplicación es servir como un entorno de aprendizaje y práctica para los diferentes tipos 
de relaciones entre entidades que se gestionan con Java Persistence API (JPA), específicamente usando las anotaciones 
**@OneToOne**, **@OneToMany** y **@ManyToMany**.

_Autor: Saul Echeverri_   
_Edición: 2025_

<img src="mini-biblioteca-spring-boot/img/interfaz.png" width="300px" alt="Portada del Proyecto">

## Comenzando 🚀
Este proyecto es una aplicación educativa construida con fines de aprendizaje para comprender:
- los diferentes tipos de relaciones entre entidades.
- La creación de interfaces gráficas simples con el motor de plantillas de Thymeleaf.
- La persistencia de datos en PostgreSQL.
- - La containerización de aplicaciones con Docker para ambientes de desarrollo y producción.

El proyecto está inspirado en el curso **Spring Boot para Principiantes** de **La Tecnologia Avanza de Cristian Ramirez** 
publicado en la plataforma de Udemy.

---
## 1. REQUISITOS DEL SISTEMA ⚙️
Para ejecutar este proyecto, necesitas tener instalados los siguientes componentes:

### Instalación 🔧

A continuación, se describen los pasos para configurar y ejecutar este proyecto Java en tu entorno de desarrollo.

#### Requisitos Previos
Antes de comenzar, asegúrate de tener los siguientes requisitos previos en tu sistema:

- **IntelliJ IDEA** (u otro IDE compatible con Java)
- **Conexión a Internet** para descargar dependencias vía Maven
- **Java Development Kit (JDK):** Debes tener instalado Java Development Kit (JDK) en tu sistema. Este proyecto requiere
  JDK 17 o una versión superior. Puedes descargar y configurar JDK desde el sitio oficial de [Oracle](https://www.oracle.com/java/technologies/javase-downloads.html) o [OpenJDK](https://adoptopenjdk.net/).
- **Maven**: Gestor de dependencias que se utilizó para administrar las bibliotecas y las dependencias del proyecto.
    Puedes encontrar más información sobre Maven en [https://maven.apache.org/](https://maven.apache.org/).
- **Spring Boot**: como framework de construcción de aplicaciones web.


  Para verificar si Java está instalado, puedes abrir una terminal y ejecutar el siguiente comando:

   ```shell
   java -version
   ```

- **PostgreSQL**: Asegúrate de tener PostgreSQL instalado en tu sistema. Puedes obtener más información en su [sitio oficial](https://www.postgresql.org/download/).
- **Driver JDBC para PostgreSQL**: La dependencia necesaria para que la aplicación Java se conecte a la base de datos.
  Si usas Maven, asegúrate de tener la siguiente dependencia en tu pom.xml:

    ```xml
    <dependency>
        <groupId>org.postgresql</groupId>
        <artifactId>postgresql</artifactId>
        <version>42.5.4</version>
    </dependency>
    ```
- **Git**: instalalo en su sitio oficial [Git](https://git-scm.com/) si deseas clonar el repositorio.
- **Docker** (Opcional): Si deseas ejecutar la aplicación en contenedores, instala Docker Desktop desde 
su [sitio oficial](https://www.docker.com/products/docker-desktop). Docker permite ejecutar la aplicación de manera 
aislada y reproducible tanto en entornos de desarrollo como de producción.


#### Clonar el Repositorio

Para comenzar, clona este repositorio en tu máquina local usando Git:

```shell
git clone https://github.com/saulolo/mini-library-relations-spring-boot
```

## Despliegue 📦

En esta sección, se proporcionan instrucciones y notas adicionales sobre cómo llevar tu proyecto a un entorno de
producción o cómo desplegarlo para su uso.

### Despliegue Local 🏠

Si deseas ejecutar tu proyecto en tu propio entorno local para pruebas o desarrollo, sigue estos pasos generales:

1. **Configura PostgreSQL**: Asegúrate de tener una base de datos PostgreSQL funcionando. Crea una base de datos con
   el nombre `bd_mini_library_lta`.

2. **Configuración de Variables de Entorno**: Asegúrate de que tu sistema tenga configuradas las variables de entorno JAVA_HOME y PATH para que apunten a
   tu instalación de JDK.

3. **Compilación y Ejecución**: Para compilar y ejecutar el proyecto localmente usando Maven ejecuta el siguiente comando:
```shell
mvn clean install
```

4. **Levantar la App**: Inicia la aplicación desde la clase principal `MiniBibliotecaSpringBootApplication`

El proyecto se ejecutará en tu la url: http://localhost:9093.


📌 **Instrucciones para ejecutarlo desde DBeaver (PostgreSQL):**

1. Abre DBeaver y conéctate a tu servidor de PostgreSQL.
2. Si no existe la base de datos `bd_mini_library_lta`, créala:
- Haz clic derecho sobre el servidor > **Create > Database**
- Nómbrala: `bd_mini_library_lta`

---

### Despliegue con Docker 🐳

Este proyecto incluye soporte completo para Docker, permitiendo ejecutar la aplicación en contenedores de manera aislada
y reproducible.  Se proporcionan dos configuraciones:

#### 🔹 Opción 1: Entorno de Desarrollo (Recomendado para desarrollo diario)

Utiliza solo la base de datos PostgreSQL en Docker mientras desarrollas la aplicación localmente con hot reload:

```bash
# Levantar solo PostgreSQL en puerto 5433
docker-compose -f docker-compose.dev.yml up -d

# En otra terminal, ejecutar la aplicación con perfil de desarrollo
mvn spring-boot:run -Dspring-boot.run.profiles=dev

# Acceder a la aplicación
# http://localhost:9093
```

**Características del entorno de desarrollo:**
- PostgreSQL corriendo en puerto `5433` (para no conflictuar con instalación local)
- Base de datos:  `bd_mini_library_lta`
- Datos persistentes en volumen Docker: `db-data-dev`
- Hot reload habilitado para cambios en código

**Configurar DBeaver para conectarse:**
| Campo | Valor |
|-------|-------|
| Host | `localhost` |
| Puerto | `5433` |
| Base de datos | `bd_mini_library_lta` |
| Usuario | `postgres` |
| Contraseña | `1234` |

#### 🔹 Opción 2: Entorno Completo (Producción/Testing)

Ejecuta toda la aplicación (app + base de datos) en contenedores Docker:

```bash
# Construir y levantar todos los servicios
docker-compose up --build

# O en modo detached (segundo plano)
docker-compose up --build -d

# Acceder a la aplicación
# http://localhost:9093
```

**Características del entorno completo:**
- Aplicación Spring Boot containerizada
- PostgreSQL en puerto `5432`
- Healthcheck para verificar estado de la base de datos
- Red Docker aislada para comunicación entre servicios
- Datos persistentes en volumen:  `db-data`

#### 🛠️ Comandos Útiles de Docker

```bash
# Ver servicios corriendo
docker-compose ps

# Ver logs en tiempo real
docker-compose logs -f

# Ver logs solo de la app
docker-compose logs -f app

# Ver logs solo de la base de datos
docker-compose logs -f db

# Detener servicios (mantiene datos)
docker-compose down

# Detener y eliminar volúmenes (⚠️ BORRA DATOS)
docker-compose down -v

# Reiniciar solo un servicio
docker-compose restart app

# Reconstruir después de cambios en código
docker-compose up --build

# Conectarse a la base de datos desde terminal
docker-compose exec db psql -U postgres -d bd_mini_library_lta
```

#### 🏗️ Arquitectura Docker del Proyecto

El proyecto utiliza:
- **Multi-stage builds** en Dockerfile para optimizar el tamaño de la imagen
- **Eclipse Temurin 17** como base para Java
- **PostgreSQL 17** como base de datos
- **Volúmenes Docker** para persistencia de datos
- **Healthchecks** para asegurar disponibilidad de servicios
- **Redes aisladas** para comunicación segura entre contenedores

#### 📋 Perfiles de Spring Boot

El proyecto cuenta con dos perfiles configurados:

| Perfil | Archivo | Puerto BD | Uso |
|--------|---------|-----------|-----|
| **default** | `application.properties` | 5432 | Desarrollo local sin Docker |
| **dev** | `application-dev.properties` | 5433 | Desarrollo con Docker |

Para usar el perfil de desarrollo:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

---
## 2. ESTRUCTURA DEL PROYECTO 🏗️
El proyecto sigue una arquitectura Model-View-Controller (MVC) básica para organizar las responsabilidades de cada clase, 
lo que facilita el mantenimiento y la escalabilidad.

```
mini-biblioteca-spring-boot/
├── src/
│   └── main/
│       ├── java/
│       │   └── mini-biblioteca-spring-boot/
│       │       ├── controllers/
│       │       │   ├── AutorController.java
│       │       │   ├── CategoriaController.java
│       │       │   ├── EditorialController.java
│       │       │   ├── HomeController.java
│       │       │   └── LibroController.java
│       │       ├── entities/
│       │       │   ├── Autor.java
│       │       │   ├── Categoria.java
│       │       │   ├── Editorial.java
│       │       │   └── Libro.java
│       │       ├── repositories/
│       │       │   ├── AutorRepository.java
│       │       │   ├── CategoriaRepository.java
│       │       │   ├── EditorialRepository.java
│       │       │   └── LibroRepository.java
│       │       └── services/
│       │           ├── impl/
│       │           ├── AutorService.java
│       │           ├── CategoriaService.java
│       │           ├── EditorialService.java
│       │           └──  LibroService.java
│       └── resources/
│           ├── application.properties
│           ├── application-dev.properties
│           └── templates/
│               ├── autor/
│               ├── categoria/
│               ├── editorial/
│               └── libro/
├── Dockerfile
├── docker-compose.yml
├── docker-compose.dev.yml
└── pom.xml 
```

- `mini-biblioteca-spring-boot.controllers/`:
    La capa de controladores maneja las solicitudes HTTP que llegan a la aplicación. Cada controlador (por ejemplo, 
    LibroController) recibe las peticiones, las procesa, y decide qué vista (página web) debe mostrar al usuario, 
    pasándole los datos necesarios
- `mini-biblioteca-spring-boot.entities/`:
  La capa de entidades define los modelos de datos de la aplicación. En este caso, clases como Libro y Autor 
  representan las tablas de la base de datos. Las anotaciones de JPA (@Entity, @OneToMany, etc.) se usan aquí para 
  definir la estructura de la base de datos y las relaciones entre tablas.
- `mini-biblioteca-spring-boot.repositories/`:
  Esta capa se encarga de la comunicación directa con la base de datos. Spring Data JPA crea automáticamente las 
  implementaciones de estas interfaces (como LibroRepository), permitiendo realizar operaciones CRUD (crear, leer, 
  actualizar, borrar) de manera sencilla, sin tener que escribir las consultas SQL manualmente.
- `mini-biblioteca-spring-boot.services/`:
  La capa de servicios contiene la lógica de negocio de la aplicación. Actúa como intermediario entre los controladores 
  y los repositorios, orquestando las operaciones para cumplir con los requisitos del negocio. Aquí se procesan los 
  datos, se aplican reglas y se gestionan las transacciones.
- `mini-biblioteca-spring-boot.resources/templates/`:
  Esta carpeta almacena las plantillas HTML que utiliza la aplicación para generar las páginas web. Thymeleaf usa estas 
  plantillas para renderizar la interfaz de usuario de forma dinámica, combinando el código HTML con los datos que le 
  envía el controlador.
- `Dockerfile`: Define la imagen Docker para la aplicación usando multi-stage builds con Eclipse Temurin 17.
- `docker-compose.yml`: Configuración para ejecutar la aplicación completa en contenedores (producción/testing).
- `docker-compose.dev.yml`: Configuración para entorno de desarrollo con PostgreSQL en puerto 5433.

Todos los registros enviados por los clientes se almacenan automáticamente en las tablas correspondientes creadas de 
PostgreSQL.

---
## 3. Relaciones entre Entidades con JPA 🗃️
Las relaciones entre tablas son un concepto fundamental en las bases de datos relacionales, donde la información se 
organiza en tablas que se conectan entre sí. Por ejemplo, en una biblioteca, un libro está relacionado con un autor. 
**La Java Persistence API (JPA)**, un estándar de Java, permite mapear estas relaciones del mundo real directamente en 
tus clases de Java a través de anotaciones.

En lugar de manejar manualmente claves foráneas en la base de datos, JPA utiliza anotaciones en tus clases (`@OneToOne`, 
`@OneToMany`, `@ManyToMany`, etc.) para que un proveedor de persistencia (como Hibernate) interprete y genere la lógica 
necesaria en la base de datos.

**Anotaciones principales**
- `@OneToOne`: Se usa cuando una instancia de una entidad está relacionada exactamente con una instancia de otra entidad, 
como un libro y su autor.
- `@OneToMany`: Se usa cuando una instancia de una entidad se relaciona con múltiples instancias de otra, como un autor 
y sus libros.
- `@ManyToOne`: Es el lado inverso de @OneToMany y se usa cuando varias instancias de una entidad están relacionadas con 
una sola instancia de otra, como varios libros escritos por un solo autor.
- `@ManyToMany`: Se usa cuando múltiples instancias de una entidad pueden relacionarse con múltiples instancias de otra, 
como libros y categorías.


  
### Beneficios Clave ✅
- **Simplificación del código:**: Reduce la necesidad de escribir y mantener consultas SQL manuales, enfocando el trabajo 
en la lógica de negocio.
- **Abstracción de la base de datos:**: Permite cambiar el motor de la base de datos sin reescribir el código de persistencia.
- **Mantenimiento simplificado**: Facilita la legibilidad y el mantenimiento al definir las relaciones directamente en 
las clases de Java.
- **Captura las relaciones del mundo real:**: Modela las relaciones de dominio de forma precisa, mejorando la coherencia 
entre objetos y datos..
- **Configuración de carga optimizada:**: Optimiza el rendimiento de las consultas controlando cuándo se cargan los datos 
relacionados.

  
### Anotaciones Principales de JPAC

| Principlaes Anotaciones                          | Descripción                                                                                                                                                                                                                                                                                                                                                                               |
|:-------------------------------------------------|:------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `@OneToOne, @OneToMany, @ManyToOne, @ManyToMany` | Definen la cardinalidad de la relación entre las entidades, mapeando la conexión entre tablas.                                                                                                                                                                                                                                                                                            |
| `mappedBy`                                       | Utilizado en el lado "inverso" de una relación bidireccional para indicar que la otra entidad es la dueña de la relación y contiene la clave foránea.                                                                                                                                                                                                                                     |
| `@JoinColumn`                                    | Especifica la columna de la base de datos que se usa para almacenar la clave foránea que establece una relación.                                                                                                                                                                                                                                                                          |
| `@JoinTable`                                     | Define la tabla intermedia utilizada para gestionar relaciones ManyToMany, especificando sus columnas y claves.                                                                                                                                                                                                                                                                           |
| `FetchType`                                      | Controla el momento en que se cargan los datos de las entidades relacionadas: EAGER (inmediatamente) o LAZY (bajo demanda).                                                                                                                                                                                                                                                               |
| `CascadeType`                                    | Determina cómo las operaciones de persistencia (como guardar, actualizar o borrar) se propagan de una entidad a sus entidades relacionadas.                                                                                                                                                                                                                                               |
| `@Id`                                            | Marca un campo como la clave primaria de la entidad, que identifica de forma única cada fila en la tabla.                                                                                                                                                                                                                                                                                 |
| `@GeneratedValue`                                | 	Especifica que el valor de la clave primaria será generado automáticamente por el proveedor de persistencia (por ejemplo, mediante una secuencia o auto-incremento).                                                                                                                                                                                                                     |

---
## 4. CONTRIBUYENDO 🖇️

¡Gracias por tu interés en contribuir a este proyecto! Aquí hay algunas reglas y pautas para enviar contribuciones:

### Reglas para Enviar Solicitudes de Extracción (Pull Requests) 🔀

1. Antes de enviar una solicitud de extracción, asegúrate de que tu código esté bien probado y sea compatible con la
   rama principal.

2. Sigue un estilo de código consistente.

3. Si tu contribución agrega nuevas características, proporciona documentación clara sobre cómo utilizar esas
   características.

### Informar Problemas 🐞

Si encuentras errores o problemas en el proyecto, por favor, abre un issue para informarnos. Proporciona detalles claros
sobre el problema, incluyendo pasos para reproducirlo.

### Comunicación 💬

Me encanta escuchar tus ideas y responder tus preguntas. Siempre puedes [contactarme](https://www.linkedin.com/in/saul-echeverri-duque/) para discutir el proyecto o plantear cualquier pregunta que tengas.

¡Espero que te unas a nuestra comunidad de contribuyentes y espero tus valiosas contribuciones!

### ¿Dónde obtener ayuda? 🆘

Si tienes preguntas o necesitas ayuda durante el proceso de contribución, no dudes en [contactarme](https://www.linkedin.com/in/saul-echeverri-duque/) o abrir un issue para obtener asistencia.

¡Espero trabajar contigo en este proyecto y agradecemos tu ayuda o sugerencias para mejorarlo!



## Autor ✒️

¡Hola! Soy **Saul Echeverri Duque** 👨‍💻 , el creador y desarrollador de este proyecto. Permíteme compartir un poco sobre mi
formación y experiencia:

### Formación Académica 📚

- 🎓 Graduado en Ingeniería de Alimentos por la Universidad de Antioquia, Colombia.
- 📖 Titulado en Tecnología en Análisis y Desarrollo de Software por el SENA.

### Trayectoria Profesional 💼

- 👨‍💻 Cuento con más de tres años de experiencia laboral en el campo del desarrollo de software.
- 🌟 Durante mi trayectoria, he tenido el privilegio de trabajar en diversos proyectos tecnológicos, donde he aplicado
  mis conocimientos en programación y análisis.
- 🏢 Actualmente, formo parte de [IAS Software](https://www.ias.com.co/), una empresa de software en Medellín, Colombia,
  donde sigo creciendo profesionalmente y contribuyendo al mundo de la tecnología.

### Pasión por la Programación 🚀

- 💻 Mi viaje en el mundo de la programación comenzó en el 2021, y desde entonces, he estado inmerso en el emocionante
  universo del desarrollo de software.
- 📚 Uno de mis mayores intereses y áreas de enfoque es **Java**, y este proyecto es el resultado de mi deseo de compartir
  conocimientos y experiencias relacionadas con este lenguaje.
- 🤝 Estoy emocionado de colaborar y aprender junto a otros entusiastas de Java.

Estoy agradecido por la oportunidad de compartir este proyecto contigo y espero que te sea útil en tu propio camino de
aprendizaje y desarrollo. Si tienes alguna pregunta, sugerencia o simplemente quieres charlar sobre tecnología, no dudes
en ponerte en contacto conmigo. ¡Disfruta explorando el mundo de Java!

¡Gracias por ser parte de este proyecto! 😊


## Licencia 📄

Este proyecto se basa en el curso **Spring Boot para Principiantes** de **La Tecnologia Avanza (Cristian Ramirez)**  y se
desarrolla con fines educativos y de aprendizaje del framework de Spring Boot. La utilización de los
ejercicios y contenido del proyecto se realiza en concordancia con los derechos de uso permitidos por el autor y su curso.

**Nota Importante**: Este proyecto no se distribuye bajo una licencia de código abierto estándar, ya que está destinado
principalmente para fines personales y educativos. Si deseas utilizar o distribuir el contenido de este proyecto más
allá de los fines educativos personales, asegúrate de obtener los permisos necesarios del autor.

Es importante respetar los derechos de autor y las restricciones legales asociadas con el contenido del curso en el que
se basa este proyecto.


## Expresiones de Gratitud 🎁

Quiero expresar mi más sincero agradecimiento a [Cristian Ramirez](https://www.youtube.com/@latecnologiaavanza/videos),
propietario del canal **La Tecnologia Avanza**, cuya obra ha sido la fuente de inspiración  y aprendizaje fundamental para
este proyecto. Su dedicación a la enseñanza y la claridad de su canal han sido invaluables para mí durante la creación
de este proyecto.

Si encuentras este proyecto útil y te gustaría expresar tu gratitud de alguna manera, aquí hay algunas opciones:

* Comenta a otros sobre este proyecto 📢: Comparte este proyecto con tus amigos, colegas o en tus redes sociales para
  que otros también puedan beneficiarse de él.

* Invita una cerveza 🍺 o un café ☕ a alguien del equipo: Siéntete libre de mostrar tu aprecio por el esfuerzo del
  autor o del único miembro del equipo (yo) comprándoles una bebida virtual.

* Da las gracias públicamente 🤓: Puedes expresar tu agradecimiento públicamente en el repositorio del proyecto, en los
  comentarios, o incluso en tu blog personal si lo deseas.

* **Dona a través de una cuenta bancaria** 💰: Si prefieres hacer una donación en efectivo o mediante transferencia
  bancaria, puedes hacerlo a la siguiente cuenta de ahorros en Bancolombia: 230-1588-1151. Tu generosidad será muy
  apreciada y contribuirá al mantenimiento y mejora de este proyecto.

¡Gracias por ser parte de este viaje de aprendizaje y desarrollo!



---
## Créditos 📜

Este proyecto fue desarrollado con ❤️ por [Saul Echeverri](https://github.com/saulolo) 😊.

Si tienes preguntas, comentarios o sugerencias, no dudes en ponerte en contacto conmigo:

- GitHub: [https://github.com/saulolo](https://github.com/saulolo) 🌐
- Correo Electrónico: [saulolo@gmail.com](saulolo@gmail.com) 📧
- LinkedIn: [https://www.linkedin.com/in/saul-echeverri-duque/](https://www.linkedin.com/in/saul-echeverri-duque/) 💼

---
### METADATOS DEL DOCUMENTO 📄


| Campo                    | Detalles                                                                                                        |
|:-------------------------|:----------------------------------------------------------------------------------------------------------------|
| **Título**               | GUÍA RÁPIDA DEL PROYECTO: BIBLIOTECA SPRING                                                                     |
| **Autor(es)**            | Saul Echeverri                                                                                                  |
| **Versión**              | 1.0.0                                                                                                           |
| **Fecha de Creación**    | 27 de Octubre de 2025                                                                                           |
| **Última Actualización** | 27 de Octubre de 2025                                                                                           |
| **Notas Adicionales**    | Documento base para referencia rápida de las relaciones entre entidades en Spring Boot y despliegue con Docker. |

---

