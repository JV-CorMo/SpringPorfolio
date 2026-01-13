package org.example.springporfolio.Models;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "proyectos")
public class Proyect {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String descripcion;
    private String githut_url;
    private String imagen_url;
    @Column(nullable = false)
    private LocalDate fecha;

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

    public String getGithut_url( ) {
        return githut_url;
    }

    public void setGithut_url( String githut_url ) {
        this.githut_url = githut_url;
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
