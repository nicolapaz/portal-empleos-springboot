package obligatorio2025.obligatorio_spring_boot.repositorios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Area;

public interface IRepositorioAreas extends JpaRepository<Area, Long>, JpaSpecificationExecutor<Area> {

    Optional<Area> findByNombre(String nombre);

}
