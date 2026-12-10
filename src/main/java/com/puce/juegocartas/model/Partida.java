package com.puce.juegocartas.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Una partida (run) completa
@Entity
public class Partida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int pisoActual;

    @Enumerated(EnumType.STRING)
    private EstadoPartida estado;

    private long semilla; // para que cada partida sea distinta
    private LocalDateTime fechaInicio;

    // Cada partida tiene su propio jugador
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "jugador_id")
    private Jugador jugador;

    // Cartas que el jugador tiene en su mazo
    @ManyToMany
    @JoinTable(name = "partida_mazo",
            joinColumns = @JoinColumn(name = "partida_id"),
            inverseJoinColumns = @JoinColumn(name = "carta_id"))
    private List<Carta> mazo = new ArrayList<>();

    // Reliquias que el jugador ha conseguido
    @ManyToMany
    @JoinTable(name = "partida_reliquias",
            joinColumns = @JoinColumn(name = "partida_id"),
            inverseJoinColumns = @JoinColumn(name = "reliquia_id"))
    private List<Reliquia> reliquias = new ArrayList<>();

    // Casillas del mapa de esta partida
    @OneToMany(mappedBy = "partida", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<NodoMapa> mapa = new ArrayList<>();

    public Partida() {
    }

    public Partida(Jugador jugador, long semilla) {
        this.jugador = jugador;
        this.semilla = semilla;
        this.pisoActual = 0;
        this.estado = EstadoPartida.EN_CURSO;
        this.fechaInicio = LocalDateTime.now();
    }

    // Métodos de ayuda
    public void agregarCarta(Carta carta) {
        mazo.add(carta);
    }

    public void agregarReliquia(Reliquia reliquia) {
        reliquias.add(reliquia);
    }

    public void agregarNodo(NodoMapa nodo) {
        nodo.setPartida(this);
        mapa.add(nodo);
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getPisoActual() { return pisoActual; }
    public void setPisoActual(int pisoActual) { this.pisoActual = pisoActual; }

    public EstadoPartida getEstado() { return estado; }
    public void setEstado(EstadoPartida estado) { this.estado = estado; }

    public long getSemilla() { return semilla; }
    public void setSemilla(long semilla) { this.semilla = semilla; }

    public LocalDateTime getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDateTime fechaInicio) { this.fechaInicio = fechaInicio; }

    public Jugador getJugador() { return jugador; }
    public void setJugador(Jugador jugador) { this.jugador = jugador; }

    public List<Carta> getMazo() { return mazo; }
    public void setMazo(List<Carta> mazo) { this.mazo = mazo; }

    public List<Reliquia> getReliquias() { return reliquias; }
    public void setReliquias(List<Reliquia> reliquias) { this.reliquias = reliquias; }

    public List<NodoMapa> getMapa() { return mapa; }
    public void setMapa(List<NodoMapa> mapa) { this.mapa = mapa; }
}