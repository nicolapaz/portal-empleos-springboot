package obligatorio2025.obligatorio_spring_boot.controladores;

import java.security.Principal;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.web.SortDefault;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.OfertaTrabajo;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;
import obligatorio2025.obligatorio_spring_boot.servicios.IServicioAreas;
import obligatorio2025.obligatorio_spring_boot.servicios.IServicioOfertasTrabajo;
import obligatorio2025.obligatorio_spring_boot.servicios.IServicioPostulaciones;

@Controller
@RequestMapping("/postulaciones")
public class ControladorPostulaciones {
    
    @Autowired
    private IServicioOfertasTrabajo servicioOfertasTrabajo;

    @Autowired
    private IServicioPostulaciones servicioPostulaciones;

    @Autowired
    private IServicioAreas servicioAreas;

    @GetMapping
    public String mostrarIndex(Principal principal, String criterio, Long filtroArea, @RequestParam(defaultValue = "0") int filtroPostulado, @SortDefault(sort = "id", direction = Direction.DESC) Pageable pageable, Model model) {
        try {
            if (principal == null || principal instanceof AnonymousAuthenticationToken) {
                throw new ExcepcionBiosWork("Debes ingresar a tu cuenta para poder ver las ofertas de trabajo.");
            }
            Page<OfertaTrabajo> ofertas = servicioOfertasTrabajo.buscadorDelPostulante(criterio, filtroArea, filtroPostulado, principal.getName(), pageable);
            
            Set<Long> idsOfertasPostuladas = servicioPostulaciones.obtenerIdsOfertasPostuladas(principal.getName());

            model.addAttribute("areas", servicioAreas.listar());
            model.addAttribute("ofertas", ofertas);
            model.addAttribute("idsOfertasPostuladas", idsOfertasPostuladas);

            return "postulaciones/index";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
 
            return "postulaciones/index";
        }        
    }

    @GetMapping("/{idOferta}")
    public String mostrarDetalle(Principal principal, @PathVariable Long idOferta, Model model) {
        try {
            if (principal == null || principal instanceof AnonymousAuthenticationToken) {
                throw new ExcepcionBiosWork("Debes ingresar a tu cuenta para poder ver la información de la oferta de trabajo.");
            }
                OfertaTrabajo ofertaTrabajo = servicioOfertasTrabajo.obtener(idOferta);
                boolean postulado = servicioPostulaciones.estaPostulado(principal.getName(), idOferta);
                OfertaTrabajo.Postulacion postulacion = servicioPostulaciones.obtener(principal.getName(), idOferta);
                
                if (ofertaTrabajo != null) {
                    model.addAttribute("ofertaTrabajo", ofertaTrabajo);
                    model.addAttribute("postulado", postulado);
                    model.addAttribute("postulacion", postulacion);
                } else {
                    model.addAttribute("mensaje", "¡ERROR! No se encontró la oferta de trabajo con el id: " + idOferta + ".");
                }

                return "postulaciones/detalle";            
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
 
            return "postulaciones/index";
        }
    }

    @GetMapping("/confirmarpostulacion")
    public String mostrarPostulacion(Long idOferta, Model model) {
        OfertaTrabajo ofertaTrabajo = servicioOfertasTrabajo.obtener(idOferta);

        if (ofertaTrabajo != null) {
            model.addAttribute("ofertaTrabajo", ofertaTrabajo);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró la oferta de trabajo con el id " + idOferta + ".");
        }

        return "postulaciones/confirmar";
    }

    @PostMapping("/confirmarpostulacion")
    public String procesarPostulacion(Principal principal, Long idOferta, Model model, RedirectAttributes attributes) {
        try {
            if (principal == null || principal instanceof AnonymousAuthenticationToken) {
                throw new ExcepcionBiosWork("Debes ingresar a tu cuenta para postularte.");
            }
            servicioPostulaciones.registrarPostulacion(idOferta, principal.getName());

            attributes.addFlashAttribute("mensaje", "Postulación generada con éxito.");

            return "redirect:/postulaciones";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());

            return "postulaciones/confirmar";
        }
    }

    @GetMapping("/cancelarpostulacion")
    public String mostrarCancelarPostulacion(Long idOferta, Model model) {
        OfertaTrabajo ofertaTrabajo = servicioOfertasTrabajo.obtener(idOferta);

        if (ofertaTrabajo != null) {
            model.addAttribute("ofertaTrabajo", ofertaTrabajo);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró la oferta de trabajo con el número " + idOferta + ".");
        }

        return "postulaciones/cancelar";
    }

    @PostMapping("/cancelarpostulacion")
    public String procesarCancelarPostulacion(Principal principal, Long idOferta, Model model, RedirectAttributes attributes) {
        try {
            if (principal == null || principal instanceof AnonymousAuthenticationToken) {
                throw new ExcepcionBiosWork("Debes ingresar a tu cuenta para eliminar la postulación.");
            }

            servicioPostulaciones.cancelarPostulacion(idOferta, principal.getName());

            attributes.addFlashAttribute("mensaje", "Postulación cancelada con éxito.");

            return "redirect:/postulaciones";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());

            return "postulaciones/cancelar";
        }
    }
}
