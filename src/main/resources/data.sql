-- =========================================================
-- CENIZA - Datos iniciales del juego (Zona 1: Calles de Ceniza)
-- Se carga solo al arrancar el proyecto.
-- Cada INSERT revisa que el dato no exista, así no se duplica.
-- Para cambiar un número o un texto, edítalo aquí.
-- =========================================================

-- ---------------------------------------------------------
-- CARTAS (25)
-- valor = daño, bloqueo, curación o cantidad, según la carta
-- culpa = Culpa que suma (negativa = la resta). Las de PECADO suman.
-- ---------------------------------------------------------

-- SIN SANTO (las dos primeras forman el mazo inicial: 5 de cada una)
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Golpe de Campana', 'Haz 6 de daño.', 1, 'ATAQUE', 'COMUN', 6, 0, NULL, 'carta_golpe_de_campana.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Golpe de Campana');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Manto Raído', 'Gana 5 de bloqueo.', 1, 'DEFENSA', 'COMUN', 5, 0, NULL, 'carta_manto_raido.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Manto Raído');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Rezo Entrecortado', 'Roba 1 carta. Resta 1 de Culpa.', 0, 'HABILIDAD', 'COMUN', 1, -1, NULL, 'carta_rezo_entrecortado.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Rezo Entrecortado');

-- SAN TIZÓN: fuego y ceniza (daño y Quemadura)
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Brasa Bendita', 'Haz 7 de daño y aplica 2 de Quemadura.', 1, 'ATAQUE', 'COMUN', 7, 0, 'SAN_TIZON', 'carta_brasa_bendita.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Brasa Bendita');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Ceniza en los Ojos', 'Aplica 4 de Quemadura.', 1, 'HABILIDAD', 'COMUN', 4, 0, 'SAN_TIZON', 'carta_ceniza_en_los_ojos.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Ceniza en los Ojos');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Incienso Ardiente', 'Haz 14 de daño.', 2, 'ATAQUE', 'COMUN', 14, 0, 'SAN_TIZON', 'carta_incienso_ardiente.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Incienso Ardiente');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Hoguera de Penitentes', 'PECADO. Haz 20 de daño. Suma 3 de Culpa.', 2, 'ATAQUE', 'POCO_COMUN', 20, 3, 'SAN_TIZON', 'carta_hoguera_de_penitentes.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Hoguera de Penitentes');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Llama Votiva', 'Duplica la Quemadura del enemigo.', 1, 'HABILIDAD', 'POCO_COMUN', 2, 0, 'SAN_TIZON', 'carta_llama_votiva.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Llama Votiva');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Látigo de Ascuas', 'PECADO. Haz 4 de daño dos veces. Suma 1 de Culpa.', 1, 'ATAQUE', 'POCO_COMUN', 4, 1, 'SAN_TIZON', 'carta_latigo_de_ascuas.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Látigo de Ascuas');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Auto de Fe', 'PECADO. Haz 30 de daño. Suma 4 de Culpa.', 3, 'ATAQUE', 'RARA', 30, 4, 'SAN_TIZON', 'carta_auto_de_fe.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Auto de Fe');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Erupción del Taita', 'Haz 10 de daño más 1 por cada punto de Quemadura del enemigo.', 2, 'ATAQUE', 'RARA', 10, 0, 'SAN_TIZON', 'carta_erupcion_del_taita.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Erupción del Taita');

