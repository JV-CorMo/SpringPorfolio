package org.example.springporfolio.Models;

import jakarta.persistence.*;

@Entity
@Table(name = "lenguajes")
public class Lenguage {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    @Column(name = "icono_url")
    private String icono_url;

    public Long getId() {
        return id;
    }
    public void setId( Long id ) {
        this.id = id;
    }

    public String getNombre( ) {
        return nombre;
    }

    public void setNombre( String nombre ) {
        this.nombre = nombre;
    }

    public String getIcono_url( ) {
        return icono_url;
    }

    public void setIcono_url( String icon_url ) {
        this.icono_url = icon_url;
    }

}
