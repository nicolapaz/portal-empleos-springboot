package obligatorio2025.obligatorio_spring_boot.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Cliente;
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.OfertaTrabajo;
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Rol;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionNoExiste;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionYaExiste;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioClientes;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioConsultores;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioOfertasTrabajo;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioPostulantes;
import obligatorio2025.obligatorio_spring_boot.repositorios.especificaciones.EspecificacionesCliente;

@Service
public class ServicioClientes implements IServicioClientes {
    
    @Autowired
    private IRepositorioClientes repositorioClientes;

    @Autowired
    private IRepositorioPostulantes repositorioPostulantes;
    
    @Autowired
    private IRepositorioConsultores repositorioConsultores;

    @Autowired
    private IRepositorioOfertasTrabajo repositorioOfertasTrabajo;

    @Override
    public List<Cliente> listar() {
        return repositorioClientes.findAll();
    }

    @Override
    public List<Cliente> listarActivos() {
        return repositorioClientes.findByActivoTrueOrderByNombre();
    }

    @Override
    public List<Cliente> buscar(String criterio) {
        return repositorioClientes.findAll(EspecificacionesCliente.buscar(criterio));
    }

    @Override
    public Cliente obtener(String usuario) {
        return repositorioClientes.findById(usuario).orElse(null);
    }

    @Override
    public void agregar(Cliente cliente)
            throws ExcepcionBiosWork {

        boolean existeUsuario =
                repositorioConsultores.existsById(cliente.getUsuario()) ||
                repositorioClientes.existsById(cliente.getUsuario()) ||
                repositorioPostulantes.existsById(cliente.getUsuario());
                
        if (existeUsuario) {
            throw new ExcepcionYaExiste("El usuario " + cliente.getUsuario() + " ya existe.");
        }

        // Controlo si el RUT ya está registrado
        Cliente clienteConMismoRUT = repositorioClientes.findByRut(cliente.getRut()).orElse(null);
        if (clienteConMismoRUT != null) {
            throw new ExcepcionYaExiste("Ya existe un cliente registrado con el mismo RUT.");
        }

        cliente.setActivo(true);
        cliente.getRoles().add(new Rol("cliente"));

        repositorioClientes.save(cliente);
    }

    @Override
    public void modificar(Cliente cliente)
            throws ExcepcionBiosWork {
        Cliente clienteExistente = repositorioClientes.findById(cliente.getUsuario()).orElse(null);

        if (clienteExistente == null) {
            throw new ExcepcionNoExiste("El cliente no existe.");
        }

        // Controlo si el RUT ya está registrado en otro cliente
        Cliente clienteConMismoRUT = repositorioClientes.findByRut(cliente.getRut()).orElse(null);
        if (clienteConMismoRUT != null && !clienteConMismoRUT.getUsuario().equals(cliente.getUsuario())) {
            throw new ExcepcionYaExiste("Ya existe otro cliente con el mismo RUT.");
        }

        cliente.setActivo(true);
        cliente.getRoles().clear();

        for (Rol r : clienteExistente.getRoles()) {
            cliente.getRoles().add(r);
        }

        repositorioClientes.save(cliente);
    }

    @Override
    public void eliminar(String usuario)
            throws ExcepcionBiosWork {
        Cliente clienteExistente = repositorioClientes.findById(usuario).orElse(null);

        if (clienteExistente == null) {
            throw new ExcepcionNoExiste("El cliente no existe.");
        }

        if (!clienteExistente.isActivo()) {
            throw new ExcepcionNoExiste("El cliente ya fue dado de baja anteriormente.");
        }

        List<OfertaTrabajo> ofertasTrabajo = repositorioOfertasTrabajo.findByCliente_UsuarioAndCliente_ActivoTrue(usuario);

        if (ofertasTrabajo.size() == 0) {
            repositorioClientes.deleteById(usuario);
        } else {
            clienteExistente.setActivo(false);
            repositorioClientes.save(clienteExistente);
        }
    }
}
