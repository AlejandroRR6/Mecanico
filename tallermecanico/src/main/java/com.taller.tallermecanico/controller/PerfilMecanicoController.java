package com.taller.tallermecanico.controller;

import com.taller.tallermecanico.model.PerfilMecanico;
import com.taller.tallermecanico.repository.MecanicoRepository;
import com.taller.tallermecanico.repository.PerfilMecanicoRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PerfilMecanicoController {

    private final PerfilMecanicoRepository perfilRepository;

    private final MecanicoRepository mecanicoRepository;

    public PerfilMecanicoController(
            PerfilMecanicoRepository perfilRepository,
            MecanicoRepository mecanicoRepository) {

        this.perfilRepository = perfilRepository;
        this.mecanicoRepository = mecanicoRepository;
    }

    @GetMapping("/perfil/crear")
    public String mostrarFormulario(Model model) {

        model.addAttribute("perfil",
                new PerfilMecanico());

        model.addAttribute("mecanicos",
                mecanicoRepository.listar());

        return "crear-perfil";
    }

    @PostMapping("/perfil/guardar")
    public String guardarPerfil(
            PerfilMecanico perfil) {

        perfilRepository.guardar(perfil);

        return "redirect:/perfil/lista";
    }

    @GetMapping("/perfil/lista")
    public String listarPerfiles(Model model) {

        model.addAttribute("perfiles",
                perfilRepository.listar());

        return "listar-perfiles";
    }
}