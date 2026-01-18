package org.example.springporfolio.Models;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "proyectos")
public class Proyect {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String descripcion;
    private String github_url;
    @Column(name = "imagen_url")
    private String imagen_url;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fecha;

    public Proyect() {
        super();
    }

    public Long getId( ) {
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

    public String getDescripcion( ) {
        return descripcion;
    }

    public void setDescripcion( String descripcion ) {
        this.descripcion = descripcion;
    }

    public String getGithub_url( ) {
        return github_url;
    }

    public void setGithub_url( String github_url ) {
        this.github_url = github_url;
    }

    public String getImagen_url( ) {
        return imagen_url;
    }

    public void setImagen_url( String imagen_url ) {
        this.imagen_url = imagen_url;
    }

    public LocalDate getFecha( ) {
        return fecha;
    }

    public void setFecha( LocalDate fecha ) {
        this.fecha = fecha;
    }
}
