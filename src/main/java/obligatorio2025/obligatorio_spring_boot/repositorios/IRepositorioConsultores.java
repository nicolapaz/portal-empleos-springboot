package obligatorio2025.obligatorio_spring_boot.repositorios;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.EntityGraph.EntityGraphType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.lang.Nullable;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Consultor;

public interface IRepositorioConsultores extends JpaRepository<Consultor, String>, JpaSpecificationExecutor<Consultor> {
    
    @Override
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = { "roles" })
    List<Consultor> findAll();

    @Override
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = { "roles" })
    List<Consultor> findAll(@Nullable Specification<Consultor> spec);

    @Override
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = {"roles"})
    Optional<Consultor> findById(String id);
}
