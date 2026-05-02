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
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Cliente;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;
import obligatorio2025.obligatorio_spring_boot.servicios.IServicioClientes;

@Controller
@RequestMapping("/clientes")
public class ControladorClientes {
    
    @Autowired
    private IServicioClientes servicioClientes;

    @GetMapping
    public String mostrarIndex(String criterio, Model model) {
        List<Cliente> clientes = servicioClientes.buscar(criterio);

        model.addAttribute("clientes", clientes);

        return "clientes/index";
    }

    @GetMapping("/agregar")
    public String mostrarAgregar(@ModelAttribute Cliente cliente) {
        return "clientes/agregar";
    }

    @PostMapping("/agregar")
    public String procesarAgregar(@ModelAttribute @Valid Cliente cliente, BindingResult result, Model model, RedirectAttributes attributes) {
        if (result.hasErrors()) {
            return "clientes/agregar";
        }

        try {
            servicioClientes.agregar(cliente);

            attributes.addFlashAttribute("mensaje", "Cliente agregado con éxito.");

            return "redirect:/clientes";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());

            return "clientes/agregar";
        }
    }

    @GetMapping("/{usuario}")
    public String mostrarDetalle(@PathVariable String usuario, Model model) {
        Cliente cliente = servicioClientes.obtener(usuario);

        if (cliente != null) {
            model.addAttribute("cliente", cliente);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró el cliente con el usuario " + usuario + ".");
        }

        return "clientes/detalle";
    }

    @GetMapping("/modificar")
    public String mostrarModificar(String usuario, Model model) {
        Cliente cliente = servicioClientes.obtener(usuario);

        if (cliente != null) {
            model.addAttribute("cliente", cliente);
            model.addAttribute("contrasenaFalsa", UUID.randomUUID().toString());
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró el cliente con el usuario " + usuario + ".");
        }

        return "clientes/modificar";
    }

    @PostMapping("/modificar")
    public String procesarModificar(@ModelAttribute @Valid Cliente cliente, BindingResult result, String contrasenaFalsa, Model model, RedirectAttributes attributes) {
        if (result.hasErrors()) {
            model.addAttribute("contrasenaFalsa", UUID.randomUUID().toString());

            return "clientes/modificar";
        }

        Cliente clienteEnBD = servicioClientes.obtener(cliente.getUsuario());
        try {
            if (contrasenaFalsa.equals(cliente.getContrasena())) {
                cliente.setContrasena(clienteEnBD.getContrasena());
            }
            servicioClientes.modificar(cliente);

            attributes.addFlashAttribute("mensaje", "Cliente modificado con éxito.");

            return "redirect:/clientes";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());

            return "clientes/modificar";
        }
    }

    @GetMapping("/eliminar")
    public String mostrarEliminar(String usuario, Model model) {
        Cliente cliente = servicioClientes.obtener(usuario);

        if (cliente != null) {
            model.addAttribute("cliente", cliente);
        } else {
            model.addAttribute("mensaje", "¡ERROR! No se encontró el cliente con el usuario " + usuario + ".");
        }

        return "clientes/eliminar";
    }

    @PostMapping("/eliminar")
    public String procesarEliminar(String usuario, Model model, RedirectAttributes attributes) {
        try {
            servicioClientes.eliminar(usuario);

            attributes.addFlashAttribute("mensaje", "Cliente eliminado con éxito.");

            return "redirect:/clientes";
        } catch (ExcepcionBiosWork e) {
            model.addAttribute("mensaje", "¡ERROR! " + e.getMessage());

            return "clientes/eliminar";
        }
    }
}
