# Parque de Atracciones

[English](README.md) | **Español**

Aplicación de consola en Java para gestionar usuarios, consentimientos, parques, zonas, atracciones y tickets de un parque de atracciones. Proyecto académico de la **Universidad Politécnica de Madrid (UPM)**.

![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9+-C71A36?logo=apachemaven&logoColor=white)
![JUnit](https://img.shields.io/badge/JUnit-6.1.3-25A162?logo=junit5&logoColor=white)

## Contexto académico

- **Universidad:** Universidad Politécnica de Madrid (UPM).
- **Centro:** ETSISI (Escuela Técnica Superior de Ingeniería de Sistemas Informáticos).
- **Grado:** Ingeniería de Software.
- **Asignatura:** Programación Orientada a Objetos.

## Descripción

La aplicación arranca una CLI interactiva con datos de ejemplo ya cargados y permite consultar y crear las entidades del dominio. Sigue una arquitectura por capas —presentación, servicios y datos— con repositorios en memoria e inyección de dependencias manual.

> [!NOTE]
> Los repositorios son en memoria (`HashMap`). Los cambios se pierden al salir y los datos de ejemplo se vuelven a cargar en cada arranque.

## Arquitectura

![Diagrama de arquitectura](docs/architecture.png)

| Capa | Responsabilidad |
| --- | --- |
| `configuration` | Arranque, inyección de dependencias y carga de datos de ejemplo (`Seeder`). |
| `presentation` | CLI (`CommandLineInterface`, `Command` y comandos), vista con colores ANSI y manejo de errores. |
| `services` | Reglas de negocio y validaciones: usuarios, consentimientos, parques, zonas, atracciones y tickets. |
| `data` | Modelo de dominio y repositorios, con implementaciones en memoria sobre `GenericRepositoryMap`. |

```
src/main/java/es/upm/poo/
├── App.java
├── configuration/      DependencyInjector, Seeder
├── data/
│   ├── model/          Park, Zone, Attraction, Ticket, Consent, User
│   └── repositories/   interfaces e implementaciones en memoria (map/)
├── presentation/       ErrorHandler, cli/, view/, exceptions/
└── services/           servicios de dominio y VisitCount
```

Fuente PlantUML: [`docs/architecture.puml`](docs/architecture.puml).

## Modelo de dominio

![Modelo de dominio](docs/parqueAtracciones.png)

- Un `Park` se divide en una o más `Zone`, y cada zona agrupa cero o más `Attraction`.
- Un `Ticket` pertenece a un `User` y da acceso a un `Park`.
- Un `Consent` se asocia a un `User` y registra su finalidad y fecha de otorgamiento.

Detalle de la entidad `User`:

<img src="docs/user.png" alt="Detalle de la entidad User" width="460">

Fuentes PlantUML: [`docs/parqueAtracciones.puml`](docs/parqueAtracciones.puml) y [`docs/user.puml`](docs/user.puml).

## Requisitos

- **JDK 21** o superior (configurado en `pom.xml` mediante `maven.compiler.release`).
- **Maven 3.9** o superior.

## Compilación y ejecución

Compilar y ejecutar los tests:

```bash
mvn clean package
```

Arrancar la aplicación desde la terminal:

```bash
mvn -q compile exec:java -Dexec.mainClass="es.upm.poo.App"
```

También puedes abrir el proyecto en IntelliJ IDEA y ejecutar `es.upm.poo.App#main`.

## Uso de la CLI

Cada orden tiene el formato `comando#parametro1,parametro2,...`: el comando y sus parámetros se separan con `#`, y los parámetros entre sí con `,`.

> [!IMPORTANT]
> Los parámetros son posicionales: no se pueden omitir los obligatorios intermedios. Los opcionales solo pueden indicarse al final.

> [!TIP]
> El comando `help` muestra todos los comandos disponibles con su firma y una descripción.

Ejemplos con los datos de ejemplo precargados:

> [!NOTE]
> Al arrancar, `Seeder` carga 5 usuarios, 5 parques con 6 zonas en total, 7 atracciones, 5 consentimientos y 5 tickets. Los identificadores empiezan en `1`.

```text
help
find-all-users
read-user#1
find-user-by-email#alice.johnson@upm.es
find-users-by-name#Alice
create-user#Lucia Gomez,lucia.gomez@upm.es,2001-05-20,FEMALE,true
create-park#Parque Madrid,Madrid,10:00,20:00,Aventura,Adventure
create-zone#1,New Land,Future
create-attraction#1,Orbita,120,110
create-ticket#1,1,STANDARD,55.00,2026-03-01,2026-03-05
create-consent#1,web,BASIC
find-tickets-by-user-park-type#Alice Johnson,Magic Kingdom,STANDARD
find-visits-by-year#2026
exit
```

### Comandos disponibles

| Comando | Parámetros | Descripción |
| --- | --- | --- |
| `help` | — | Muestra la ayuda. |
| `exit` | — | Termina la ejecución. |
| `create-user` | `name,email,dateOfBirth,gender[,active]` | Crea un usuario. |
| `find-all-users` | — | Lista todos los usuarios. |
| `read-user` | `id` | Devuelve un usuario por su id. |
| `find-user-by-email` | `email` | Devuelve un usuario por su email. |
| `find-users-by-name` | `name` | Usuarios cuyo nombre contiene el texto indicado. |
| `find-users-email-by-name` | `name` | Emails de los usuarios cuyo nombre contiene el texto indicado. |
| `delete-user` | `id` | Borra un usuario por su id. |
| `create-consent` | `userId,source,purpose` | Crea un consentimiento para un usuario. |
| `create-park` | `name,address,openingTime,closingTime,zoneName,zoneTheme` | Crea un parque con una zona inicial. |
| `find-all-parks` | — | Lista todos los parques. |
| `create-zone` | `parkId,name,theme` | Crea una zona en un parque. |
| `find-all-zones` | — | Lista todas las zonas. |
| `create-attraction` | `zoneId,name,capacity[,minHeightCm]` | Crea una atracción en una zona. |
| `find-all-attractions` | — | Lista todas las atracciones. |
| `create-ticket` | `userId,parkId,ticketType,price,purchaseDate,validDate` | Crea un ticket para un usuario y un parque. |
| `find-all-tickets` | — | Lista todos los tickets. |
| `find-tickets-by-user-park-type` | `userName,parkName,ticketType` | Tickets de un usuario y parque con el tipo indicado. |
| `find-visits-by-year` | `year` | Visitas por email de cada usuario en el año indicado. |

### Formatos de entrada

- Fechas: ISO-8601, por ejemplo `2026-03-05` (`LocalDate`).
- Horas: `HH:mm`, por ejemplo `09:30` (`LocalTime`).
- Precios: decimal con punto, por ejemplo `55.00` (`BigDecimal`).
- Enumerados (sensibles a mayúsculas):
  - `gender`: `MALE`, `FEMALE`, `NON_BINARY`, `OTHER`, `PREFER_NOT_TO_SAY`.
  - `ticketType`: `STANDARD`, `FAST_PASS`.
  - `purpose`: `BASIC`, `MARKETING`, `ALL`.

## Tests

```bash
mvn test
```

Maven Surefire ejecuta tanto las pruebas unitarias `*Test` como las de integración `*IT`. La suite cubre modelo, repositorios, servicios, comandos, CLI y errores de presentación con JUnit Jupiter.

## Documentación

- [`docs/architecture.png`](docs/architecture.png) — arquitectura por capas.
- [`docs/parqueAtracciones.png`](docs/parqueAtracciones.png) — modelo de dominio.
- [`docs/user.png`](docs/user.png) — detalle de `User`.
- [`docs/*.puml`](docs) — fuentes PlantUML de los diagramas.
- [`AGENTS.md`](AGENTS.md) — convenciones de estilo y arquitectura del repositorio.
