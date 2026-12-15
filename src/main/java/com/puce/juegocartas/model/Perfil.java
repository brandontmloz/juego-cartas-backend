package com.puce.juegocartas.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

// Lo que se guarda entre partidas (como en Hades): al morir no se pierde todo.
@Entity
public class Perfil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String nombre;

    private int recuerdos;   // moneda permanente para el Libro de Tomás
    private int muertes;
    private int victorias;
    private int mejorPiso;

    // Mejoras compradas en el Campanario
    @ManyToMany
    @JoinTable(name = "perfil_mejoras",
            joinColumns = @JoinColumn(name = "perfil_id"),
            inverseJoinColumns = @JoinColumn(name = "mejora_id"))
    private Set<MejoraCampanario> mejoras = new HashSet<>();

    // Partes de la historia que ya desbloqueó
    @ManyToMany
    @JoinTable(name = "perfil_fragmentos",
            joinColumns = @JoinColumn(name = "perfil_id"),
            inverseJoinColumns = @JoinColumn(name = "fragmento_id"))
    private Set<FragmentoHistoria> fragmentosVistos = new HashSet<>();

    public Perfil() {
    }

    public Perfil(String nombre) {
        this.nombre = nombre;
    }

    // Se llama al terminar cada partida
    public void registrarFinDePartida(boolean gano, int pisoAlcanzado, int recuerdosGanados) {
        if (gano) {
            victorias++;
        } else {
            muertes++;
        }
        mejorPiso = Math.max(mejorPiso, pisoAlcanzado);
        recuerdos += recuerdosGanados;
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getRecuerdos() { return recuerdos; }
    public void setRecuerdos(int recuerdos) { this.recuerdos = recuerdos; }

    public int getMuertes() { return muertes; }
    public void setMuertes(int muertes) { this.muertes = muertes; }

    public int getVictorias() { return victorias; }
    public void setVictorias(int victorias) { this.victorias = victorias; }

    public int getMejorPiso() { return mejorPiso; }
    public void setMejorPiso(int mejorPiso) { this.mejorPiso = mejorPiso; }

    public Set<MejoraCampanario> getMejoras() { return mejoras; }
    public void setMejoras(Set<MejoraCampanario> mejoras) { this.mejoras = mejoras; }

    public Set<FragmentoHistoria> getFragmentosVistos() { return fragmentosVistos; }
    public void setFragmentosVistos(Set<FragmentoHistoria> fragmentosVistos) { this.fragmentosVistos = fragmentosVistos; }
}
