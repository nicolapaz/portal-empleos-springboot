package obligatorio2025.obligatorio_spring_boot.repositorios;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.EntityGraph.EntityGraphType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.lang.Nullable;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.OfertaTrabajo;
import java.time.LocalDateTime;



public interface IRepositorioOfertasTrabajo extends JpaRepository<OfertaTrabajo, Long>, JpaSpecificationExecutor<OfertaTrabajo>{

    @Override
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = { "area", "cliente" })
    List<OfertaTrabajo> findAll();

    @Override
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = { "area", "cliente" })
    Page<OfertaTrabajo> findAll(@Nullable Specification<OfertaTrabajo> spec, Pageable pageable);

    @Override
    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = { "area", "cliente" })
    Optional<OfertaTrabajo> findById(Long id);

    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = { "area", "cliente" })
    List<OfertaTrabajo> findByCliente_UsuarioAndCliente_ActivoTrue(String usuario);

    @EntityGraph(type = EntityGraphType.LOAD, attributePaths = { "area", "cliente" })
    Page<OfertaTrabajo> findByFechaCierreAfterAndCliente_ActivoTrue(LocalDateTime fechaActual, Pageable pageable);   
}
