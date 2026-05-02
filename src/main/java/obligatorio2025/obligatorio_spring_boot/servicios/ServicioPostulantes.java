package obligatorio2025.obligatorio_spring_boot.servicios;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Postulante;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionNoExiste;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionYaExiste;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioClientes;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioConsultores;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioPostulaciones;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioPostulantes;
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Rol;
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.OfertaTrabajo.Postulacion;

@Service
public class ServicioPostulantes implements IServicioPostulantes {
    
    @Autowired
    private IRepositorioPostulantes repositorioPostulantes;
    
    @Autowired
    private IRepositorioConsultores repositorioConsultores;
    
    @Autowired
    private IRepositorioClientes repositorioClientes;
    
    @Autowired
    private IRepositorioPostulaciones repositorioPostulaciones;

    @Override
    public Postulante obtener(String usuario) {
        return repositorioPostulantes.findById(usuario).orElse(null);
    }

    @Override
    public void registrarPostulante(Postulante postulante)
            throws ExcepcionBiosWork {

        boolean existeUsuario =
                repositorioConsultores.existsById(postulante.getUsuario()) ||
                repositorioClientes.existsById(postulante.getUsuario()) ||
                repositorioPostulantes.existsById(postulante.getUsuario());

        if (existeUsuario) {
            throw new ExcepcionYaExiste("El usuario " + postulante.getUsuario() + " ya existe.");
        }

        // Controlo si la Cédula ya está registrada
        Postulante postulanteConMismaCedula = repositorioPostulantes.findById(postulante.getCedula()).orElse(null);
        if (postulanteConMismaCedula != null) {
            throw new ExcepcionYaExiste("Ya existe un postulante registrado con la misma cédula.");
        }

        // Verifico que sea mayor de edad
        int edad = Period.between(postulante.getFechaNacimiento(), LocalDate.now()).getYears();
        if (edad < 18) {
            throw new ExcepcionBiosWork("Debe ser mayor de edad para registrarse.");
        }

        postulante.setActivo(true);
        postulante.getRoles().add(new Rol("postulante"));

        repositorioPostulantes.save(postulante);
    }

    @Override
    public void modificar(Postulante postulante)
            throws ExcepcionBiosWork {
        Postulante postulanteExistente = repositorioPostulantes.findById(postulante.getUsuario()).orElse(null);

        if (postulanteExistente == null) {
            throw new ExcepcionNoExiste("El postulante no existe");
        }

        // Controlo si la Cédula ya está registrada en otro postulante
        Postulante postulanteConMismaCedula = repositorioPostulantes.findByCedula(postulante.getCedula()).orElse(null);
        if (postulanteConMismaCedula != null && !postulanteConMismaCedula.getUsuario().equals(postulante.getUsuario())) {
            throw new ExcepcionYaExiste("Ya existe otro postulante con la misma cédula.");
        }

        // Verifico que sea mayor de edad
        int edad = Period.between(postulante.getFechaNacimiento(), LocalDate.now()).getYears();
        if (edad < 18) {
            throw new ExcepcionBiosWork("El postulante debe ser mayor de edad.");
        }

        if (!postulante.getTieneFotografia()) {
            postulante.setTieneFotografia(postulanteExistente.getTieneFotografia());
        }

        postulante.setActivo(true);
        postulante.getRoles().clear();

        for (Rol r : postulanteExistente.getRoles()) {
            postulante.getRoles().add(r);
        }

        repositorioPostulantes.save(postulante);
    }

    @Override
    @Transactional
    public void eliminar(String usuario)
            throws ExcepcionBiosWork {
        
        Postulante postulanteExistente = repositorioPostulantes.findById(usuario).orElse(null);

        if (postulanteExistente == null) {
            throw new ExcepcionNoExiste("El postulante no existe.");
        }

        List<Postulacion> postulaciones = repositorioPostulaciones.findByPostulante_Usuario(usuario);
        if (postulaciones.size() > 0) {
            repositorioPostulaciones.deleteByPostulante_Usuario(usuario);
        }

        repositorioPostulantes.deleteById(usuario);
    }            
}