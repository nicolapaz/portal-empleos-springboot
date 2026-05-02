package obligatorio2025.obligatorio_spring_boot.repositorios;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.EntityGraph.EntityGraphType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.lang.Nullable;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Cliente;

public interface IRepositorioClientes extends JpaRepository<Cliente, String>, JpaSpecificationExecutor<Cliente>{
    
    @Override
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = { "roles" })
    List<Cliente> findAll();

    @Override
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = { "roles" })
    List<Cliente> findAll(@Nullable Specification<Cliente> spec);

    @Override
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = { "roles" })
    Optional<Cliente> findById(String id);

    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = { "roles" })
    List<Cliente> findByActivoTrueOrderByNombre();

    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = { "roles" })
    Optional<Cliente> findByRut(String rut);
}
