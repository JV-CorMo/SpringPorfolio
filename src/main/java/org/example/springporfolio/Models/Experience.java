package org.example.springporfolio.Models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "experiencia")
public class Experience {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;
    private String empresa;
    private String puesto;
    private String descripcion;

    @Column(nullable = false)
    private LocalDate fecha_inicio;

    private LocalDate fecha_fin;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    // ------------------------------- *

    public String getEmpresa( ) {
        return empresa;
    }

    public void setEmpresa( String empresa ) {
        this.empresa = empresa;
    }
    public String getPuesto() {
        return puesto;
    }
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFecha_inicio() {
        return fecha_inicio;
    }
    public void setFecha_inicio(LocalDate fecha_inicio) {
        this.fecha_inicio = fecha_inicio;
    }

    public LocalDate getFecha_fin() {
         return fecha_fin;
    }
    public void setFecha_fin(LocalDate fecha_fin) {
        this.fecha_fin = fecha_fin;
    }

}
