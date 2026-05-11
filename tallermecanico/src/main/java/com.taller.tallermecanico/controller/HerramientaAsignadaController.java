package com.taller.tallermecanico.controller;

import com.taller.tallermecanico.enums.EstadoUso;
import com.taller.tallermecanico.model.HerramientaAsignada;
import com.taller.tallermecanico.repository.HerramientaAsignadaRepository;
import com.taller.tallermecanico.repository.HerramientaRepository;
import com.taller.tallermecanico.repository.MecanicoRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HerramientaAsignadaController {

    private final HerramientaAsignadaRepository
            asignadaRepository;

    private final MecanicoRepository
            mecanicoRepository;

    private final HerramientaRepository
            herramientaRepository;

    public HerramientaAsignadaController(

            HerramientaAsignadaRepository
                    asignadaRepository,

            MecanicoRepository
                    mecanicoRepository,

            HerramientaRepository
                    herramientaRepository) {

        this.asignadaRepository =
                asignadaRepository;

        this.mecanicoRepository =
                mecanicoRepository;

        this.herramientaRepository =
                herramientaRepository;
    }

    @GetMapping("/asignacion/crear")
    public String mostrarFormulario(
            Model model) {

        model.addAttribute(
                "asignacion",
                new HerramientaAsignada());

        model.addAttribute(
                "mecanicos",
                mecanicoRepository.listar());

        model.addAttribute(
                "herramientas",
                herramientaRepository.listar());

        model.addAttribute(
                "estados",
                EstadoUso.values());

        return "crear-asignacion";
    }

    @PostMapping("/asignacion/guardar")
    public String guardarAsignacion(
            HerramientaAsignada asignacion) {

        asignadaRepository
                .guardar(asignacion);

        return "redirect:/asignacion/lista";
    }

    @GetMapping("/asignacion/lista")
    public String listarAsignaciones(
            Model model) {

        model.addAttribute(
                "asignaciones",

                asignadaRepository.listar());

        return "listar-asignaciones";
    }

    @GetMapping("/asignacion/mecanico")
    public String listarPorMecanico(

            @RequestParam Long mecanicoId,

            Model model) {

        model.addAttribute(
                "asignaciones",

                asignadaRepository
                        .listarPorMecanico(
                                mecanicoId));

        return "listar-asignaciones";
    }

    @GetMapping("/asignacion/editar/{id}")
    public String editarAsignacion(

            @PathVariable Long id,

            Model model) {

        HerramientaAsignada asignacion =

                asignadaRepository
                        .buscarPorId(id);

        if (asignacion == null) {

            return "redirect:/asignacion/lista";
        }

        model.addAttribute(
                "asignacion",
                asignacion);

        model.addAttribute(
                "mecanicos",
                mecanicoRepository.listar());

        model.addAttribute(
                "herramientas",
                herramientaRepository.listar());

        model.addAttribute(
                "estados",
                EstadoUso.values());

        return "editar-asignacion";
    }

    @PostMapping("/asignacion/actualizar")
    public String actualizarAsignacion(
            HerramientaAsignada asignacion) {

        asignadaRepository
                .actualizar(asignacion);

        return "redirect:/asignacion/lista";
    }

    @GetMapping("/asignacion/eliminar/{id}")
    public String eliminarAsignacion(
            @PathVariable Long id) {

        asignadaRepository
                .eliminar(id);

        return "redirect:/asignacion/lista";
    }
}