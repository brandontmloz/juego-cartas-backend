# CENIZA — Documento de diseño

> Juego de cartas roguelike. Toma lo mejor de tres juegos:
> - **Slay the Spire:** mazo, mapa con caminos, enemigos que muestran su intención.
> - **Blasphemous:** mundo religioso y oscuro, culpa y penitencia, exvotos.
> - **Hades:** cada muerte cuenta. La historia avanza al morir y hay mejoras permanentes en una base.
>
> Lo nuestro: un mundo barroco andino, la **Culpa** como apuesta y la **Campanada** como ritmo.

---

## 1. La historia

**El valle de Quitzal** es una ciudad colonial de iglesias doradas y calles de piedra, construida a los pies del volcán **Taita Urcu**.

Cada cien años el volcán *exhala* la **Ceniza Gris**. Quien la respira empieza a olvidar: primero los nombres, luego las caras y al final quién es. Los que lo olvidan todo se vuelven **Huecos**, cuerpos que caminan sin recuerdos.

La **Orden del Santo Olvido** enseña que olvidar es sagrado: *sin memoria no hay pecado*. Su líder, **el Obispo sin Rostro**, construyó una catedral dentro del cráter y alimenta al volcán con los recuerdos robados de la ciudad.

**Killa** es la campanera del último campanario que sigue en pie. Su campana tiene un don: cuando suena, la gente recuerda por un momento. Killa baja cada noche hacia el cráter para detener al Obispo.

Cuando cae, la campana la trae de vuelta al campanario (**así se explica el bucle de partidas**). Pero cada vez que la campana la regresa, Killa pierde un recuerdo propio.

**El giro (se descubre poco a poco):** el Obispo sin Rostro es una Killa del futuro que volvió tantas veces que se olvidó de sí misma. Para el **final verdadero** hay que reunir todos los fragmentos de historia y elegir romper el bucle.

### El Campanario (la base, como la Casa de Hades)

| Personaje | Qué hace |
| --- | --- |
| **Tomás, el sacristán** | No recuerda nada, pero lo anota todo en su libro. En **el Libro de Tomás** se compran mejoras permanentes con Recuerdos. |
| **Doña Mercedes** | Vende exvotos y cuenta la historia de los santos. |
| **Wawa** | Una niña Hueca que Killa rescató. Recupera una palabra en cada partida; su historia es el corazón emocional del juego. |

### Las zonas

| Zona | Ambiente | Jefe |
| --- | --- | --- |
| 1. Calles de Ceniza | Ciudad colonial cubierta de ceniza, procesiones de Huecos | **El Pregonero Mudo** |
| 2. Convento de las Lágrimas | Monjas que lloran agua bendita, claustros inundados | **Sor Ausencia** |
| 3. Catedral del Cráter | Oro fundido, lava y campanas rotas | **El Obispo sin Rostro** |

**Versión mínima para entregar:** zona 1 completa. Las zonas 2 y 3 se hacen solo si alcanza el tiempo.

---

## 2. Cómo se juega

### Combate (base tipo Slay the Spire)
- Killa empieza con **70 de vida** y un mazo de 10 cartas.
- Cada turno: **3 de energía** y se roban **5 cartas**.
- Cada carta cuesta energía: hace **daño** (ataque), da **bloqueo** (defensa) o tiene un **efecto** (habilidad).
- El bloqueo se pierde al terminar el turno.
- El enemigo muestra su **intención** antes de actuar: atacar, defender, maldecir (te suma Culpa) o fortalecerse.

### Mecánica 1 — La Culpa (inspirada en Blasphemous)
- Algunas cartas son de **Pecado**: son más fuertes, pero suman **Culpa**.
- La Culpa te hace más fuerte: **+1 de daño por cada 2 de Culpa**.
- Si llegas a **10 de Culpa** ocurre la **Penitencia**: recibes 10 de daño y la Culpa vuelve a 0.
- Algunas cartas **purifican** (restan Culpa).

> Esto hace el juego adictivo: siempre te preguntas *"¿me arriesgo un poco más?"*

