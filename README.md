# Ceniza

Proyecto integrador de **Programación de Back End** (PUCE TEC).

## ¿De qué trata?

**Ceniza** es un juego de cartas *roguelike* con su propio universo: una ciudad colonial andina bajo un volcán cuya ceniza borra los recuerdos.
Juegas como **Killa**, la última campanera, y bajas hacia el cráter armando un mazo de cartas y peleando por turnos contra los Huecos y los jefes de la Orden del Santo Olvido.

Cada partida es distinta. Además, morir sirve: ganas **Recuerdos** para mejoras permanentes y desbloqueas partes de la historia.

Mecánicas propias:
- **Culpa:** cartas de Pecado más fuertes que te pueden castigar.
- **Campanada:** la 3ra carta de cada turno hace doble efecto.
- **Santos olvidados:** junta 3 exvotos del mismo santo para activar su Milagro.

El diseño completo está en [`docs/DISENO.md`](docs/DISENO.md).

## ¿Qué hace el backend?

Toda la lógica del juego está en una API REST hecha con Java y Spring Boot:

- CRUD de cartas, enemigos y exvotos (reliquias)
- Crear y guardar partidas, con perfil permanente del jugador
- Generar el mapa de cada partida
- Manejar el combate: cartas, energía, daño, bloqueo, Culpa, Campanada y turno del enemigo
- Mejoras permanentes y fragmentos de historia

## Tecnologías

- Java 17
- Spring Boot (Web + JPA)
- PostgreSQL (H2 para pruebas rápidas)

## Cómo correrlo

1. En pgAdmin crea una base llamada `ceniza`.
2. Copia `src/main/resources/application-local.properties.ejemplo` como `application-local.properties` y pon tu usuario y contraseña.
3. Corre `JuegoCartasApplication`.

Sin PostgreSQL: `mvn spring-boot:run -Dspring-boot.run.profiles=h2`

## Estructura

```
src/main/java/com/puce/juegocartas/
├── model/        Entidades (Jugador, Partida, Perfil, Carta, Enemigo, Reliquia, Combate...)
├── reglas/       Todos los números del juego (vida, energía, Culpa...)
├── repository/   Acceso a la base de datos
├── service/      Lógica del juego
├── controller/   Endpoints de la API
└── dto/          Datos que entran y salen de la API
```

## Integrantes

- Brandon Lozano — rama `brandon-lozano`
- Ashley Lozano — rama `ashley-lozano`
