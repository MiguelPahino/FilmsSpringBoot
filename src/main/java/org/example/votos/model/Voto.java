package org.example.votos.model;

import jakarta.persistence.*;

@Entity
public class Voto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true)
    private String email;

    @ManyToOne
    private Pelicula pelicula;

    protected Voto() {}

    public Voto(String email, Pelicula pelicula) {
        this.email = email;
        this.pelicula = pelicula;
    }

    public String getEmail() {
        return email;
    }

    public Pelicula getPelicula() {
        return pelicula;
    }
}