### Mecánica 2 — La Campanada (ritmo)
- **La 3ra carta que juegas en cada turno suena con la campana y hace doble efecto.**
- Eso obliga a pensar el orden: ¿qué carta guardo para el tercer lugar?
- Algunos exvotos y cartas de San Badajo cambian o mejoran la Campanada.

### Mecánica 3 — Los Santos olvidados (inspirada en las bendiciones de Hades)
Cartas y exvotos pueden pertenecer a un santo. **Si juntas 3 exvotos del mismo santo se activa su Milagro**, un poder muy fuerte.

| Santo | Estilo | Milagro (idea) |
| --- | --- | --- |
| **San Tizón** | Fuego y ceniza: daño y quemadura | Tus ataques queman al enemigo cada turno |
| **Santa Lágrima** | Agua y llanto: bloqueo y curación | El bloqueo que te sobra al final del turno te cura |
| **San Badajo** | La campana: combos y robar cartas | La Campanada suena en la 2da y en la 3ra carta |

En cada partida tienes que decidir a qué santo seguir. Así cada partida es distinta.

### El mapa
- 10 pisos por zona; el último es el jefe.
- Tipos de casilla: **Combate, Élite, Tienda, Confesionario, Altar, Evento, Jefe.**
- **Confesionario:** eliges entre curar 30% de vida **o** limpiar toda tu Culpa.
- **Altar:** eliges 1 de 3 exvotos de un santo.

### Al ganar un combate
- Eliges 1 de 3 cartas nuevas (o ninguna) y ganas oro.

### Mecánica 4 — Morir sirve (inspirada en Hades)
- Al terminar una partida, ganes o pierdas, recibes **Recuerdos**: 2 por cada piso y 25 por cada jefe.
- En el **Libro de Tomás** se gastan en mejoras permanentes, por ejemplo: +10 de vida, +50 de oro inicial, empezar con un exvoto o desbloquear cartas nuevas.
- Cada muerte desbloquea **fragmentos de historia**: nuevos diálogos con Tomás, Mercedes y Wawa.

### Extra (si sobra tiempo) — Votos de Penitencia
Después de ganar por primera vez, el jugador puede activar dificultades extra para ganar más Recuerdos (como el *Heat* de Hades). Por ejemplo: enemigos con +20% de vida, o empezar con 3 de Culpa.

---

## 3. Del diseño al código

| En el juego | En el backend |
| --- | --- |
| Killa en una partida | `Jugador` (vida, energía, oro, **culpa**) |
| Partida | `Partida` (zona, piso, mazo, exvotos, mapa, recuerdos ganados) |
| Lo que se guarda entre partidas | `Perfil` (recuerdos, muertes, victorias, mejoras, fragmentos vistos) |
| Libro de Tomás | `MejoraCampanario` |
| Diálogos e historia | `FragmentoHistoria` |
| Cartas | `Carta` (tipo, rareza, **culpa**, **santo**, imagen) |
| Exvotos | `Reliquia` (efecto, precio, **santo**, imagen) |
| Enemigos y jefes | `Enemigo` (zona, vida, daño, oro, imagen) |
| Combate | `Combate` (turno, energía, bloqueo, **intención del enemigo**, cartas jugadas para la Campanada) |
| Todos los números del juego | `reglas/ReglasJuego.java` |

---

## 4. Lo que le toca a Ashley (contenido)

1. **Cartas:** 25 cartas para la zona 1. Unas 8 de San Tizón, 8 de Santa Lágrima, 6 de San Badajo y 3 sin santo. Al menos 5 deben ser de Pecado.
2. **Enemigos:** 5 de las Calles de Ceniza más El Pregonero Mudo, cada uno con su patrón de intenciones.
3. **Exvotos:** 9 en total, 3 por santo.
4. **Mejoras del Campanario:** unas 6.
5. **Fragmentos de historia:** unos 10 diálogos cortos para las primeras muertes.
6. **Estilo visual:** paleta gris ceniza, dorado barroco y rojo vino; un boceto del marco de las cartas.

Todo esto después se pasa a `data.sql`.
