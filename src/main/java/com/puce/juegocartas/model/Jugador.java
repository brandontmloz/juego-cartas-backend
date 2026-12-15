package com.puce.juegocartas.model;

import com.puce.juegocartas.reglas.ReglasJuego;
import jakarta.persistence.*;

// Killa, la campanera, dentro de una partida
@Entity
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private int vidaMaxima;
    private int vidaActual;
    private int energiaMaxima = ReglasJuego.ENERGIA_POR_TURNO;
    private int oro;
    private int culpa; // sube con las cartas de Pecado; al llegar al máximo hay Penitencia

    public Jugador() {
    }

    public Jugador(String nombre, int vidaMaxima) {
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.oro = ReglasJuego.ORO_INICIAL;
        this.culpa = 0;
    }

    // Métodos de ayuda para la lógica del juego
    public void recibirDano(int dano) {
        vidaActual = Math.max(0, vidaActual - dano);
    }

    public void curar(int cantidad) {
        vidaActual = Math.min(vidaMaxima, vidaActual + cantidad);
    }

    public boolean estaVivo() {
        return vidaActual > 0;
    }

    // Suma (o resta, si es negativa) Culpa. Devuelve true si se activó la Penitencia.
    public boolean sumarCulpa(int cantidad) {
        culpa = Math.max(0, culpa + cantidad);
        if (culpa >= ReglasJuego.CULPA_MAXIMA) {
            recibirDano(ReglasJuego.DANO_PENITENCIA);
            culpa = 0;
            return true;
        }
        return false;
    }

    // Daño extra que da la Culpa acumulada
    public int danoExtraPorCulpa() {
        return culpa / ReglasJuego.CULPA_POR_DANO_EXTRA;
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getVidaMaxima() { return vidaMaxima; }
    public void setVidaMaxima(int vidaMaxima) { this.vidaMaxima = vidaMaxima; }

    public int getVidaActual() { return vidaActual; }
    public void setVidaActual(int vidaActual) { this.vidaActual = vidaActual; }

    public int getEnergiaMaxima() { return energiaMaxima; }
    public void setEnergiaMaxima(int energiaMaxima) { this.energiaMaxima = energiaMaxima; }

    public int getOro() { return oro; }
    public void setOro(int oro) { this.oro = oro; }

    public int getCulpa() { return culpa; }
    public void setCulpa(int culpa) { this.culpa = culpa; }
}
