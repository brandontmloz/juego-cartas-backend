package com.puce.juegocartas.model;

import jakarta.persistence.*;

// Un pedazo de la historia que se desbloquea al morir o al vencer jefes
@Entity
public class FragmentoHistoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int orden;             // en qué orden se cuentan
    private String titulo;
    private String personaje;      // quién habla: Tomás, Doña Mercedes, Wawa...

    @Column(length = 2000)
    private String texto;

    private int muertesRequeridas; // se desbloquea con esta cantidad de muertes

    @Enumerated(EnumType.STRING)
    private Zona zonaRequerida;    // o al llegar a esta zona (puede ser null)

    public FragmentoHistoria() {
    }

    public FragmentoHistoria(int orden, String titulo, String personaje, String texto,
                             int muertesRequeridas, Zona zonaRequerida) {
        this.orden = orden;
        this.titulo = titulo;
        this.personaje = personaje;
        this.texto = texto;
        this.muertesRequeridas = muertesRequeridas;
        this.zonaRequerida = zonaRequerida;
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getOrden() { return orden; }
    public void setOrden(int orden) { this.orden = orden; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getPersonaje() { return personaje; }
    public void setPersonaje(String personaje) { this.personaje = personaje; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    public int getMuertesRequeridas() { return muertesRequeridas; }
    public void setMuertesRequeridas(int muertesRequeridas) { this.muertesRequeridas = muertesRequeridas; }

    public Zona getZonaRequerida() { return zonaRequerida; }
    public void setZonaRequerida(Zona zonaRequerida) { this.zonaRequerida = zonaRequerida; }
}
