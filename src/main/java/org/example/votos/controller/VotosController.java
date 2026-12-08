package org.example.votos.controller;

import org.example.votos.model.Pelicula;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;

@Controller
public class VotosController {

    private final List<Pelicula> peliculas = new ArrayList<>(List.of(
        new Pelicula("Solo en casa","homeAlone.png"),
        new Pelicula("Grinch","grinch.png"),
        new Pelicula("Polar Express", "polarExpress.png")
    ));

    @GetMapping("/")
    public String inicio(Model model){
    model.addAttribute("peliculas", peliculas);
    return "index";
    }

    @GetMapping("/votar/{id}")
    public String votar(@PathVariable int id){
        if(id>=0 && id <peliculas.size()){
            peliculas.get(id).votar();

        }
        return "redirect:/";
    }
}


