package obligatorio2025.obligatorio_spring_boot.controladores;

import java.security.Principal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.web.SortDefault;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Cliente;
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.OfertaTrabajo;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionNoExiste;
import obligatorio2025.obligatorio_spring_boot.servicios.IServicioAreas;
import obligatorio2025.obligatorio_spring_boot.servicios.IServicioClientes;
import obligatorio2025.obligatorio_spring_boot.servicios.IServicioOfertasTrabajo;
import obligatorio2025.obligatorio_spring_boot.servicios.IServicioPostulaciones;
import obligatorio2025.obligatorio_spring_boot.servicios.IServicioPostulantes;
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Postulante;

@Controller
@RequestMapping("/ofertastrabajo")
public class ControladorOfertasTrabajo {
    
    @Autowired
    private IServicioOfertasTrabajo servicioOfertasTrabajo;

    @Autowired
    private IServicioAreas servicioAreas;
    
    @Autowired
    private IServicioPostulantes servicioPostulantes;

    @Autowired
    private IServicioPostulaciones servicioPostulaciones;
    
    @Autowired
    private IServicioClientes servicioClientes;

    @GetMapping
    public String mostrarIndex(Principal principal, String criterio, Long filtroArea, @RequestParam(defaultValue = "0") int filtroVigencia, @RequestParam(defaultValue = "0") int filtroPostulados, @SortDefault(sort = "id", direction = Direction.DESC) Pageable pageable, Model model) {
        Page<OfertaTrabajo> ofertas = servicioOfertasTrabajo.buscadorDelCliente(criterio, filtroArea, filtroVigencia, filtroPostulados, principal.getName(), pageable);

        model.addAttribute("areas", servicioAreas.listar());
        model.addAttribute("ofertas", ofertas);

        return "ofertas-trabajo/index";
    }

    @GetMapping("/{idOferta}")
    public String mostrarDetalle(Principal principal, @PathVariable Long idOferta, Model model) {
        try {
            if (principal == null || principal instanceof AnonymousAuthenticationToken) {
                throw new ExcepcionBiosWork("Debes ingresar a tu cuenta para poder ver la información de la oferta de trabajo.");
            }
                OfertaTrabajo ofertaTrabajo = servicioOfertasTrabajo.obtener(idOferta);
                if (ofertaTrabajo != null) {
                    if (!ofertaTrabajo.getCliente().getUsuario().equals(principal.getName())) {
                        throw new ExcepcionBiosWork("No tienes permisos para ver los detalles de esta oferta.");
                    }          

                    model.addAttribute("ofertaTrabajo", ofertaTrabajo);
                } else {
                    model.addAttribute("mensaje", "¡ERROR! No se encontró la oferta de trabajo con el id: " + idOferta + ".");
                }

                return "ofertas-trabajo/detalle";            
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
 
            return "ofertas-trabajo/index";
        }
    }

    @GetMapping("/{idOferta}/postulantes")
    public String mostrarPostulantes(Principal principal, @PathVariable Long idOferta, Model model) {
        try {
            if (principal == null || principal instanceof AnonymousAuthenticationToken) {
                throw new ExcepcionBiosWork("Debes ingresar a tu cuenta para poder ver el listado de postulantes de la oferta de trabajo.");
            }
            OfertaTrabajo ofertaTrabajo = servicioOfertasTrabajo.obtener(idOferta);
            if (ofertaTrabajo != null) {
                if (!ofertaTrabajo.getCliente().getUsuario().equals(principal.getName())) {
                    throw new ExcepcionBiosWork("No tienes permisos para ver los postulantes de esta oferta.");
                }                    
                 
                if (ofertaTrabajo.getPostulaciones().size() == 0) {
                    throw new ExcepcionBiosWork("Esta oferta de trabajo aún no tiene postulantes.");
                }

                model.addAttribute("ofertaTrabajo", ofertaTrabajo);
            } else {
                model.addAttribute("mensaje", "¡ERROR! No se encontró la oferta de trabajo con el id: " + idOferta + ".");
            }
            
            return "ofertas-trabajo/listado-postulantes";            
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
 
            return "ofertas-trabajo/index";
        }
    }

