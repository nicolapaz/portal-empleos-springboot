package obligatorio2025.obligatorio_spring_boot.repositorios.especificaciones;

import org.springframework.data.jpa.domain.Specification;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Area;

public class EspecificacionesArea {
    
    public static Specification<Area> codigoIgualA(String textoCodigo) {
        if (textoCodigo == null) return null;

        Long codigo;

        try {
            codigo = Long.parseLong(textoCodigo);
        } catch (NumberFormatException e) {
            return null;
        }

        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("codigo"), codigo);
    }

    public static Specification<Area> nombreContiene(String textoNombre) {
        if (textoNombre == null || textoNombre.isBlank()) return null;

        String texto = "%" + textoNombre.toLowerCase() + "%";

        return (root, query, criteriaBuilder) -> criteriaBuilder.like(criteriaBuilder.lower(root.get("nombre")), texto);
    }

    public static Specification<Area> buscar(String criterio) {
        if (criterio == null || criterio.isBlank()) return null;

        return Specification.anyOf(codigoIgualA(criterio), nombreContiene(criterio));
    }
}
