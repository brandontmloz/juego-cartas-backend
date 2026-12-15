package com.puce.juegocartas.reglas;

// Todos los números del juego en un solo lugar.
// Si algo está muy fácil o muy difícil, se ajusta aquí.
public final class ReglasJuego {

    private ReglasJuego() {
    }

    // Jugador
    public static final int VIDA_INICIAL = 70;
    public static final int ORO_INICIAL = 99;

    // Combate
    public static final int ENERGIA_POR_TURNO = 3;
    public static final int CARTAS_POR_TURNO = 5;
    public static final int CARTA_CAMPANADA = 3;   // la 3ra carta de cada turno hace doble efecto

    // Culpa (riesgo / recompensa)
    public static final int CULPA_MAXIMA = 10;      // al llegar aquí ocurre la Penitencia
    public static final int DANO_PENITENCIA = 10;   // daño que recibe el jugador en la Penitencia
    public static final int CULPA_POR_DANO_EXTRA = 2; // +1 de daño por cada 2 de Culpa

    // Mapa
    public static final int PISOS_POR_ZONA = 10;    // el último piso es el jefe
    public static final int EXVOTOS_PARA_MILAGRO = 3;

    // Nodos
    public static final int CURACION_CONFESIONARIO = 30; // % de la vida máxima

    // Meta-progresión (Campanario)
    public static final int RECUERDOS_POR_PISO = 2;
    public static final int RECUERDOS_POR_JEFE = 25;
}
