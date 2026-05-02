package obligatorio2025.obligatorio_spring_boot.servicios;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Postulante;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;

public interface IServicioPostulantes {

    Postulante obtener(String usuario);

    void registrarPostulante(Postulante postulante) throws ExcepcionBiosWork;

    void modificar(Postulante postulante) throws ExcepcionBiosWork;

    void eliminar(String usuario) throws ExcepcionBiosWork;
    
}
