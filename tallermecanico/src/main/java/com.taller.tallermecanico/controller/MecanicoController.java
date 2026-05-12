package com.taller.tallermecanico.controller;

import com.taller.tallermecanico.enums.TipoEspecialidad;
import com.taller.tallermecanico.model.Mecanico;
import com.taller.tallermecanico.repository.MecanicoRepository;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MecanicoController {

    private final MecanicoRepository mecanicoRepository;

    public MecanicoController(MecanicoRepository mecanicoRepository) {
        this.mecanicoRepository = mecanicoRepository;
    }

    @GetMapping("/")
    public String inicio(Model model) {

        model.addAttribute("mensaje",
                "Sistema de Taller Mecánico funcionando");

        return "index";
    }

    @GetMapping("/crear")
    public String mostrarFormulario(Model model) {

        model.addAttribute("mecanico", new Mecanico());

        model.addAttribute("especialidades",
                TipoEspecialidad.values());

        return "crear-mecanico";
    }

    @PostMapping("/guardar")
    public String guardarMecanico(Mecanico mecanico) {

        mecanicoRepository.guardar(mecanico);

        return "redirect:/mecanicos";
    }


    @GetMapping("/editar/{id}")
    public String editarMecanico(@PathVariable Long id,
                                 Model model) {

        Mecanico mecanico =
                mecanicoRepository.buscarPorId(id);

        model.addAttribute("mecanico", mecanico);

        model.addAttribute("especialidades",
                TipoEspecialidad.values());

        return "editar-mecanico";
    }

    @PostMapping("/mecanicos/actualizar")
    public String actualizarMecanico(
            Mecanico mecanico) {

        mecanicoRepository.actualizar(mecanico);

        return "redirect:/mecanicos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarMecanico(@PathVariable Long id) {

        mecanicoRepository.eliminar(id);

        return "redirect:/mecanicos";
    }

    @GetMapping("/buscar")
    public String buscarMecanico(Long id,
                                 Model model) {

        if (id != null) {

            if (id <= 0) {

                model.addAttribute("error",
                        "El ID no puede ser negativo o cero");

                return "buscar-mecanico";
            }

            Mecanico mecanico =
                    mecanicoRepository.buscarPorId(id);

            if (mecanico == null) {

                model.addAttribute("error",
                        "No existe un mecánico con ese ID");

            } else {

                model.addAttribute("mecanico",
                        mecanico);
            }
        }

        return "buscar-mecanico";
    }

    @GetMapping("/mecanicos")
    public String listarMecanicos(

            @RequestParam(defaultValue = "0")
            int pagina,

            Model model) {

        int tamaño = 5;

        model.addAttribute(
                "mecanicos",

                mecanicoRepository
                        .listarPaginados(
                                pagina,
                                tamaño));

        model.addAttribute(
                "paginaActual",
                pagina);

        return "listar-mecanicos";
    }


}