-- SANTA LÁGRIMA: agua y llanto (bloqueo y curación)
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Agua Bendita', 'Gana 8 de bloqueo.', 1, 'DEFENSA', 'COMUN', 8, 0, 'SANTA_LAGRIMA', 'carta_agua_bendita.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Agua Bendita');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Llanto Silencioso', 'Cúrate 4 de vida. Resta 1 de Culpa.', 1, 'HABILIDAD', 'COMUN', 4, -1, 'SANTA_LAGRIMA', 'carta_llanto_silencioso.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Llanto Silencioso');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Velo de Lágrimas', 'Gana 13 de bloqueo.', 2, 'DEFENSA', 'COMUN', 13, 0, 'SANTA_LAGRIMA', 'carta_velo_de_lagrimas.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Velo de Lágrimas');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Procesión de Duelo', 'Gana 6 de bloqueo ahora y 6 más al inicio de tu próximo turno.', 1, 'DEFENSA', 'POCO_COMUN', 6, 0, 'SANTA_LAGRIMA', 'carta_procesion_de_duelo.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Procesión de Duelo');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Confesión', 'Resta 3 de Culpa y gana 9 de bloqueo.', 1, 'HABILIDAD', 'POCO_COMUN', 9, -3, 'SANTA_LAGRIMA', 'carta_confesion.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Confesión');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Lágrima de Sangre', 'PECADO. Cúrate 10 de vida. Suma 2 de Culpa.', 0, 'HABILIDAD', 'POCO_COMUN', 10, 2, 'SANTA_LAGRIMA', 'carta_lagrima_de_sangre.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Lágrima de Sangre');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Diluvio', 'Gana 12 de bloqueo. Este bloqueo no se pierde al terminar el turno.', 2, 'DEFENSA', 'RARA', 12, 0, 'SANTA_LAGRIMA', 'carta_diluvio.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Diluvio');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Santa Inundación', 'Haz daño igual a tu bloqueo actual.', 2, 'ATAQUE', 'RARA', 0, 0, 'SANTA_LAGRIMA', 'carta_santa_inundacion.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Santa Inundación');

-- SAN BADAJO: la campana (combos y Campanada)
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Repique', 'Roba 1 carta. Si es la Campanada, roba 3.', 0, 'HABILIDAD', 'COMUN', 1, 0, 'SAN_BADAJO', 'carta_repique.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Repique');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Eco del Campanario', 'Haz 5 de daño. Si es la Campanada, hace triple efecto.', 1, 'ATAQUE', 'COMUN', 5, 0, 'SAN_BADAJO', 'carta_eco_del_campanario.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Eco del Campanario');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Toque a Difuntos', 'PECADO. Haz 9 de daño. Suma 2 de Culpa, pero si es la Campanada no suma Culpa.', 1, 'ATAQUE', 'POCO_COMUN', 9, 2, 'SAN_BADAJO', 'carta_toque_a_difuntos.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Toque a Difuntos');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Badajo Roto', 'La siguiente carta que juegues será la Campanada.', 1, 'HABILIDAD', 'POCO_COMUN', 1, 0, 'SAN_BADAJO', 'carta_badajo_roto.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Badajo Roto');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Campana Mayor', 'Haz 12 de daño. Roba 1 carta.', 2, 'ATAQUE', 'POCO_COMUN', 12, 0, 'SAN_BADAJO', 'carta_campana_mayor.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Campana Mayor');
INSERT INTO carta (nombre, descripcion, costo_energia, tipo, rareza, valor, culpa, santo, imagen)
SELECT 'Ángelus', 'Gana 2 de energía. Solo se puede jugar una vez por combate.', 1, 'HABILIDAD', 'RARA', 2, 0, 'SAN_BADAJO', 'carta_angelus.png'
WHERE NOT EXISTS (SELECT 1 FROM carta WHERE nombre = 'Ángelus');

