package obligatorio2025.obligatorio_spring_boot.repositorios;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.EntityGraph.EntityGraphType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.OfertaTrabajo;

public interface IRepositorioPostulaciones extends JpaRepository<OfertaTrabajo.Postulacion, OfertaTrabajo.ClavePostulacion>, JpaSpecificationExecutor<OfertaTrabajo.Postulacion> {
    

    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = { "ofertaTrabajo", "postulante" })
    Optional<OfertaTrabajo.Postulacion> findByPostulante_UsuarioAndOfertaTrabajo_Id(String usuario, Long idOferta);

    boolean existsByPostulante_UsuarioAndOfertaTrabajo_Id(String usuario, Long idOferta);

    @Query("SELECT p.ofertaTrabajo.id FROM PostulacionOfertaTrabajo p WHERE p.postulante.usuario = ?1")
    Set<Long> findIdsOfertasPostuladasPorUsuario(String usuario);

    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = { "ofertaTrabajo", "postulante" })
    List<OfertaTrabajo.Postulacion> findByPostulante_Usuario(String usuario);

    void deleteByPostulante_Usuario(String usuario);

    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = { "ofertaTrabajo", "postulante" })
    List<OfertaTrabajo.Postulacion> findByOfertaTrabajo_IdAndOfertaTrabajo_Cliente_Usuario(Long idOferta, String usuarioCliente);

    int countByPostulante_UsuarioAndOfertaTrabajo_FechaCierreAfter(String usuarioPostulante, LocalDateTime now);

    int countByOfertaTrabajo_Id(Long idOferta);
}
