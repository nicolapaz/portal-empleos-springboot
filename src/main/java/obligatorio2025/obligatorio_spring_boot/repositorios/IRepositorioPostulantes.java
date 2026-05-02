package obligatorio2025.obligatorio_spring_boot.repositorios;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.EntityGraph.EntityGraphType;
import org.springframework.data.jpa.repository.JpaRepository;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Postulante;

public interface IRepositorioPostulantes extends JpaRepository<Postulante, String> {
    
    @Override
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = {"roles"})
    List<Postulante> findAll();

    @Override
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = {"roles"})
    Optional<Postulante> findById(String id);

    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = { "roles" })
    Optional<Postulante> findByCedula(String cedula);
}
