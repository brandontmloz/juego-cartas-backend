package com.puce.juegocartas.model;

import jakarta.persistence.*;

// Combate entre el jugador y un enemigo
@Entity
public class Combate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int turno;
    private int energiaActual;
    private int bloqueoJugador;
    private int vidaEnemigo; // vida del enemigo en este combate (el Enemigo guarda solo la vida máxima)
    private boolean terminado;

    @ManyToOne
    @JoinColumn(name = "partida_id")
    private Partida partida;

    @ManyToOne
    @JoinColumn(name = "enemigo_id")
    private Enemigo enemigo;

    public Combate() {
    }

    public Combate(Partida partida, Enemigo enemigo, int vidaEnemigo, int energiaInicial) {
        this.partida = partida;
        this.enemigo = enemigo;
        this.vidaEnemigo = vidaEnemigo;
        this.energiaActual = energiaInicial;
        this.turno = 1;
        this.bloqueoJugador = 0;
        this.terminado = false;
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getTurno() { return turno; }
    public void setTurno(int turno) { this.turno = turno; }

    public int getEnergiaActual() { return energiaActual; }
    public void setEnergiaActual(int energiaActual) { this.energiaActual = energiaActual; }

    public int getBloqueoJugador() { return bloqueoJugador; }
    public void setBloqueoJugador(int bloqueoJugador) { this.bloqueoJugador = bloqueoJugador; }

    public int getVidaEnemigo() { return vidaEnemigo; }
    public void setVidaEnemigo(int vidaEnemigo) { this.vidaEnemigo = vidaEnemigo; }

    public boolean isTerminado() { return terminado; }
    public void setTerminado(boolean terminado) { this.terminado = terminado; }

    public Partida getPartida() { return partida; }
    public void setPartida(Partida partida) { this.partida = partida; }

    public Enemigo getEnemigo() { return enemigo; }
    public void setEnemigo(Enemigo enemigo) { this.enemigo = enemigo; }
}