-- ---------------------------------------------------------
-- ENEMIGOS DE LAS CALLES DE CENIZA (5 + jefe)
-- ---------------------------------------------------------
INSERT INTO enemigo (nombre, descripcion, vida_maxima, dano, oro_recompensa, es_jefe, zona, imagen)
SELECT 'Hueco Errante', 'Un vecino que lo olvidó todo. Ataca siempre.', 18, 6, 10, FALSE, 'CALLES_DE_CENIZA', 'enemigo_hueco_errante.png'
WHERE NOT EXISTS (SELECT 1 FROM enemigo WHERE nombre = 'Hueco Errante');
INSERT INTO enemigo (nombre, descripcion, vida_maxima, dano, oro_recompensa, es_jefe, zona, imagen)
SELECT 'Monaguillo sin Nombre', 'Alterna: un turno ataca, al siguiente te maldice (+2 Culpa).', 14, 4, 10, FALSE, 'CALLES_DE_CENIZA', 'enemigo_monaguillo_sin_nombre.png'
WHERE NOT EXISTS (SELECT 1 FROM enemigo WHERE nombre = 'Monaguillo sin Nombre');
INSERT INTO enemigo (nombre, descripcion, vida_maxima, dano, oro_recompensa, es_jefe, zona, imagen)
SELECT 'Plañidera de Ceniza', 'Defiende y ataca. Cada 3 turnos llora y se cura 6.', 24, 5, 15, FALSE, 'CALLES_DE_CENIZA', 'enemigo_planidera_de_ceniza.png'
WHERE NOT EXISTS (SELECT 1 FROM enemigo WHERE nombre = 'Plañidera de Ceniza');
INSERT INTO enemigo (nombre, descripcion, vida_maxima, dano, oro_recompensa, es_jefe, zona, imagen)
SELECT 'Pregón Ambulante', 'Cada 2 turnos se fortalece (+2 de daño).', 30, 8, 18, FALSE, 'CALLES_DE_CENIZA', 'enemigo_pregon_ambulante.png'
WHERE NOT EXISTS (SELECT 1 FROM enemigo WHERE nombre = 'Pregón Ambulante');
INSERT INTO enemigo (nombre, descripcion, vida_maxima, dano, oro_recompensa, es_jefe, zona, imagen)
SELECT 'Cofrade del Olvido', 'ÉLITE. Al empezar te maldice (+3 Culpa), luego ataca fuerte.', 48, 10, 35, FALSE, 'CALLES_DE_CENIZA', 'enemigo_cofrade_del_olvido.png'
WHERE NOT EXISTS (SELECT 1 FROM enemigo WHERE nombre = 'Cofrade del Olvido');
INSERT INTO enemigo (nombre, descripcion, vida_maxima, dano, oro_recompensa, es_jefe, zona, imagen)
SELECT 'El Pregonero Mudo', 'JEFE. Toca su tambor: un turno ataca, otro maldice y otro se fortalece. Con la mitad de vida ataca dos veces por turno.', 120, 12, 100, TRUE, 'CALLES_DE_CENIZA', 'enemigo_el_pregonero_mudo.png'
WHERE NOT EXISTS (SELECT 1 FROM enemigo WHERE nombre = 'El Pregonero Mudo');

-- ---------------------------------------------------------
-- EXVOTOS (3 por santo; 3 del mismo santo = Milagro)
-- ---------------------------------------------------------
INSERT INTO reliquia (nombre, efecto, precio, santo, imagen)
SELECT 'Corazón de Plata Quemado', 'Al inicio de cada combate aplica 3 de Quemadura al enemigo.', 150, 'SAN_TIZON', 'reliquia_corazon_de_plata_quemado.png'
WHERE NOT EXISTS (SELECT 1 FROM reliquia WHERE nombre = 'Corazón de Plata Quemado');
INSERT INTO reliquia (nombre, efecto, precio, santo, imagen)
SELECT 'Ojo de Ceniza', 'Tus ataques hacen +1 de daño.', 160, 'SAN_TIZON', 'reliquia_ojo_de_ceniza.png'
WHERE NOT EXISTS (SELECT 1 FROM reliquia WHERE nombre = 'Ojo de Ceniza');
INSERT INTO reliquia (nombre, efecto, precio, santo, imagen)
SELECT 'Vela Negra', 'Cuando sufres la Penitencia, haz 15 de daño al enemigo.', 140, 'SAN_TIZON', 'reliquia_vela_negra.png'
WHERE NOT EXISTS (SELECT 1 FROM reliquia WHERE nombre = 'Vela Negra');
INSERT INTO reliquia (nombre, efecto, precio, santo, imagen)
SELECT 'Lágrima de Cristal', 'Al terminar cada combate cúrate 5 de vida.', 150, 'SANTA_LAGRIMA', 'reliquia_lagrima_de_cristal.png'
WHERE NOT EXISTS (SELECT 1 FROM reliquia WHERE nombre = 'Lágrima de Cristal');
INSERT INTO reliquia (nombre, efecto, precio, santo, imagen)
SELECT 'Manito de Plata', 'Empiezas cada combate con 6 de bloqueo.', 140, 'SANTA_LAGRIMA', 'reliquia_manito_de_plata.png'
WHERE NOT EXISTS (SELECT 1 FROM reliquia WHERE nombre = 'Manito de Plata');
INSERT INTO reliquia (nombre, efecto, precio, santo, imagen)
SELECT 'Rosario de Agua', 'Cada vez que restas Culpa, ganas 3 de bloqueo.', 150, 'SANTA_LAGRIMA', 'reliquia_rosario_de_agua.png'
WHERE NOT EXISTS (SELECT 1 FROM reliquia WHERE nombre = 'Rosario de Agua');
INSERT INTO reliquia (nombre, efecto, precio, santo, imagen)
SELECT 'Campanita de Bautizo', 'Cuando suena la Campanada, roba 1 carta.', 150, 'SAN_BADAJO', 'reliquia_campanita_de_bautizo.png'
WHERE NOT EXISTS (SELECT 1 FROM reliquia WHERE nombre = 'Campanita de Bautizo');
INSERT INTO reliquia (nombre, efecto, precio, santo, imagen)
SELECT 'Lengua de Bronce', 'La Campanada hace triple efecto en vez de doble.', 200, 'SAN_BADAJO', 'reliquia_lengua_de_bronce.png'
WHERE NOT EXISTS (SELECT 1 FROM reliquia WHERE nombre = 'Lengua de Bronce');
INSERT INTO reliquia (nombre, efecto, precio, santo, imagen)
SELECT 'Cuerda del Campanero', 'En el primer turno de cada combate tienes 1 de energía extra.', 160, 'SAN_BADAJO', 'reliquia_cuerda_del_campanero.png'
WHERE NOT EXISTS (SELECT 1 FROM reliquia WHERE nombre = 'Cuerda del Campanero');

