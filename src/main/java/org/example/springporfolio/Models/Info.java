package org.example.springporfolio.Models;

import jakarta.persistence.*;

@Entity
@Table(name = "info") // Especificar la tabla.
public class Info {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String descripcion;
    private String email;
    @Column(name = "foto_url")
    private String foto_url;
    private String linkedin;
    private String github;
    private String descripcion_corta;
    private String direccion;
    private String descripcion_contacto;




    public String getDescripcion_contacto( ) {
        return descripcion_contacto;
    }

    public void setDescripcion_contacto( String descripcion_contacto ) {
        this.descripcion_contacto = descripcion_contacto;
    }


    public String getDireccion( ) {
        return direccion;
    }

    public void setDireccion( String direccion ) {
        this.direccion = direccion;
    }


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getFoto_url() {
        return foto_url;
    }
    public void setFoto_url(String foto_url) {
        this.foto_url = foto_url;
    }
    public String getLinkedin() {
        return linkedin;
    }
    public void setLinkedin(String linkedin) {
        this.linkedin = linkedin;
    }
    public String getGithub() {
        return github;
    }
    public void setGithub(String github) {
        this.github = github;
    }

    public String getDescripcion_corta( ) {
        return descripcion_corta;
    }

    public void setDescripcion_corta( String descripcion_corta ) {
        this.descripcion_corta = descripcion_corta;
    }
}
