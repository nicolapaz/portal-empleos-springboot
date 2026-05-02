package obligatorio2025.obligatorio_spring_boot.controladores;

import java.io.IOException;
import java.security.Principal;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Postulante;
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.enumerables.Departamento;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;
import obligatorio2025.obligatorio_spring_boot.servicios.IServicioPostulantes;
import obligatorio2025.obligatorio_spring_boot.utilidades.UtilidadesArchivos;

@Controller
@RequestMapping("/miperfil")
public class ControladorMiPerfil {

    @Value("${osb.ruta-fotografias-postulantes}")
    private String rutaFotografiasPostulantes;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private IServicioPostulantes servicioPostulantes;

    @GetMapping("/registrarpostulante")
    public String mostrarRegistrarPostulante(@ModelAttribute Postulante postulante, Model model) {
        model.addAttribute("departamentos", Departamento.values());
        return "mi-perfil/registrar-postulante";
    }

    @PostMapping("/registrarpostulante")
    public String procesarRegistrarPostulante(@ModelAttribute @Valid Postulante postulante, BindingResult result,
            MultipartFile fotografia, @RequestParam("archivoCurriculum") MultipartFile curriculumFile, Model model,
            RedirectAttributes attributes) {
        model.addAttribute("departamentos", Departamento.values());
        if (result.hasErrors()) {
            return "mi-perfil/registrar-postulante";
        }

        try {
            // Validar contraseñas
            if (postulante.getRepetirContrasena() == null || !postulante.getRepetirContrasena().equals(postulante.getContrasena())) {
                throw new ExcepcionBiosWork("Las contraseñas no coinciden.");
            }
            postulante.setContrasena(passwordEncoder.encode(postulante.getContrasena()));

            // Validar curriculum (PDF)
            try {
                UtilidadesArchivos.validarCurriculum(curriculumFile);
                postulante.setCurriculum(curriculumFile.getBytes());
            } catch (ExcepcionBiosWork e) {
                throw new ExcepcionBiosWork("Error: " + e.getMessage());
            } catch (MaxUploadSizeExceededException | IOException e) {
                throw new ExcepcionBiosWork("Error al procesar el archivo del currículum.");
            }

            // Registro postulante
            servicioPostulantes.registrarPostulante(postulante);

            try {
                // Validar y guardar fotografía
                if (fotografia != null && !fotografia.isEmpty()) {
                    UtilidadesArchivos.guardarFotografia(fotografia.getBytes(), rutaFotografiasPostulantes, postulante.getUsuario().toString(), "png");

                    postulante.setTieneFotografia(true);
                    servicioPostulantes.modificar(postulante);
                }
            } catch (MaxUploadSizeExceededException | IOException e) {
                attributes.addFlashAttribute("mensaje", "Postulante registrado. ¡ADVERTENCIA! No se pudo subir la fotografia.");
            }

            attributes.addFlashAttribute("mensaje", "Postulante registrado con éxito.");

            return "redirect:/";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());

            return "mi-perfil/registrar-postulante";
        }
    }

    @GetMapping
    public String mostrarIndex(Principal principal, Model model) {
        model.addAttribute("departamentos", Departamento.values());
        try {
            if (principal == null || principal instanceof AnonymousAuthenticationToken) {
                throw new ExcepcionBiosWork("Debes ingresar a tu cuenta para poder ver tu información.");
            }
 
            Postulante postulante = servicioPostulantes.obtener(principal.getName());
 
            model.addAttribute("postulante", postulante);
            model.addAttribute("contrasenaFalsa", UUID.randomUUID().toString());
            model.addAttribute("departamentos", Departamento.values());
 
            return "mi-perfil/index";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
 
            return "mi-perfil/index";
        }
    }

    @PostMapping
    public String procesarModificar(Principal principal, @ModelAttribute @Valid Postulante postulante, BindingResult result, 
        MultipartFile fotografia, @RequestParam("archivoCurriculum") MultipartFile curriculumFile, String contrasenaFalsa, Model model, RedirectAttributes attributes) {
        model.addAttribute("departamentos", Departamento.values());
        if (result.hasErrors()) {
            model.addAttribute("contrasenaFalsa", UUID.randomUUID().toString());
 
            return "mi-perfil/index";
        }
 
        try {
            if (principal == null || principal instanceof AnonymousAuthenticationToken) {
                throw new ExcepcionBiosWork("Debes ingresar a tu cuenta para poder modificarla.");
            }
            
            // Validar contraseñas
            postulante.setUsuario(principal.getName());
 
            if (postulante.getRepetirContrasena() == null || !postulante.getRepetirContrasena().equals(postulante.getContrasena())) {
                model.addAttribute("contrasenaFalsa", UUID.randomUUID().toString());
 
                throw new ExcepcionBiosWork("Las contraseñas no coinciden.");
            }
 
            Postulante postulanteExistente = servicioPostulantes.obtener(principal.getName());
 
            if (contrasenaFalsa.equals(postulante.getContrasena())) {
                postulante.setContrasena(postulanteExistente.getContrasena());
            } else {
                postulante.setContrasena(passwordEncoder.encode(postulante.getContrasena()));
            }

            // Validar curriculum (PDF)
            try {
                if (!curriculumFile.isEmpty()) {
                    UtilidadesArchivos.validarCurriculum(curriculumFile);
                postulante.setCurriculum(curriculumFile.getBytes());
                } else {
                    postulante.setCurriculum(postulanteExistente.getCurriculum());
                }             
            } catch (ExcepcionBiosWork e) {
                throw new ExcepcionBiosWork("Error: " + e.getMessage());
            } catch (MaxUploadSizeExceededException | IOException e) {
                throw new ExcepcionBiosWork("Error al procesar el archivo del currículum.");
            }
            
            // Modifico postulante
            servicioPostulantes.modificar(postulante);

            try {
                // Validar y guardar fotografía
                if (fotografia != null && !fotografia.isEmpty()) {
                    UtilidadesArchivos.guardarFotografia(fotografia.getBytes(), rutaFotografiasPostulantes, postulante.getUsuario().toString(), "png");

                    postulante.setTieneFotografia(true);
                    servicioPostulantes.modificar(postulante);
                }
            } catch (MaxUploadSizeExceededException | IOException e) {
                attributes.addFlashAttribute("mensaje", "Postulante registrado. ¡ADVERTENCIA! No se pudo subir la fotografia.");
            }

            attributes.addFlashAttribute("mensaje", "Perfil de postulante modificado con éxito.");
 
            return "redirect:/miperfil";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
 
            return "mi-perfil/index";
        }
    }

    @GetMapping("/eliminar")
    public String mostrarEliminar() {
        return "mi-perfil/eliminar";
    }

    @PostMapping("/eliminar")
    public String procesarEliminar(HttpServletRequest request, Model model, RedirectAttributes attributes) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
 
            if (authentication == null || authentication instanceof AnonymousAuthenticationToken) {
                throw new ExcepcionBiosWork("Debes ingresar a tu cuenta para poder eliminarla.");
            }
 
            servicioPostulantes.eliminar(authentication.getName());
            UtilidadesArchivos.eliminarFotografia(rutaFotografiasPostulantes + "/" + authentication.getName().toString() + ".png");
 
            new SecurityContextLogoutHandler().logout(request, null, null);
            SecurityContextHolder.getContext().setAuthentication(null);
 
            attributes.addFlashAttribute("mensaje", "Postulante eliminado con éxito.");
 
            return "redirect:/";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());
 
            return "mi-perfil/eliminar";
        }
    }
}