-- ---------------------------------------------------------
-- MEJORAS DEL CAMPANARIO (Libro de Tomás, se pagan con Recuerdos)
-- ---------------------------------------------------------
INSERT INTO mejora_campanario (codigo, nombre, descripcion, costo, valor)
SELECT 'VIDA_EXTRA', 'Pan de Tomás', 'Empiezas cada partida con +10 de vida máxima.', 30, 10
WHERE NOT EXISTS (SELECT 1 FROM mejora_campanario WHERE codigo = 'VIDA_EXTRA');
INSERT INTO mejora_campanario (codigo, nombre, descripcion, costo, valor)
SELECT 'ORO_EXTRA', 'Limosna Guardada', 'Empiezas cada partida con +50 de oro.', 25, 50
WHERE NOT EXISTS (SELECT 1 FROM mejora_campanario WHERE codigo = 'ORO_EXTRA');
INSERT INTO mejora_campanario (codigo, nombre, descripcion, costo, valor)
SELECT 'CURACION_EXTRA', 'Agua del Pozo', 'El Confesionario cura 10% más.', 40, 10
WHERE NOT EXISTS (SELECT 1 FROM mejora_campanario WHERE codigo = 'CURACION_EXTRA');
INSERT INTO mejora_campanario (codigo, nombre, descripcion, costo, valor)
SELECT 'CULPA_TOLERANCIA', 'Hábito Remendado', 'Aguantas 2 de Culpa más antes de la Penitencia.', 60, 2
WHERE NOT EXISTS (SELECT 1 FROM mejora_campanario WHERE codigo = 'CULPA_TOLERANCIA');
INSERT INTO mejora_campanario (codigo, nombre, descripcion, costo, valor)
SELECT 'EXVOTO_INICIAL', 'Exvoto Heredado', 'Empiezas cada partida con un exvoto al azar.', 80, 1
WHERE NOT EXISTS (SELECT 1 FROM mejora_campanario WHERE codigo = 'EXVOTO_INICIAL');
INSERT INTO mejora_campanario (codigo, nombre, descripcion, costo, valor)
SELECT 'CARTAS_RARAS', 'Página Recuperada', 'Las cartas raras aparecen más seguido en las recompensas.', 100, 1
WHERE NOT EXISTS (SELECT 1 FROM mejora_campanario WHERE codigo = 'CARTAS_RARAS');

