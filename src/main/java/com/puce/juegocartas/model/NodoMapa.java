package com.puce.juegocartas.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

// Casilla del mapa (combate, tienda, descanso, jefe...)
@Entity
public class NodoMapa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int piso;
    private int columna; // posición horizontal en el mapa

    @Enumerated(EnumType.STRING)
    private TipoNodo tipo;

    private boolean visitado;

    // Partida a la que pertenece. @JsonIgnore evita un bucle infinito al devolver JSON
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "partida_id")
    private Partida partida;

    public NodoMapa() {
    }

    public NodoMapa(int piso, int columna, TipoNodo tipo) {
        this.piso = piso;
        this.columna = columna;
        this.tipo = tipo;
        this.visitado = false;
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getPiso() { return piso; }
    public void setPiso(int piso) { this.piso = piso; }

    public int getColumna() { return columna; }
    public void setColumna(int columna) { this.columna = columna; }

    public TipoNodo getTipo() { return tipo; }
    public void setTipo(TipoNodo tipo) { this.tipo = tipo; }

    public boolean isVisitado() { return visitado; }
    public void setVisitado(boolean visitado) { this.visitado = visitado; }

    public Partida getPartida() { return partida; }
    public void setPartida(Partida partida) { this.partida = partida; }
}
