package obligatorio2025.obligatorio_spring_boot.controladores;

import java.util.List;
import java.util.UUID;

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
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Consultor;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;
import obligatorio2025.obligatorio_spring_boot.servicios.IServicioConsultores;

@Controller
@RequestMapping("/consultores")
public class ControladorConsultores {
    
    @Autowired
    private IServicioConsultores servicioConsultores;

    @GetMapping
    public String mostrarIndex(String criterio, Model model) {
        List<Consultor> consultores = servicioConsultores.buscar(criterio);

        model.addAttribute("consultores", consultores);

        return "consultores/index";
    }

    @GetMapping("/agregar")
    public String mostrarAgregar(@ModelAttribute Consultor consultor) {
        return "consultores/agregar";
    }

    @PostMapping("/agregar")
    public String procesarAgregar(@ModelAttribute @Valid Consultor consultor, BindingResult result, Model model, RedirectAttributes attributes) {
        if (result.hasErrors()) {
            return "consultores/agregar";
        }

        try {
            servicioConsultores.agregar(consultor);

            attributes.addFlashAttribute("mensaje", "Consultor agregado con éxito.");

            return "redirect:/consultores";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());

            return "consultores/agregar";
        }
    }

    @GetMapping("/{usuario}")
    public String mostrarDetalle(@PathVariable String usuario, Model model) {
        Consultor consultor = servicioConsultores.obtener(usuario);

        if (consultor != null) {
            model.addAttribute("consultor", consultor);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró el consultor con el usuario " + usuario + ".");
        }

        return "consultores/detalle";
    }

    @GetMapping("/modificar")
    public String mostrarModificar(String usuario, Model model) {
        Consultor consultor = servicioConsultores.obtener(usuario);

        if (consultor != null) {
            model.addAttribute("consultor", consultor);
            model.addAttribute("contrasenaFalsa", UUID.randomUUID().toString());
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró el consultor con el usuario " + usuario + ".");
        }

        return "consultores/modificar";
    }

    @PostMapping("/modificar")
    public String procesarModificar(@ModelAttribute @Valid Consultor consultor, BindingResult result, String contrasenaFalsa, Model model, RedirectAttributes attributes) {
        if (result.hasErrors()) {
            model.addAttribute("contrasenaFalsa", UUID.randomUUID().toString());

            return "consultores/modificar";
        }

        Consultor consultorEnBD = servicioConsultores.obtener(consultor.getUsuario());
        try {
            if (contrasenaFalsa.equals(consultor.getContrasena())) {
                consultor.setContrasena(consultorEnBD.getContrasena());
            }
            servicioConsultores.modificar(consultor);

            attributes.addFlashAttribute("mensaje", "Consultor modificado con éxito.");

            return "redirect:/consultores";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());

            return "consultores/modificar";
        }
    }

    @GetMapping("/eliminar")
    public String mostrarEliminar(String usuario, Model model) {
        Consultor consultor = servicioConsultores.obtener(usuario);

        if (consultor != null) {
            model.addAttribute("consultor", consultor);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró el consultor con el usuario " + usuario + ".");
        }

        return "consultores/eliminar";
    }

    @PostMapping("/eliminar")
    public String procesarEliminar(String usuario, Model model, RedirectAttributes attributes) {
        try {
            servicioConsultores.eliminar(usuario);

            attributes.addFlashAttribute("mensaje", "Consultor eliminado con éxito.");

            return "redirect:/consultores";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());

            return "consultores/eliminar";
        }
    }
}
