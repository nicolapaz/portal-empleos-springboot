package obligatorio2025.obligatorio_spring_boot.servicios;

import java.util.Set;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.OfertaTrabajo.Postulacion;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;

public interface IServicioPostulaciones {

    void registrarPostulacion(Long idOferta, String usuarioPostulante) throws ExcepcionBiosWork;

    void cancelarPostulacion(Long idOferta, String usuarioPostulante) throws ExcepcionBiosWork;

    boolean estaPostulado(String nombreUsuario, Long idOferta);

    Postulacion obtener(String usuario, Long idOferta);

    Set<Long> obtenerIdsOfertasPostuladas(String usuario);
    
}
