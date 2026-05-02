package obligatorio2025.obligatorio_spring_boot.servicios;

import java.util.List;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Consultor;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;

public interface IServicioConsultores {

    List<Consultor> listar();

    List<Consultor> buscar(String criterio);

    Consultor obtener(String usuario);

    void agregar(Consultor empleado) throws ExcepcionBiosWork;

    void modificar(Consultor consultor) throws ExcepcionBiosWork;

    void eliminar(String usuario) throws ExcepcionBiosWork;
    
}
