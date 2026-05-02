package obligatorio2025.obligatorio_spring_boot.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Area;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;
import obligatorio2025.obligatorio_spring_boot.servicios.IServicioAreas;

@Controller
@RequestMapping("/areas")
public class ControladorAreas {
    
    @Autowired
    private IServicioAreas servicioAreas;

    @GetMapping
    public String mostrarIndex(String criterio, Model model) {
        List<Area> areas = servicioAreas.buscar(criterio);

        model.addAttribute("areas", areas);

        return "areas/index";
    }

    @GetMapping("/agregar")
    public String mostrarAgregar(@ModelAttribute Area area) {
        return "areas/agregar";
    }

    @PostMapping("/agregar")
    public String procesarAgregar(@ModelAttribute @Valid Area area, BindingResult result, Model model, RedirectAttributes attributes) {
        if (result.hasErrors()) {
            return "areas/agregar";
        }

        try {
            servicioAreas.agregar(area);

            attributes.addFlashAttribute("mensaje", "Area agregada con éxito.");

            return "redirect:/areas";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());

            return "areas/agregar";
        }
    }

    @GetMapping("/{codigo}")
    public String mostrarDetalle(@PathVariable Long codigo, Model model) {
        Area area = servicioAreas.obtener(codigo);

        if (area != null) {
            model.addAttribute("area", area);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró el área con el código " + codigo + ".");
        }

        return "areas/detalle";
    }

    @GetMapping("/modificar")
    public String mostrarModificar(Long codigo, Model model) {
        Area area = servicioAreas.obtener(codigo);

        if (area != null) {
            model.addAttribute("area", area);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró el área con el código " + codigo + ".");
        }

        return "areas/modificar";
    }

    @PostMapping("/modificar")
    public String procesarModificar(@ModelAttribute @Valid Area area, BindingResult result, Model model, RedirectAttributes attributes) {
        if (result.hasErrors()) {
            return "areas/modificar";
        }

        try {
            servicioAreas.modificar(area);

            attributes.addFlashAttribute("mensaje", "Area modificada con éxito.");

            return "redirect:/areas";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());

            return "areas/modificar";
        }
    }

    @GetMapping("/eliminar")
    public String mostrarEliminar(Long codigo, Model model) {
        Area area = servicioAreas.obtener(codigo);

        if (area != null) {
            model.addAttribute("area", area);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró el área con el código " + codigo + ".");
        }

        return "areas/eliminar";
    }

    @PostMapping("/eliminar")
    public String procesarEliminar(Long codigo, Model model, RedirectAttributes attributes) {
        try {
            servicioAreas.eliminar(codigo);

            attributes.addFlashAttribute("mensaje", "Area eliminada con éxito.");

            return "redirect:/areas";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());

            return "areas/eliminar";
        }
    }
}   
