package com.taller.tallermecanico.controller;

import com.taller.tallermecanico.enums.EstadoCertificado;
import com.taller.tallermecanico.model.CertificadoMecanico;
import com.taller.tallermecanico.repository.CertificadoMecanicoRepository;
import com.taller.tallermecanico.repository.MecanicoRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class CertificadoMecanicoController {

    private final CertificadoMecanicoRepository
            certificadoRepository;

    private final MecanicoRepository
            mecanicoRepository;

    public CertificadoMecanicoController(

            CertificadoMecanicoRepository
                    certificadoRepository,

            MecanicoRepository
                    mecanicoRepository) {

        this.certificadoRepository =
                certificadoRepository;

        this.mecanicoRepository =
                mecanicoRepository;
    }

    @GetMapping("/certificado/crear")
    public String mostrarFormulario(
            Model model) {

        model.addAttribute(
                "certificado",
                new CertificadoMecanico());

        model.addAttribute(
                "mecanicos",
                mecanicoRepository.listar());

        model.addAttribute(
                "estados",
                EstadoCertificado.values());

        return "crear-certificado";
    }

    @PostMapping("/certificado/guardar")
    public String guardarCertificado(
            CertificadoMecanico certificado) {

        certificadoRepository
                .guardar(certificado);

        return "redirect:/certificado/lista";
    }

    @GetMapping("/certificado/lista")
    public String listarCertificados(
            Model model) {

        model.addAttribute(
                "certificados",
                certificadoRepository.listar());

        return "listar-certificados";
    }

    @GetMapping("/certificado/editar/{id}")
    public String editarCertificado(
            @PathVariable Long id,
            Model model) {

        CertificadoMecanico certificado =

                certificadoRepository
                        .buscarPorId(id);

        if (certificado == null) {

            model.addAttribute(
                    "error",
                    "Certificado no encontrado");

            return "redirect:/certificado/lista";
        }

        model.addAttribute(
                "certificado",
                certificado);

        model.addAttribute(
                "mecanicos",
                mecanicoRepository.listar());

        model.addAttribute(
                "estados",
                EstadoCertificado.values());

        return "editar-certificado";
    }

    @PostMapping("/certificado/actualizar")
    public String actualizarCertificado(

            CertificadoMecanico certificado) {

        certificadoRepository
                .actualizar(certificado);

        return "redirect:/certificado/lista";
    }

    @GetMapping("/certificado/eliminar/{id}")
    public String eliminarCertificado(
            @PathVariable Long id) {

        certificadoRepository.eliminar(id);

        return "redirect:/certificado/lista";
    }

}