package org.example.votos.controller;

import org.example.votos.model.Pelicula;
import org.example.votos.model.Voto;
import org.example.votos.repository.PeliculaRepository;
import org.example.votos.repository.VotoRepository;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class VotosController {

    private PeliculaRepository peliculaRepository;
    private VotoRepository votoRepository;

    public VotosController(PeliculaRepository peliculaRepository, VotoRepository votoRepository) {
        this.peliculaRepository = peliculaRepository;
        this.votoRepository = votoRepository;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void cargarPeliculas() {
        if (peliculaRepository.count() == 0) {
            peliculaRepository.save(new Pelicula("Solo en casa", "homeAlone.png"));
            peliculaRepository.save(new Pelicula("Grinch", "grinch.png"));
            peliculaRepository.save(new Pelicula("Polar Express", "polarExpress.png"));
        }
    }

    @GetMapping("/")
    public String inicio(Model model){
    model.addAttribute("peliculas", peliculaRepository.findAll());
    return "index";
    }

    @PostMapping("/votar")
    public String votar(@RequestParam Long id, @RequestParam String email) {

        if(votoRepository.existsByEmail(email)) {
            return  "redirect:/";
        }

        Pelicula peli = peliculaRepository.findById(id).orElseThrow();
        peli.votar();
        peliculaRepository.save(peli);
        votoRepository.save(new Voto(email, peli));

        return "redirect:/";
    }
}


