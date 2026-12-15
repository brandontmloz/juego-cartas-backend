package com.puce.juegocartas.model;

import jakarta.persistence.*;

// Mejora permanente que se compra con Recuerdos en el Libro de Tomás
@Entity
public class MejoraCampanario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String codigo;     // para la lógica, ej: VIDA_EXTRA, ORO_EXTRA, EXVOTO_INICIAL
    private String nombre;
    private String descripcion;
    private int costo;         // en Recuerdos
    private int valor;         // cuánto mejora, ej: +10 de vida

    public MejoraCampanario() {
    }

    public MejoraCampanario(String codigo, String nombre, String descripcion, int costo, int valor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.costo = costo;
        this.valor = valor;
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public int getCosto() { return costo; }
    public void setCosto(int costo) { this.costo = costo; }

    public int getValor() { return valor; }
    public void setValor(int valor) { this.valor = valor; }
}
