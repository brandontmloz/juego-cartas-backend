package com.puce.juegocartas.model;

// Lo que el enemigo va a hacer en su próximo turno (el jugador lo ve antes de jugar)
public enum IntencionEnemigo {
    ATACAR,      // hace daño
    DEFENDER,    // gana bloqueo
    MALDECIR,    // le suma Culpa al jugador
    FORTALECER   // sube su propio daño
}
