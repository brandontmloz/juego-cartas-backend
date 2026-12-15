package com.puce.juegocartas.model;

import jakarta.persistence.*;

// Carta del juego (ataque, defensa o habilidad)
@Entity
public class Carta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String descripcion;
    private int costoEnergia;

    @Enumerated(EnumType.STRING)
    private TipoCarta tipo;

    @Enumerated(EnumType.STRING)
    private Rareza rareza;

    private int valor;      // daño, bloqueo, etc.
    private int culpa;      // Culpa que suma al jugarla (cartas de Pecado). Negativa = purifica

    @Enumerated(EnumType.STRING)
    private Santo santo;    // santo al que pertenece (puede ser null)
    private String imagen;  // nombre del archivo en assets/cartas, ej: carta_golpe.png

    public Carta() {
    }

    public Carta(String nombre, String descripcion, int costoEnergia, TipoCarta tipo,
                 Rareza rareza, int valor, String imagen) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.costoEnergia = costoEnergia;
        this.tipo = tipo;
        this.rareza = rareza;
        this.valor = valor;
        this.imagen = imagen;
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public int getCostoEnergia() { return costoEnergia; }
    public void setCostoEnergia(int costoEnergia) { this.costoEnergia = costoEnergia; }

    public TipoCarta getTipo() { return tipo; }
    public void setTipo(TipoCarta tipo) { this.tipo = tipo; }

    public Rareza getRareza() { return rareza; }
    public void setRareza(Rareza rareza) { this.rareza = rareza; }

    public int getValor() { return valor; }
    public void setValor(int valor) { this.valor = valor; }

    public int getCulpa() { return culpa; }
    public void setCulpa(int culpa) { this.culpa = culpa; }

    public Santo getSanto() { return santo; }
    public void setSanto(Santo santo) { this.santo = santo; }

    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }
}
