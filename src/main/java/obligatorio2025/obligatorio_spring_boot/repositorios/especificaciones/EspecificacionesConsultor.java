package obligatorio2025.obligatorio_spring_boot.repositorios.especificaciones;

import org.springframework.data.jpa.domain.Specification;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Consultor;

public class EspecificacionesConsultor {
    
    public static Specification<Consultor> usuarioIgualA(String usuario) {
        if (usuario == null || usuario.isBlank()) return null;
        
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(criteriaBuilder.lower(root.get("usuario")), usuario.toLowerCase());
    }

    public static Specification<Consultor> nombreCompletoContiene(String textoNombreCompleto) {
        if (textoNombreCompleto == null) return null;

        String texto = "%" + textoNombreCompleto.toLowerCase() + "%";

        return (root, query, criteriaBuilder) -> criteriaBuilder.like(criteriaBuilder.lower(root.get("nombreCompleto")), texto);
    }

    public static Specification<Consultor> buscar(String criterio) {
        if (criterio == null || criterio.isBlank()) return null;

        return Specification.anyOf(usuarioIgualA(criterio), nombreCompletoContiene(criterio));
    }
}
