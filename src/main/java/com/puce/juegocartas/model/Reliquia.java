package com.puce.juegocartas.model;

import jakarta.persistence.*;

// Objeto pasivo que da ventajas durante la partida
@Entity
public class Reliquia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String efecto;   // texto que ve el jugador, ej: "Empiezas cada combate con 5 de bloqueo"
    private int precio;      // costo en oro dentro de la tienda
    private String imagen;   // nombre del archivo en assets/reliquias, ej: reliquia_amuleto.png

    public Reliquia() {
    }

    public Reliquia(String nombre, String efecto, int precio, String imagen) {
        this.nombre = nombre;
        this.efecto = efecto;
        this.precio = precio;
        this.imagen = imagen;
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEfecto() { return efecto; }
    public void setEfecto(String efecto) { this.efecto = efecto; }

    public int getPrecio() { return precio; }
    public void setPrecio(int precio) { this.precio = precio; }

    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }
}