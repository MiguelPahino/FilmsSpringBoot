package org.example.votos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String imagen;
    private int votos = 0;

    public Pelicula() {}

    public Pelicula(String titulo, String imagen) {
        this.titulo = titulo;
        this.imagen = imagen;
        this.votos = 0;
    }

    public void votar(){
        this.votos++;
    }

    public Long getId() {return this.id;}

    public String getTitulo() {return this.titulo;}

    public String getImagen() {return this.imagen;}

    public int getVotos() {return this.votos;}
}
