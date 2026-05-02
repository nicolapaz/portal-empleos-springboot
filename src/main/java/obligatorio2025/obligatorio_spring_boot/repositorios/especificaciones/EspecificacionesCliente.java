package obligatorio2025.obligatorio_spring_boot.repositorios.especificaciones;

import org.springframework.data.jpa.domain.Specification;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Cliente;

public class EspecificacionesCliente {
    
    public static Specification<Cliente> usuarioIgualA(String usuario) {
        if (usuario == null || usuario.isBlank()) return null;
        
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(criteriaBuilder.lower(root.get("usuario")), usuario.toLowerCase());
    }

    public static Specification<Cliente> nombreContiene(String textoNombre) {
        if (textoNombre == null) return null;

        String texto = "%" + textoNombre.toLowerCase() + "%";

        return (root, query, criteriaBuilder) -> criteriaBuilder.like(criteriaBuilder.lower(root.get("nombre")), texto);
    }

    public static Specification<Cliente> rutContiene(String textoRut) {
        if (textoRut == null) return null;

        String texto = "%" + textoRut.toLowerCase() + "%";

        return (root, query, criteriaBuilder) -> criteriaBuilder.like(criteriaBuilder.lower(root.get("nombre")), texto);
    }

    public static Specification<Cliente> buscar(String criterio) {
        if (criterio == null || criterio.isBlank()) return null;

        return Specification.anyOf(usuarioIgualA(criterio), nombreContiene(criterio), rutContiene(criterio));
    }
}
