package com.taller.tallermecanico.controller;

import com.taller.tallermecanico.enums.EstadoOrden;
import com.taller.tallermecanico.model.OrdenReparacion;
import com.taller.tallermecanico.repository.MecanicoRepository;
import com.taller.tallermecanico.repository.OrdenReparacionRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class OrdenReparacionController {

    private final OrdenReparacionRepository
            ordenRepository;

    private final MecanicoRepository
            mecanicoRepository;

    public OrdenReparacionController(

            OrdenReparacionRepository
                    ordenRepository,

            MecanicoRepository
                    mecanicoRepository) {

        this.ordenRepository =
                ordenRepository;

        this.mecanicoRepository =
                mecanicoRepository;
    }

    @GetMapping("/orden/crear")
    public String mostrarFormulario(
            Model model) {

        model.addAttribute(
                "orden",
                new OrdenReparacion());

        model.addAttribute(
                "mecanicos",
                mecanicoRepository.listar());

        model.addAttribute(
                "estados",
                EstadoOrden.values());

        return "crear-orden";
    }

    @PostMapping("/orden/guardar")
    public String guardarOrden(
            OrdenReparacion orden) {

        ordenRepository.guardar(orden);

        return "redirect:/orden/lista";
    }

    @GetMapping("/orden/lista")
    public String listarOrdenes(
            Model model) {

        model.addAttribute(
                "ordenes",
                ordenRepository.listar());

        return "listar-ordenes";
    }

    @GetMapping("/orden/mecanico")
    public String listarPorMecanico(

            @RequestParam Long mecanicoId,

            Model model) {

        model.addAttribute(
                "ordenes",

                ordenRepository
                        .listarPorMecanico(
                                mecanicoId));

        return "listar-ordenes";
    }

    @GetMapping("/orden/editar/{id}")
    public String editarOrden(

            @PathVariable Long id,

            Model model) {

        OrdenReparacion orden =

                ordenRepository
                        .buscarPorId(id);

        if (orden == null) {

            return "redirect:/orden/lista";
        }

        model.addAttribute(
                "orden",
                orden);

        model.addAttribute(
                "mecanicos",
                mecanicoRepository.listar());

        model.addAttribute(
                "estados",
                EstadoOrden.values());

        return "editar-orden";
    }

    @PostMapping("/orden/actualizar")
    public String actualizarOrden(
            OrdenReparacion orden) {

        ordenRepository.actualizar(orden);

        return "redirect:/orden/lista";
    }

    @GetMapping("/orden/eliminar/{id}")
    public String eliminarOrden(
            @PathVariable Long id) {

        ordenRepository.eliminar(id);

        return "redirect:/orden/lista";
    }

}

