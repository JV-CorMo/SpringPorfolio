package org.example.springporfolio.Models;

import jakarta.persistence.*;

@Entity
@Table(name = "lenguajes")
public class Lenguage {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String icon_url;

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

    public String getIcon_url( ) {
        return icon_url;
    }

    public void setIcon_url( String icon_url ) {
        this.icon_url = icon_url;
    }

}