-- ---------------------------------------------------------
-- FRAGMENTOS DE HISTORIA (se desbloquean al morir o al llegar a una zona)
-- ---------------------------------------------------------
INSERT INTO fragmento_historia (orden, titulo, personaje, texto, muertes_requeridas, zona_requerida)
SELECT 1, 'El primer regreso', 'Tomás', 'Otra vez tú. No te asustes: el libro dice que ya has vuelto antes. ¿Cuántas veces? El libro no lo dice. Solo dice tu nombre: Killa.', 0, NULL
WHERE NOT EXISTS (SELECT 1 FROM fragmento_historia WHERE titulo = 'El primer regreso');
INSERT INTO fragmento_historia (orden, titulo, personaje, texto, muertes_requeridas, zona_requerida)
SELECT 2, 'La vendedora de milagros', 'Doña Mercedes', 'Cada exvoto es una promesa que alguien no pudo cumplir. Úsalos bien, mija. Los santos olvidados todavía escuchan, aunque ya nadie les rece.', 1, NULL
WHERE NOT EXISTS (SELECT 1 FROM fragmento_historia WHERE titulo = 'La vendedora de milagros');
INSERT INTO fragmento_historia (orden, titulo, personaje, texto, muertes_requeridas, zona_requerida)
SELECT 3, 'Primera palabra', 'Wawa', '...Ki... lla. (Wawa dice tu nombre por primera vez y sonríe, como si hubiera encontrado algo que había perdido.)', 2, NULL
WHERE NOT EXISTS (SELECT 1 FROM fragmento_historia WHERE titulo = 'Primera palabra');
INSERT INTO fragmento_historia (orden, titulo, personaje, texto, muertes_requeridas, zona_requerida)
SELECT 4, 'Lo que Tomás escribe', 'Tomás', 'Escribo todo porque la ceniza no puede borrar la tinta. Eso creía. Anoche encontré una página en blanco escrita con tu letra.', 3, NULL
WHERE NOT EXISTS (SELECT 1 FROM fragmento_historia WHERE titulo = 'Lo que Tomás escribe');
INSERT INTO fragmento_historia (orden, titulo, personaje, texto, muertes_requeridas, zona_requerida)
SELECT 5, 'Sobre la Culpa', 'Doña Mercedes', 'La Orden dice que olvidar te limpia. Mentira. La culpa no se olvida, se carga. Y quien la carga con valor, pega más fuerte.', 4, NULL
WHERE NOT EXISTS (SELECT 1 FROM fragmento_historia WHERE titulo = 'Sobre la Culpa');
INSERT INTO fragmento_historia (orden, titulo, personaje, texto, muertes_requeridas, zona_requerida)
SELECT 6, 'El tambor', 'Tomás', 'El Pregonero anunciaba las fiestas del valle. Cuando perdió la voz, siguió tocando el tambor para que nadie olvidara la hora. Ahora ya no recuerda por qué lo toca.', 5, NULL
WHERE NOT EXISTS (SELECT 1 FROM fragmento_historia WHERE titulo = 'El tambor');
INSERT INTO fragmento_historia (orden, titulo, personaje, texto, muertes_requeridas, zona_requerida)
SELECT 7, 'Dos palabras', 'Wawa', 'Campana... casa. (Cada vez que te vas, Wawa señala el campanario.)', 6, NULL
WHERE NOT EXISTS (SELECT 1 FROM fragmento_historia WHERE titulo = 'Dos palabras');
INSERT INTO fragmento_historia (orden, titulo, personaje, texto, muertes_requeridas, zona_requerida)
SELECT 8, 'Algo se queda abajo', 'Killa', 'Hoy, al volver, no pude recordar la cara de mi madre. La campana me trae de vuelta, pero algo mío se queda abajo, en la ceniza.', 8, NULL
WHERE NOT EXISTS (SELECT 1 FROM fragmento_historia WHERE titulo = 'Algo se queda abajo');
INSERT INTO fragmento_historia (orden, titulo, personaje, texto, muertes_requeridas, zona_requerida)
SELECT 9, 'Los ojos del Obispo', 'Doña Mercedes', 'Dicen que el Obispo no tiene cara porque se la regaló al volcán. Yo lo vi de joven, mija. Tenía tus mismos ojos.', 0, 'CONVENTO_DE_LAS_LAGRIMAS'
WHERE NOT EXISTS (SELECT 1 FROM fragmento_historia WHERE titulo = 'Los ojos del Obispo');
INSERT INTO fragmento_historia (orden, titulo, personaje, texto, muertes_requeridas, zona_requerida)
SELECT 10, 'Tres palabras', 'Wawa', 'No... te... olvides. (Por primera vez, Wawa te pide algo.)', 12, NULL
WHERE NOT EXISTS (SELECT 1 FROM fragmento_historia WHERE titulo = 'Tres palabras');
