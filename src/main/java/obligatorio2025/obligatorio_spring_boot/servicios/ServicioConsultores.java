package obligatorio2025.obligatorio_spring_boot.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Consultor;
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Rol;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionNoExiste;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionYaExiste;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioClientes;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioConsultores;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioPostulantes;
import obligatorio2025.obligatorio_spring_boot.repositorios.especificaciones.EspecificacionesConsultor;

@Service
public class ServicioConsultores implements IServicioConsultores {
    
    @Autowired
    private IRepositorioConsultores repositorioConsultores;

    @Autowired
    private IRepositorioClientes repositorioClientes;

    @Autowired
    private IRepositorioPostulantes repositorioPostulantes;
    
    @Override
    public List<Consultor> listar() {
        return repositorioConsultores.findAll(Sort.by("nombre"));
    }

    @Override
    public List<Consultor> buscar(String criterio) {
        return repositorioConsultores.findAll(EspecificacionesConsultor.buscar(criterio));
    }

    @Override
    public Consultor obtener(String usuario) {
        return repositorioConsultores.findById(usuario).orElse(null);
    }

    @Override
    public void agregar(Consultor consultor)
            throws ExcepcionBiosWork {
                
        boolean existeUsuario =
                repositorioConsultores.existsById(consultor.getUsuario()) ||
                repositorioClientes.existsById(consultor.getUsuario()) ||
                repositorioPostulantes.existsById(consultor.getUsuario());
                
        if (existeUsuario) {
            throw new ExcepcionYaExiste("El usuario " + consultor.getUsuario() + " ya existe.");
        }

        consultor.setActivo(true);
        consultor.getRoles().add(new Rol("consultor"));

        repositorioConsultores.save(consultor);
    }

    @Override
    public void modificar(Consultor consultor)
            throws ExcepcionBiosWork {
        Consultor consultorExistente = repositorioConsultores.findById(consultor.getUsuario()).orElse(null);

        if (consultorExistente == null) {
            throw new ExcepcionNoExiste("El consultor no existe.");
        }

        consultor.setActivo(true);
        consultor.getRoles().clear();

        for (Rol r : consultorExistente.getRoles()) {
            consultor.getRoles().add(r);
        }

        repositorioConsultores.save(consultor);
    }

    @Override
    public void eliminar(String usuario)
            throws ExcepcionBiosWork {
        Consultor consultorExistente = repositorioConsultores.findById(usuario).orElse(null);

        if (consultorExistente == null) {
            throw new ExcepcionNoExiste("El consultor no existe.");
        }

        repositorioConsultores.deleteById(usuario);
    }
}
