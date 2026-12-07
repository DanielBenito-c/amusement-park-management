# Amusement Park

**English** | [Español](README.es.md)

A Java console application for managing users, consents, parks, zones, attractions, and tickets in an amusement park. Academic project of the **Universidad Politécnica de Madrid (UPM)**.

![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9+-C71A36?logo=apachemaven&logoColor=white)
![JUnit](https://img.shields.io/badge/JUnit-6.1.3-25A162?logo=junit5&logoColor=white)

## Academic context

- **University:** Universidad Politécnica de Madrid (UPM).
- **School:** ETSISI (Escuela Técnica Superior de Ingeniería de Sistemas Informáticos).
- **Degree:** Ingeniería de Software (Software Engineering).
- **Course:** Programación Orientada a Objetos (Object-Oriented Programming).

## Overview

The application starts an interactive CLI with sample data already loaded, and lets you query and create domain entities. It follows a layered architecture —presentation, services, and data— with in-memory repositories and manual dependency injection.

> [!NOTE]
> Repositories are in memory (`HashMap`). Changes are lost on exit, and the sample data is reloaded on every start.

## Architecture

![Architecture diagram](docs/architecture.png)

| Layer | Responsibility |
| --- | --- |
| `configuration` | Startup, dependency injection, and sample data loading (`Seeder`). |
| `presentation` | CLI (`CommandLineInterface`, `Command`, and commands), ANSI-colored view, and error handling. |
| `services` | Business rules and validation for users, consents, parks, zones, attractions, and tickets. |
| `data` | Domain model and repositories, with in-memory implementations based on `GenericRepositoryMap`. |

```
src/main/java/es/upm/poo/
├── App.java
├── configuration/      DependencyInjector, Seeder
├── data/
│   ├── model/          Park, Zone, Attraction, Ticket, Consent, User
│   └── repositories/   interfaces and in-memory implementations (map/)
├── presentation/       ErrorHandler, cli/, view/, exceptions/
└── services/           domain services and VisitCount
```

PlantUML source: [`docs/architecture.puml`](docs/architecture.puml).

## Domain model

![Domain model](docs/parqueAtracciones.png)

- A `Park` is divided into one or more `Zone`s, and each zone groups zero or more `Attraction`s.
- A `Ticket` belongs to a `User` and grants access to a `Park`.
- A `Consent` is associated with a `User` and records its purpose and grant date.

`User` entity detail:

<img src="docs/user.png" alt="User entity detail" width="460">

PlantUML sources: [`docs/parqueAtracciones.puml`](docs/parqueAtracciones.puml) and [`docs/user.puml`](docs/user.puml).

## Requirements

- **JDK 21** or later (set in `pom.xml` through `maven.compiler.release`).
- **Maven 3.9** or later.

## Build and run

Compile and run the tests:

```bash
mvn clean package
```

Start the application from the terminal:

```bash
mvn -q compile exec:java -Dexec.mainClass="es.upm.poo.App"
```

You can also open the project in IntelliJ IDEA and run `es.upm.poo.App#main`.

## CLI usage

Every command uses the format `command#parameter1,parameter2,...`: the command and its parameters are separated by `#`, and parameters are separated from each other by `,`.

> [!IMPORTANT]
> Parameters are positional: required parameters cannot be skipped. Optional parameters can only be provided at the end.

> [!TIP]
> The `help` command lists every available command with its signature and a description.

Examples using the preloaded sample data:

> [!NOTE]
> On startup, `Seeder` loads 5 users, 5 parks with 6 zones in total, 7 attractions, 5 consents, and 5 tickets. Identifiers start at `1`.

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

### Available commands

| Command | Parameters | Description |
| --- | --- | --- |
| `help` | — | Shows the help. |
| `exit` | — | Terminates execution. |
| `create-user` | `name,email,dateOfBirth,gender[,active]` | Creates a user. |
| `find-all-users` | — | Lists all users. |
| `read-user` | `id` | Returns a user by id. |
| `find-user-by-email` | `email` | Returns a user by email. |
| `find-users-by-name` | `name` | Users whose name contains the given text. |
| `find-users-email-by-name` | `name` | Emails of users whose name contains the given text. |
| `delete-user` | `id` | Deletes a user by id. |
| `create-consent` | `userId,source,purpose` | Creates a consent for a user. |
| `create-park` | `name,address,openingTime,closingTime,zoneName,zoneTheme` | Creates a park with an initial zone. |
| `find-all-parks` | — | Lists all parks. |
| `create-zone` | `parkId,name,theme` | Creates a zone in a park. |
| `find-all-zones` | — | Lists all zones. |
| `create-attraction` | `zoneId,name,capacity[,minHeightCm]` | Creates an attraction in a zone. |
| `find-all-attractions` | — | Lists all attractions. |
| `create-ticket` | `userId,parkId,ticketType,price,purchaseDate,validDate` | Creates a ticket for a user and a park. |
| `find-all-tickets` | — | Lists all tickets. |
| `find-tickets-by-user-park-type` | `userName,parkName,ticketType` | Tickets for a user and park with the given type. |
| `find-visits-by-year` | `year` | Visits per email for each user in the given year. |

### Input formats

- Dates: ISO-8601, for example `2026-03-05` (`LocalDate`).
- Times: `HH:mm`, for example `09:30` (`LocalTime`).
- Prices: decimal with a dot, for example `55.00` (`BigDecimal`).
- Enums (case-sensitive):
  - `gender`: `MALE`, `FEMALE`, `NON_BINARY`, `OTHER`, `PREFER_NOT_TO_SAY`.
  - `ticketType`: `STANDARD`, `FAST_PASS`.
  - `purpose`: `BASIC`, `MARKETING`, `ALL`.

## Tests

```bash
mvn test
```

Maven Surefire runs both `*Test` unit tests and `*IT` integration tests. The suite covers the model, repositories, services, commands, CLI, and presentation errors with JUnit Jupiter.

## Documentation

- [`docs/architecture.png`](docs/architecture.png) — layered architecture.
- [`docs/parqueAtracciones.png`](docs/parqueAtracciones.png) — domain model.
- [`docs/user.png`](docs/user.png) — `User` detail.
- [`docs/*.puml`](docs) — PlantUML sources for the diagrams.
- [`AGENTS.md`](AGENTS.md) — repository style and architecture conventions.
