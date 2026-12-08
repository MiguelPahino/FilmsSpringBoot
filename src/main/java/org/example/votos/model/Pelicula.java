package org.example.votos.model;

public class Pelicula {
    private final String titulo;
    private final String imagen;
    private int votos;

    public Pelicula(String titulo, String imagen) {
        this.titulo = titulo;
        this.imagen = imagen;
        this.votos = 0;
    }

    public Pelicula(String titulo, String imagen, int votos) {
        this.titulo = titulo;
        this.imagen = imagen;
        this.votos = votos;
    }

    public void votar(){
        this.votos++;
    }

    public String getTitulo() {return this.titulo;}

    public String getImagen() {return this.imagen;}

    public int getVotos() {return this.votos;}
}
