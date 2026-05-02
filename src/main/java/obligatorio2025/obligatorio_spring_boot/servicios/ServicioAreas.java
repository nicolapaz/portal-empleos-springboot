package obligatorio2025.obligatorio_spring_boot.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Area;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionNoExiste;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionTieneVinculos;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionYaExiste;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioAreas;
import obligatorio2025.obligatorio_spring_boot.repositorios.especificaciones.EspecificacionesArea;

@Service
public class ServicioAreas implements IServicioAreas {
    
    @Autowired
    private IRepositorioAreas repositorioAreas;

    @Override
    public List<Area> listar() {
        return repositorioAreas.findAll(Sort.by("nombre"));
    }

    @Override
    public Area obtener(Long codigo) {
        return repositorioAreas.findById(codigo).orElse(null);
    }

    @Override
    public List<Area> buscar(String criterio) {
        return repositorioAreas.findAll(EspecificacionesArea.buscar(criterio));
    }

    @Override
    public void agregar(Area area) 
            throws ExcepcionBiosWork {
        Area areaExistente = repositorioAreas.findById(area.getCodigo()).orElse(null);

        if (areaExistente != null) {
            throw new ExcepcionYaExiste("Ya existe un área con el código " + area.getCodigo() + ".");
        }

        // Verifico si ya existe un área con el mismo nombre
        Area areaConMismoNombre = repositorioAreas.findByNombre(area.getNombre()).orElse(null);
        if (areaConMismoNombre != null) {
            throw new ExcepcionYaExiste("Ya existe un área con el nombre " + area.getNombre() + ".");
        }

        repositorioAreas.save(area);
    }

    @Override
    public void modificar(Area area)
            throws ExcepcionBiosWork {
        Area areaExistente = repositorioAreas.findById(area.getCodigo()).orElse(null);

        if (areaExistente == null) {
            throw new ExcepcionNoExiste("No existe un área con el código " + area.getCodigo() + ".");
        }
        // Verifico si ya existe un área con el mismo nombre
        Area areaConMismoNombre = repositorioAreas.findByNombre(area.getNombre()).orElse(null);
        if (areaConMismoNombre != null && !areaConMismoNombre.getCodigo().equals(area.getCodigo())) {
            throw new ExcepcionYaExiste("Ya existe un área con el nombre " + area.getNombre() + ".");
        }
        repositorioAreas.save(area);
    }

    @Override
    public void eliminar(Long codigo) 
            throws ExcepcionBiosWork {
        Area areaExistente = repositorioAreas.findById(codigo).orElse(null);

        if (areaExistente == null) {
            throw new ExcepcionNoExiste("No existe un área con el código " + codigo + ".");
        }

        try {
            repositorioAreas.deleteById(codigo);
        } catch (DataIntegrityViolationException e) {
            throw new ExcepcionTieneVinculos("No se puede eliminar el área porque está asignada a una o más ofertas de trabajo.");
        }        
    }
}