    @GetMapping("/{idOferta}/postulantes/{usuario}")
    public String mostrarPerfilPostulante(Principal principal, @PathVariable Long idOferta, @PathVariable String usuario, Model model) {
        try {
            if (principal == null || principal instanceof AnonymousAuthenticationToken) {
                throw new ExcepcionBiosWork("Debes ingresar a tu cuenta para poder ver la información del postulante.");
            }
            OfertaTrabajo ofertaTrabajo = servicioOfertasTrabajo.obtener(idOferta);
            if (ofertaTrabajo != null) {
                if (!ofertaTrabajo.getCliente().getUsuario().equals(principal.getName())) {
                    throw new ExcepcionBiosWork("No tienes permisos para ver los postulantes de esta oferta.");
                }
                
                Postulante postulante = servicioPostulantes.obtener(usuario);
                if (postulante == null) {
                    throw new ExcepcionNoExiste("El postulante no existe.");
                }

                model.addAttribute("postulante", postulante);
                model.addAttribute("ofertaTrabajo", ofertaTrabajo);
            } else {
                model.addAttribute("mensaje", "¡ERROR! No se encontró la oferta de trabajo con el id: " + idOferta + ".");
            }             
            
            return "ofertas-trabajo/detalle-postulante";            
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
 
            return "ofertas-trabajo/index";
        }
    }

    // Ver curriculum
    @GetMapping("/{idOferta}/postulantes/{usuario}/curriculum/ver")
    public ResponseEntity<byte[]> verCurriculum(Principal principal, @PathVariable Long idOferta, @PathVariable String usuario) throws ExcepcionBiosWork {
        try {
            if (principal == null || principal instanceof AnonymousAuthenticationToken) {
                throw new ExcepcionBiosWork("Debes iniciar sesión para acceder al currículum.");
            }

            // Verifico si Cliente es dueño de la oferta y si el Postulante se postuló
            OfertaTrabajo oferta = servicioOfertasTrabajo.obtener(idOferta);
            boolean postulado = servicioPostulaciones.estaPostulado(usuario, idOferta);
            if (!oferta.getCliente().getUsuario().equals(principal.getName()) || !postulado) {
                throw new ExcepcionBiosWork("No tienes permiso para acceder a este currículum.");
            }

            // Obtengo el postulante y su currículum
            Postulante postulante = servicioPostulantes.obtener(usuario);
            byte[] datosCurriculum = postulante.getCurriculum();
            if (datosCurriculum  == null || datosCurriculum.length  == 0) {
                throw new ExcepcionBiosWork("El postulante no tiene currículum cargado.");
            }

            // Devuelvo el PDF
            return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=" + postulante.getCedula() + "_curriculum.pdf")
                .body(datosCurriculum);

        } catch (ExcepcionBiosWork  e) {
            throw new ExcepcionBiosWork("Ocurrió un error al intentar mostrar el currículum.");
        }
    }

    // Descargar curriculum
    @GetMapping("/{idOferta}/postulantes/{usuario}/curriculum/descargar")
    public ResponseEntity<byte[]> descargarCurriculum(Principal principal, @PathVariable Long idOferta, @PathVariable String usuario) throws ExcepcionBiosWork {
        try {
            if (principal == null || principal instanceof AnonymousAuthenticationToken) {
                throw new ExcepcionBiosWork("Debes iniciar sesión para acceder al currículum.");
            }

            // Verifico si Cliente es dueño de la oferta y si el Postulante se postuló
            OfertaTrabajo oferta = servicioOfertasTrabajo.obtener(idOferta);
            boolean postulado = servicioPostulaciones.estaPostulado(usuario, idOferta);
            if (!oferta.getCliente().getUsuario().equals(principal.getName()) || !postulado) {
                throw new ExcepcionBiosWork("No tienes permiso para acceder a este currículum.");
            }

            // Obtengo el postulante y su currículum
            Postulante postulante = servicioPostulantes.obtener(usuario);
            byte[] datosCurriculum = postulante.getCurriculum();
            if (datosCurriculum  == null || datosCurriculum.length  == 0) {
                throw new ExcepcionBiosWork("El postulante no tiene currículum cargado.");
            }

            // Devuelvo el PDF
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + postulante.getCedula() + "_curriculum.pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(datosCurriculum);

        } catch (ExcepcionBiosWork  e) {
            throw new ExcepcionBiosWork("Ocurrió un error al intentar mostrar el currículum.");
        }
    }


