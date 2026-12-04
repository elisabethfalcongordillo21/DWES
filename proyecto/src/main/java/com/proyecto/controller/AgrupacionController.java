package com.proyecto.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.proyecto.model.Agrupacion;
import com.proyecto.model.Autor;
import com.proyecto.model.Modalidad;
import com.proyecto.repository.AgrupacionRepository;
import com.proyecto.repository.AutorRepository;
import com.proyecto.repository.ModalidadRepository;
import com.proyecto.service.LogService;

@Controller
@RequestMapping("/agrupacion")
public class AgrupacionController {

    @Autowired
    AgrupacionRepository repoAgr;

    @Autowired
    AutorRepository repoAut;

    @Autowired
    ModalidadRepository repoMod;

    @Autowired
    LogService logService;

    // Listado paginado
    @GetMapping
    public String lista(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size, Model model) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("nombre"));
        Page<Agrupacion> agrupaciones = repoAgr.findAll(pageable);

        model.addAttribute("agrupaciones", agrupaciones);
        model.addAttribute("size", size);

        return "agrupacion/lista";
    }

    // Formulario de creación
    @GetMapping("/nuevo")
    public String nuevo(Model model) {

        model.addAttribute("agrupacion", new Agrupacion());
        model.addAttribute("modalidades", repoMod.findAll());

        return "agrupacion/nuevo";
    }

    // Crear agrupación
    @PostMapping("/crear")
    public String crear(@ModelAttribute Agrupacion agrupacion, RedirectAttributes ra) {

        agrupacion.setModalidad(buscarModalidad(agrupacion));
        repoAgr.save(agrupacion);

        logService.registrar("CREAR", "Agrupacion", agrupacion.getNombre());

        ra.addFlashAttribute("success", "La agrupación " + agrupacion.getNombre() + " se ha creado correctamente");

        return "redirect:/agrupacion";
    }

    // Formulario de edición
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        Agrupacion agrupacion = repoAgr.findById(id).orElseThrow();

        model.addAttribute("agrupacion", agrupacion);
        model.addAttribute("modalidades", repoMod.findAll());

        return "agrupacion/editar";
    }

    // Modificar agrupación
    @PostMapping("/modificar")
    public String modificar(@ModelAttribute Agrupacion datos, RedirectAttributes ra) {

        Agrupacion agrupacion = repoAgr.findById(datos.getId()).orElseThrow();

        agrupacion.setNombre(datos.getNombre());
        agrupacion.setDescripcion(datos.getDescripcion());
        agrupacion.setLocalidad(datos.getLocalidad());
        agrupacion.setAnioFundacion(datos.getAnioFundacion());
        agrupacion.setFotoUrl(datos.getFotoUrl());
        agrupacion.setModalidad(buscarModalidad(datos));

        repoAgr.save(agrupacion);

        logService.registrar("MODIFICAR", "Agrupacion", agrupacion.getNombre());

        ra.addFlashAttribute("success", "La agrupación " + agrupacion.getNombre() + " se ha modificado correctamente");

        return "redirect:/agrupacion";
    }

    // Eliminar agrupación
    @GetMapping("/eliminar/{id}")
    @Transactional
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {

        Agrupacion agrupacion = repoAgr.findById(id).orElseThrow();

        if (!agrupacion.getParticipaciones().isEmpty()) {

            ra.addFlashAttribute("error", "No se puede eliminar " + agrupacion.getNombre()
                    + " porque tiene participaciones en concursos");

            return "redirect:/agrupacion";
        }

        for (Autor autor : agrupacion.getAutores()) {
            autor.getAgrupaciones().remove(agrupacion);
        }

        repoAgr.delete(agrupacion);

        logService.registrar("ELIMINAR", "Agrupacion", agrupacion.getNombre());

        ra.addFlashAttribute("success", "La agrupación " + agrupacion.getNombre() + " se ha eliminado");

        return "redirect:/agrupacion";
    }

    // Detalle de la agrupación y sus autores
    @GetMapping("/detalle/{id}")
    public String detalle(@PathVariable Long id, Model model, RedirectAttributes ra) {

        Agrupacion agrupacion = repoAgr.findById(id).orElse(null);

        if (agrupacion == null) {

            ra.addFlashAttribute("error", "La agrupación con id " + id + " no existe");

            return "redirect:/agrupacion";
        }

        model.addAttribute("agrupacion", agrupacion);
        model.addAttribute("autores", repoAut.findByAgrupacionId(id));
        model.addAttribute("disponibles", repoAut.findNoAsociadosA(id));

        return "agrupacion/detalle";
    }

    // Buscar la modalidad seleccionada
    private Modalidad buscarModalidad(Agrupacion agrupacion) {

        if (agrupacion.getModalidad() == null || agrupacion.getModalidad().getId() == null) {
            return null;
        }

        return repoMod.findById(agrupacion.getModalidad().getId()).orElse(null);
    }
}