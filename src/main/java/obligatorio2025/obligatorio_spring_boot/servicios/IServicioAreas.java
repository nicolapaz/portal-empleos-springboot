package obligatorio2025.obligatorio_spring_boot.servicios;

import java.util.List;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Area;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;

public interface IServicioAreas {

    List<Area> listar();

    Area obtener(Long codigo);

    List<Area> buscar(String criterio);

    void agregar(Area area) throws ExcepcionBiosWork;

    void modificar(Area area) throws ExcepcionBiosWork;

    void eliminar(Long codigo) throws ExcepcionBiosWork;
    

}
