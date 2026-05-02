package obligatorio2025.obligatorio_spring_boot.servicios;

import java.util.List;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Cliente;
import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;

public interface IServicioClientes {

    List<Cliente> listar();
    
    List<Cliente> listarActivos();

    List<Cliente> buscar(String criterio);

    Cliente obtener(String usuario);

    void agregar(Cliente cliente) throws ExcepcionBiosWork;

    void modificar(Cliente Cliente) throws ExcepcionBiosWork;

    void eliminar(String usuario) throws ExcepcionBiosWork;

    
    
}
