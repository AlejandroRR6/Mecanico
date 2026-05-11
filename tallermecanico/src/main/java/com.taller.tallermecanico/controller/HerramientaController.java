package com.taller.tallermecanico.controller;

import com.taller.tallermecanico.model.Herramienta;
import com.taller.tallermecanico.repository.HerramientaRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HerramientaController {

    private final HerramientaRepository
            herramientaRepository;

    public HerramientaController(
            HerramientaRepository
                    herramientaRepository) {

        this.herramientaRepository =
                herramientaRepository;
    }

    @GetMapping("/herramienta/crear")
    public String mostrarFormulario(
            Model model) {

        model.addAttribute(
                "herramienta",
                new Herramienta());

        return "crear-herramienta";
    }

    @PostMapping("/herramienta/guardar")
    public String guardarHerramienta(
            Herramienta herramienta) {

        herramientaRepository
                .guardar(herramienta);

        return "redirect:/herramienta/lista";
    }

    @GetMapping("/herramienta/lista")
    public String listarHerramientas(
            Model model) {

        model.addAttribute(
                "herramientas",

                herramientaRepository.listar());

        return "listar-herramientas";
    }

    @GetMapping("/herramienta/editar/{id}")
    public String editarHerramienta(

            @PathVariable Long id,

            Model model) {

        Herramienta herramienta =

                herramientaRepository
                        .buscarPorId(id);

        if (herramienta == null) {

            return "redirect:/herramienta/lista";
        }

        model.addAttribute(
                "herramienta",
                herramienta);

        return "editar-herramienta";
    }

    @PostMapping("/herramienta/actualizar")
    public String actualizarHerramienta(
            Herramienta herramienta) {

        herramientaRepository
                .actualizar(herramienta);

        return "redirect:/herramienta/lista";
    }

    @GetMapping("/herramienta/eliminar/{id}")
    public String eliminarHerramienta(
            @PathVariable Long id) {

        herramientaRepository
                .eliminar(id);

        return "redirect:/herramienta/lista";
    }
}