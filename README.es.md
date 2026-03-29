# VideoMiner: Agregador de Contenido de YouTube y Vimeo

VideoMiner es un proyecto para **extraer, procesar y centralizar** información de canales y vídeos de **YouTube** y **Vimeo**. Se apoya en una **arquitectura de microservicios** que consulta las APIs oficiales, transforma los datos y los expone mediante una **API REST**.

---

## Tabla de contenidos
- [Características](#características)
- [Arquitectura](#arquitectura)
- [Requisitos](#requisitos)
- [Configuración](#configuración)
- [Puesta en marcha](#puesta-en-marcha)
- [Documentación de APIs](#documentación-de-apis)
- [Ejemplos de uso](#ejemplos-de-uso)
- [Tecnologías](#tecnologías)
- [Notas y buenas prácticas](#notas-y-buenas-prácticas)
- [Roadmap](#roadmap)
- [Licencia](#licencia)

---

## Características

- **Extracción de datos de canales**: descripción, fecha de creación y listado de vídeos.
- **Detalles de vídeos**: título, descripción, fecha de publicación, comentarios y subtítulos (cuando estén disponibles).
- **Almacenamiento centralizado**: persistencia en base de datos **H2** y consulta/gestión vía **API REST**.
- **Arquitectura modular**: servicios independientes para YouTube y Vimeo que publican datos en el servicio principal.

---

## Arquitectura

El sistema se compone de tres servicios:

1. **VideoMiner-main**  
   Servicio núcleo. Expone la API REST para gestionar y consultar **canales**, **vídeos**, **comentarios** y **subtítulos** almacenados en la base de datos H2.

2. **YoutubeMiner-main**  
   Microservicio que consume la **YouTube Data API**. Localiza canales, obtiene sus vídeos y extrae comentarios y subtítulos, enviándolos después a VideoMiner.

3. **VimeoMiner-main**  
   Microservicio que consume la **Vimeo API**. Realiza funciones equivalentes para la plataforma Vimeo.

**Flujo de trabajo**: YoutubeMiner / VimeoMiner obtienen datos de las plataformas y los publican en VideoMiner, donde quedan persistidos y disponibles para consulta.

---

## Requisitos

- **JDK 17** o superior  
- **Apache Maven**  
- Un **IDE** (IntelliJ IDEA, Eclipse, VS Code) o terminal

---

## Configuración

Cada microservicio puede requerir variables de entorno o propiedades para las credenciales de API y ajustes de red. Ejemplos habituales:

- **YoutubeMiner-main**
  - `YOUTUBE_API_KEY`: clave de YouTube Data API v3.
- **VimeoMiner-main**
  - `VIMEO_ACCESS_TOKEN`: token de acceso OAuth para Vimeo.
- **VideoMiner-main**
  - Ajustes de base de datos H2 y CORS si se consumirá desde un front-end.

Los valores pueden configurarse en:
- `application.yml` / `application.properties`
- Variables de entorno del sistema
- Parámetros `-D` al arrancar Maven/Spring Boot

---

## Puesta en marcha

Clona el repositorio y accede a la carpeta:

```bash
git clone https://github.com/tu_usuario/VideoMiner.git
cd VideoMiner
```

Ejecuta cada servicio en una terminal independiente:

**VideoMiner-main (puerto 8080):**
```bash
cd VideoMiner-main
mvn spring-boot:run
```

**VimeoMiner-main (puerto 8081):**
```bash
cd VideoMiner-main/VimeoMiner-main
mvn spring-boot:run
```

**YoutubeMiner-main (puerto 8082):**
```bash
cd VideoMiner-main/YoutubeMiner-main
mvn spring-boot:run
```

Una vez en ejecución:
- `http://localhost:8080` → VideoMiner
- `http://localhost:8081` → VimeoMiner
- `http://localhost:8082` → YoutubeMiner

---

## Documentación de APIs

La documentación OpenAPI/Swagger está disponible en:

- **VideoMiner API**: `http://localhost:8080/swagger-ui.html`  
- **VimeoMiner API**: `http://localhost:8081/swagger-ui.html`  
- **YoutubeMiner API**: `http://localhost:8082/swagger-ui.html`

---

## Ejemplos de uso

### Añadir un canal de YouTube a VideoMiner

Realiza una petición **POST** contra el microservicio de YouTube para que obtenga los datos y los publique en VideoMiner:

```bash
curl -X POST   http://localhost:8082/api/youtube/v3/channels/{channelId}
```

### Consultar canales almacenados en VideoMiner

```bash
curl -X GET http://localhost:8080/videominer/channels
```

---

## Tecnologías

- **Java 17**
- **Spring Boot 3**
- **Spring Data JPA** + **Hibernate**
- **H2 Database** (en memoria)
- **SpringDoc / Swagger UI** para documentación de API
- **Maven** para la gestión de dependencias y construcción


