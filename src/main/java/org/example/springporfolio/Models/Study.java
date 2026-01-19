package org.example.springporfolio.Models;
import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "estudios")
public class Study {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String institucion;
    private String descripcion;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fecha_inicio;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fecha_fin;

    public Study() {
        super();
    }

    public Long getId( ) {
        return id;
    }

    public void setId( Long id ) {
        this.id = id;
    }

    public String getTitulo( ) {
        return titulo;
    }

    public void setTitulo( String titulo ) {
        this.titulo = titulo;
    }

    public String getInstitucion( ) {
        return institucion;
    }

    public void setInstitucion( String institucion ) {
        this.institucion = institucion;
    }

    public String getDescripcion( ) {
        return descripcion;
    }

    public void setDescripcion( String descripcion ) {
        this.descripcion = descripcion;
    }

    public LocalDate getFecha_inicio( ) {
        return fecha_inicio;
    }

    public void setFecha_inicio( LocalDate fecha_inicio ) {
        this.fecha_inicio = fecha_inicio;
    }

    public LocalDate getFecha_fin( ) {
        return fecha_fin;
    }

    public void setFecha_fin( LocalDate fecha_fin ) {
        this.fecha_fin = fecha_fin;
    }
}
