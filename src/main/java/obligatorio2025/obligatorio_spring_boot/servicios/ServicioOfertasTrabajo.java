package obligatorio2025.obligatorio_spring_boot.servicios;

import java.time.LocalDateTime;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Cliente;
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.OfertaTrabajo;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionNoExiste;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioClientes;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioOfertasTrabajo;
import obligatorio2025.obligatorio_spring_boot.repositorios.especificaciones.EspecificacionesOfertaTrabajo;

@Service
public class ServicioOfertasTrabajo implements IServicioOfertasTrabajo {
    
    @Autowired
    private IRepositorioOfertasTrabajo repositorioOfertasTrabajo;

    @Autowired
    private IRepositorioClientes repositorioClientes;
  

    @Override
    public OfertaTrabajo obtener(Long id) {
        return repositorioOfertasTrabajo.findById(id).orElse(null);
    }

    @Override
    public Page<OfertaTrabajo> listarVigentes(Pageable pageable) {
        return repositorioOfertasTrabajo.findByFechaCierreAfterAndCliente_ActivoTrue(LocalDateTime.now(), pageable);
    }

    @Override
    public Page<OfertaTrabajo> buscadorDelCliente(String criterio, Long filtroArea, int filtroVigencia, int filtroPostulados, String usuario, Pageable pageable) {
        return repositorioOfertasTrabajo.findAll(EspecificacionesOfertaTrabajo.buscarYFiltrarCliente(criterio, filtroArea, filtroVigencia, filtroPostulados, usuario), pageable);
    }
    
    @Override
    public Page<OfertaTrabajo> buscadorDelPostulante(String criterio, Long filtroArea, int filtroPostulado, String usuarioPostulante, Pageable pageable) {
        return repositorioOfertasTrabajo.findAll(EspecificacionesOfertaTrabajo.buscarYFiltrarPostulante(criterio, filtroArea, filtroPostulado, usuarioPostulante), pageable);
    }


    @Override
    public void agregar(OfertaTrabajo ofertaTrabajo, String usuarioCliente)
            throws ExcepcionBiosWork {
        Cliente clienteLogueado = repositorioClientes.findById(usuarioCliente).orElseThrow(() -> new ExcepcionNoExiste("Cliente logueado no encontrado."));
        
        if (!clienteLogueado.isActivo()) {
            throw new ExcepcionNoExiste("El Cliente logueado no está activo y no puede publicar ofertas de trabajo.");
        }
        
        ofertaTrabajo.setCliente(clienteLogueado);
        ofertaTrabajo.setFechaPublicacion(LocalDateTime.now());

        if (ofertaTrabajo.getFechaCierre().isBefore(ofertaTrabajo.getFechaPublicacion())) {
            throw new ExcepcionBiosWork("La fecha de cierre debe ser posterior a la fecha de publicación.");
        }   
        
        repositorioOfertasTrabajo.save(ofertaTrabajo);
    }

    @Override
    public void modificar(OfertaTrabajo ofertaTrabajo, String usuarioCliente)
            throws ExcepcionBiosWork {
        Cliente clienteLogueado = repositorioClientes.findById(usuarioCliente).orElseThrow(() -> new ExcepcionNoExiste("Cliente logueado no encontrado."));

        OfertaTrabajo ofertaExistente = repositorioOfertasTrabajo.findById(ofertaTrabajo.getId()).orElseThrow(() -> new ExcepcionNoExiste("La oferta de trabajo que se intenta modificar no existe."));

        if (!ofertaExistente.getCliente().getUsuario().equals(usuarioCliente)) {
            throw new ExcepcionBiosWork("Acceso denegado - Solo el cliente que creó la oferta de trabajo puede modificarla.");
        }

        if (!clienteLogueado.isActivo()) {
            throw new ExcepcionNoExiste("El cliente debe estar activo para modificar la oferta de trabajo.");
        }

        if (ofertaTrabajo.getFechaCierre().isBefore(ofertaExistente.getFechaPublicacion())) {
            throw new ExcepcionBiosWork("La fecha de cierre debe ser posterior a la fecha de publicación.");
        }

        ofertaTrabajo.setFechaPublicacion(ofertaExistente.getFechaPublicacion());
        ofertaTrabajo.setPostulaciones(ofertaExistente.getPostulaciones());; 

        repositorioOfertasTrabajo.save(ofertaTrabajo);
    }

    @Override
    @Transactional
    public void eliminar(Long id, String usuarioCliente) 
            throws ExcepcionBiosWork {
        Cliente clienteLogueado = repositorioClientes.findById(usuarioCliente).orElseThrow(() -> new ExcepcionNoExiste("Cliente logueado no encontrado."));

        OfertaTrabajo ofertaExistente = repositorioOfertasTrabajo.findById(id).orElseThrow(() -> new ExcepcionNoExiste("La oferta de trabajo que se intenta eliminar no existe."));

        if (!ofertaExistente.getCliente().getUsuario().equals(usuarioCliente)) {
            throw new ExcepcionBiosWork("Acceso denegado - Solo el cliente que creó la oferta de trabajo puede eliminarla.");
        }

        if (!clienteLogueado.isActivo()) {
            throw new ExcepcionNoExiste("El cliente debe estar activo para eliminar la oferta de trabajo.");
        }

        repositorioOfertasTrabajo.delete(ofertaExistente);
    }
}