package com.puce.juegocartas.model;

import com.puce.juegocartas.reglas.ReglasJuego;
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
    private int cartasJugadasTurno; // para saber cuándo suena la Campanada

    // Lo que hará el enemigo en su próximo turno (se muestra al jugador)
    @Enumerated(EnumType.STRING)
    private IntencionEnemigo intencionEnemigo;
    private int valorIntencion;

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
        this.cartasJugadasTurno = 0;
    }

    // True si la carta que se va a jugar ahora es la Campanada (doble efecto)
    public boolean tocaCampanada() {
        return cartasJugadasTurno + 1 == ReglasJuego.CARTA_CAMPANADA;
    }

    public void nuevoTurno(int energia) {
        turno++;
        energiaActual = energia;
        bloqueoJugador = 0;
        cartasJugadasTurno = 0;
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

    public int getCartasJugadasTurno() { return cartasJugadasTurno; }
    public void setCartasJugadasTurno(int cartasJugadasTurno) { this.cartasJugadasTurno = cartasJugadasTurno; }

    public IntencionEnemigo getIntencionEnemigo() { return intencionEnemigo; }
    public void setIntencionEnemigo(IntencionEnemigo intencionEnemigo) { this.intencionEnemigo = intencionEnemigo; }

    public int getValorIntencion() { return valorIntencion; }
    public void setValorIntencion(int valorIntencion) { this.valorIntencion = valorIntencion; }

    public Partida getPartida() { return partida; }
    public void setPartida(Partida partida) { this.partida = partida; }

    public Enemigo getEnemigo() { return enemigo; }
    public void setEnemigo(Enemigo enemigo) { this.enemigo = enemigo; }
}
