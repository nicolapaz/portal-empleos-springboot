package obligatorio2025.obligatorio_spring_boot.servicios;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.OfertaTrabajo;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;

public interface IServicioOfertasTrabajo {

    Page<OfertaTrabajo> listarVigentes(Pageable pageable);

    Page<OfertaTrabajo> buscadorDelCliente(String criterio, Long filtroArea, int filtroVigencia, int filtroPostulados, String usuario, Pageable pageable);
    
    OfertaTrabajo obtener(Long id);

    void agregar(OfertaTrabajo ofertaTrabajo, String usuarioCliente) throws ExcepcionBiosWork;

    void modificar(OfertaTrabajo ofertaTrabajo, String usuarioCliente) throws ExcepcionBiosWork;

    void eliminar(Long id, String usuarioCliente) throws ExcepcionBiosWork;

    Page<OfertaTrabajo> buscadorDelPostulante(String criterio, Long filtroArea, int filtroPostulado, String usuarioPostulante, Pageable pageable);    
}
