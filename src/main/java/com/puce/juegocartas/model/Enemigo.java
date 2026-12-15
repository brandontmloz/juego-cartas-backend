package com.puce.juegocartas.model;

import jakarta.persistence.*;

// Enemigo o jefe de un combate
@Entity
public class Enemigo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String descripcion;
    private int vidaMaxima;
    private int dano;
    private int oroRecompensa; // oro que gana el jugador al vencerlo
    private boolean esJefe;

    @Enumerated(EnumType.STRING)
    private Zona zona;         // zona donde aparece
    private String imagen;     // nombre del archivo en assets/enemigos, ej: enemigo_slime.png

    public Enemigo() {
    }

    public Enemigo(String nombre, String descripcion, int vidaMaxima, int dano,
                   int oroRecompensa, boolean esJefe, String imagen) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.vidaMaxima = vidaMaxima;
        this.dano = dano;
        this.oroRecompensa = oroRecompensa;
        this.esJefe = esJefe;
        this.imagen = imagen;
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public int getVidaMaxima() { return vidaMaxima; }
    public void setVidaMaxima(int vidaMaxima) { this.vidaMaxima = vidaMaxima; }

    public int getDano() { return dano; }
    public void setDano(int dano) { this.dano = dano; }

    public int getOroRecompensa() { return oroRecompensa; }
    public void setOroRecompensa(int oroRecompensa) { this.oroRecompensa = oroRecompensa; }

    public boolean isEsJefe() { return esJefe; }
    public void setEsJefe(boolean esJefe) { this.esJefe = esJefe; }

    public Zona getZona() { return zona; }
    public void setZona(Zona zona) { this.zona = zona; }

    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }
}