    @GetMapping("/agregar")
    public String mostrarAgregar(@ModelAttribute OfertaTrabajo ofertaTrabajo, Model model) {
        model.addAttribute("areas", servicioAreas.listar());

        return "ofertas-trabajo/agregar";
    }

    @PostMapping("/agregar")
    public String procesarAgregar(Principal principal, @ModelAttribute @Valid OfertaTrabajo ofertaTrabajo, BindingResult result, Model model, RedirectAttributes attributes) {
        model.addAttribute("areas", servicioAreas.listar());

        if (result.hasErrors()) {
            System.out.println("Errores en el formulario:");
            result.getAllErrors().forEach(e -> System.out.println(" - " + e.toString()));
            return "ofertas-trabajo/agregar";
        }

        try {
            if (principal == null || principal instanceof AnonymousAuthenticationToken) {
                throw new ExcepcionBiosWork("Debes ingresar a tu cuenta para crear la oferta de trabajo.");
            }
            
            Cliente clienteExistente = servicioClientes.obtener(principal.getName());
            if (clienteExistente == null) {
                throw new ExcepcionNoExiste("No se encontró la información del cliente logueado.");
            }
            ofertaTrabajo.setCliente(clienteExistente);

            servicioOfertasTrabajo.agregar(ofertaTrabajo, principal.getName());

            attributes.addFlashAttribute("mensaje", "Oferta de trabajo agregada con éxito.");

            return "redirect:/ofertastrabajo";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());

            return "ofertas-trabajo/agregar";
        }
    }

    @GetMapping("/modificar")
    public String mostrarModificar(Long idOferta, Model model) {
        model.addAttribute("areas", servicioAreas.listar());

        OfertaTrabajo ofertaTrabajo = servicioOfertasTrabajo.obtener(idOferta);

        if (ofertaTrabajo != null) {
            model.addAttribute("ofertaTrabajo", ofertaTrabajo);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró la oferta de trabajo con el id: " + idOferta + ".");
        }

        return "ofertas-trabajo/modificar";
    }

    @PostMapping("/modificar")
    public String procesarModificar(Principal principal, @ModelAttribute @Valid OfertaTrabajo ofertaTrabajo, BindingResult result, Model model, RedirectAttributes attributes) {
        model.addAttribute("areas", servicioAreas.listar());

        if (result.hasErrors()) {
            return "ofertas-trabajo/modificar";
        }

        try {
            if (principal == null || principal instanceof AnonymousAuthenticationToken) {
                throw new ExcepcionBiosWork("Debes ingresar a tu cuenta para poder modificar la oferta de trabajo.");
            }
            
            Cliente clienteExistente = servicioClientes.obtener(principal.getName());
            if (clienteExistente == null) {
                throw new ExcepcionNoExiste("No se encontró la información del cliente logueado.");
            }
            ofertaTrabajo.setCliente(clienteExistente);
            
            servicioOfertasTrabajo.modificar(ofertaTrabajo, principal.getName());

            attributes.addFlashAttribute("mensaje", "Oferta de trabajo modificada con éxito.");

            return "redirect:/ofertastrabajo";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());

            return "ofertas-trabajo/modificar";
        }
    }
    
    @GetMapping("/eliminar")
    public String mostrarEliminar(Long idOferta, Model model) {
        OfertaTrabajo ofertaTrabajo = servicioOfertasTrabajo.obtener(idOferta);

        if (ofertaTrabajo != null) {
            model.addAttribute("ofertaTrabajo", ofertaTrabajo);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró la oferta de trabajo con el id: " + idOferta + ".");
        }
        
        return "ofertas-trabajo/eliminar";
    }

    @PostMapping("/eliminar")
    public String procesarEliminar(Principal principal, Long idOferta, Model model, RedirectAttributes attributes) {
        try {
            if (principal == null || principal instanceof AnonymousAuthenticationToken) {
                throw new ExcepcionBiosWork("Debes ingresar a tu cuenta para crear la oferta de trabajo.");
            }

            servicioOfertasTrabajo.eliminar(idOferta, principal.getName());            

            attributes.addFlashAttribute("mensaje", "Oferta de trabajo eliminada con éxito.");

            return "redirect:/ofertastrabajo";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());

            return "ofertas-trabajo/eliminar";
        }
    }    
}
