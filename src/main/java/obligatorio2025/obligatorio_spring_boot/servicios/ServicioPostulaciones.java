package obligatorio2025.obligatorio_spring_boot.servicios;

import java.time.LocalDateTime;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.OfertaTrabajo;
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Postulante;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionNoExiste;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioOfertasTrabajo;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioPostulaciones;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioPostulantes;

@Service
public class ServicioPostulaciones implements IServicioPostulaciones {

    @Autowired
    private IRepositorioOfertasTrabajo repositorioOfertasTrabajo;

    @Autowired
    private IRepositorioPostulaciones repositorioPostulaciones;

    @Autowired
    private IRepositorioPostulantes repositorioPostulantes;

    @Override
    @Transactional
    public void registrarPostulacion(Long idOferta, String usuarioPostulante) throws ExcepcionBiosWork {
        if (idOferta == null || usuarioPostulante == null || usuarioPostulante.isBlank()) {
            throw new ExcepcionBiosWork("Datos inválidos para la postulación.");
        }

        OfertaTrabajo ofertaExistente = repositorioOfertasTrabajo.findById(idOferta).orElseThrow(() -> new ExcepcionNoExiste("La oferta de trabajo no existe."));
        Postulante postulanteExistente = repositorioPostulantes.findById(usuarioPostulante).orElseThrow(() -> new ExcepcionNoExiste("El postulante no existe."));

        // Valido que la oferta se encuentre vigente
        if (ofertaExistente.getFechaCierre().isBefore(LocalDateTime.now())) {
            throw new ExcepcionNoExiste("La oferta ya no se encuentra vigente.");
        }

        // Validacion de vacantes
        if (ofertaExistente.getPuestosVacantes() == 0) {
            throw new ExcepcionBiosWork("No hay vacantes disponibles para esta oferta.");
        }

        // Verifico si el postulante ya se ha postulado a esta oferta
        boolean yaPostulado = ofertaExistente.getPostulaciones().stream().anyMatch(p -> p.getPostulante().getUsuario().equals(usuarioPostulante));
        if (yaPostulado) {
            throw new ExcepcionBiosWork("Ya te has postulado a esta oferta de trabajo.");
        }

        // Valido limite de 3 postulaciones activas por postulante
        int postulacionesActivas = repositorioPostulaciones.countByPostulante_UsuarioAndOfertaTrabajo_FechaCierreAfter(usuarioPostulante, LocalDateTime.now());
        if (postulacionesActivas >= 3) {
            throw new ExcepcionBiosWork("Solo puedes tener un máximo de 3 postulaciones activas.");
        }

        // Registro la postulación
        OfertaTrabajo.Postulacion nuevaPostulacion = new OfertaTrabajo.Postulacion();
        nuevaPostulacion.setClave(new OfertaTrabajo.ClavePostulacion(idOferta, usuarioPostulante));
        nuevaPostulacion.setOfertaTrabajo(ofertaExistente);
        nuevaPostulacion.setPostulante(postulanteExistente);
        nuevaPostulacion.setFechaPostulacion(LocalDateTime.now());

        repositorioPostulaciones.save(nuevaPostulacion);
    }

    @Override
    public void cancelarPostulacion(Long idOferta, String usuarioPostulante) throws ExcepcionBiosWork {
        if (idOferta == null || usuarioPostulante == null || usuarioPostulante.isBlank()) {
            throw new ExcepcionBiosWork("Datos inválidos para la eliminacion de la postulación.");
        }
        repositorioOfertasTrabajo.findById(idOferta).orElseThrow(() -> new ExcepcionNoExiste("La oferta de trabajo no existe."));
        repositorioPostulantes.findById(usuarioPostulante).orElseThrow(() -> new ExcepcionNoExiste("El postulante no existe."));
        
        OfertaTrabajo.ClavePostulacion clavePostulacion = new OfertaTrabajo.ClavePostulacion(idOferta, usuarioPostulante);
        OfertaTrabajo.Postulacion postulacionExistente = repositorioPostulaciones.findById(clavePostulacion).orElseThrow(() -> new ExcepcionNoExiste("La postulación no existe."));

        repositorioPostulaciones.delete(postulacionExistente);
    }

    @Override
    public OfertaTrabajo.Postulacion obtener(String usuario, Long idOferta) {
        return repositorioPostulaciones.findByPostulante_UsuarioAndOfertaTrabajo_Id(usuario, idOferta).orElse(null);
    }

    @Override
    public boolean estaPostulado(String usuario, Long idOferta) {
        return repositorioPostulaciones.existsByPostulante_UsuarioAndOfertaTrabajo_Id(usuario, idOferta);
    }

    @Override
    public Set<Long> obtenerIdsOfertasPostuladas(String usuario) {
        return repositorioPostulaciones.findIdsOfertasPostuladasPorUsuario(usuario);
    }
}
