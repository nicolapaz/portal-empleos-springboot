package obligatorio2025.obligatorio_spring_boot.repositorios.especificaciones;

import java.time.LocalDateTime;

import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.JoinType;
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.OfertaTrabajo;

public class EspecificacionesOfertaTrabajo {

    public static Specification<OfertaTrabajo> numeroIgualA(String textoNumero) {
        if (textoNumero == null || textoNumero.isBlank())
            return null;

        Long numero;

        try {
            numero = Long.parseLong(textoNumero);
        } catch (NumberFormatException e) {
            return null;
        }

        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("id"), numero);
    }

    public static Specification<OfertaTrabajo> areaIgualA(Long codigoArea) {
        if (codigoArea == null || codigoArea == 0)
            return null;

        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.join("area", JoinType.LEFT).get("codigo"),
                codigoArea);
    }

    public static Specification<OfertaTrabajo> vigente() {
        return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThan(root.get("fechaCierre"),
                LocalDateTime.now());
    }

    public static Specification<OfertaTrabajo> noVigente() {
        return (root, query, criteriaBuilder) -> criteriaBuilder.lessThanOrEqualTo(root.get("fechaCierre"),
                LocalDateTime.now());
    }

    public static Specification<OfertaTrabajo> nombreClienteContiene(String textoNombre) {
        if (textoNombre == null || textoNombre.isBlank())
            return null;

        String textoBusqueda = "%" + textoNombre.trim().toLowerCase() + "%";

        return (root, query, criteriaBuilder) -> criteriaBuilder
                .like(criteriaBuilder.lower(root.join("cliente", JoinType.LEFT).get("nombre")), textoBusqueda);
    }

    public static Specification<OfertaTrabajo> tituloContiene(String textoTitulo) {
        if (textoTitulo == null || textoTitulo.isBlank())
            return null;

        String textoBusqueda = "%" + textoTitulo.trim().toLowerCase() + "%";

        return (root, query, criteriaBuilder) -> criteriaBuilder.like(criteriaBuilder.lower(root.get("titulo")),
                textoBusqueda);
    }

    public static Specification<OfertaTrabajo> descripcionContiene(String textoDescripcion) {
        if (textoDescripcion == null || textoDescripcion.isBlank())
            return null;

        String textoBusqueda = "%" + textoDescripcion.trim().toLowerCase() + "%";

        return (root, query, criteriaBuilder) -> criteriaBuilder.like(criteriaBuilder.lower(root.get("descripcion")),
                textoBusqueda);
    }

    public static Specification<OfertaTrabajo> tienePostulados() {
        return (root, query, criteriaBuilder) -> criteriaBuilder
                .greaterThan(criteriaBuilder.size(root.get("postulaciones")), 0);
    }

    public static Specification<OfertaTrabajo> ofertasXClienteActivo(String usuario) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.and(criteriaBuilder.equal(root.get("cliente").get("usuario"), usuario), criteriaBuilder.isTrue(root.get("cliente").get("activo")));
    }
    
    public static Specification<OfertaTrabajo> clienteActivo() {
        return (root, query, criteriaBuilder) -> criteriaBuilder.isTrue(root.get("cliente").get("activo"));
    }

    public static Specification<OfertaTrabajo> misPostulaciones(String usuarioPostulante) {

        if (usuarioPostulante == null || usuarioPostulante.isBlank())
            return null;
        String postulante = usuarioPostulante.trim();

        return (root, query, criteriaBuilder) -> criteriaBuilder
                .equal(root.join("postulaciones", JoinType.INNER).join("postulante").get("usuario"), postulante);
    }

    public static Specification<OfertaTrabajo> sinPostularme(String usuarioPostulante) {

        if (usuarioPostulante == null || usuarioPostulante.isBlank())
            return null;
        String postulante = usuarioPostulante.trim();

        return (root, query, criteriaBuilder) -> {
            // Genero subconsulta: ofertas en las que el postulante sí se postuló
            var subquery = query.subquery(Long.class);
            var subRoot = subquery.from(OfertaTrabajo.Postulacion.class);
            subquery.select(subRoot.get("ofertaTrabajo").get("id"))
                    .where(criteriaBuilder.equal(subRoot.get("postulante").get("usuario"), postulante));

            // Devuelvo solo ofertas cuyo id NO esté en esa subconsulta
            return criteriaBuilder.not(root.get("id").in(subquery));
        };
    }

    // Filtro cliente:
    public static Specification<OfertaTrabajo> buscarYFiltrarCliente(String criterio, Long filtroArea, int filtroVigencia, int filtroPostulados, String usuario) {
        Specification<OfertaTrabajo> especificacion = Specification.allOf(
            ofertasXClienteActivo(usuario)
        );

        if (criterio != null && !criterio.isBlank()) {
            Specification<OfertaTrabajo> busqueda = Specification.anyOf(
                    numeroIgualA(criterio),
                    nombreClienteContiene(criterio),
                    tituloContiene(criterio),
                    descripcionContiene(criterio));
            especificacion = especificacion.and(busqueda);
        }

        if (filtroArea != null) {
            especificacion = especificacion.and(areaIgualA(filtroArea));
        }

        if (filtroVigencia == 1) { // Vigentes
            especificacion = especificacion.and(vigente());
        } else if (filtroVigencia == 2) { // No vigentes
            especificacion = especificacion.and(noVigente());
        }

        if (filtroPostulados == 1) { // Con postulados
            especificacion = especificacion.and(tienePostulados());
        }

        return especificacion;
    }

    // Filtro postulante:
    public static Specification<OfertaTrabajo> buscarYFiltrarPostulante(String criterio, Long filtroArea, int filtroPostulado, String usuarioPostulante) {
        Specification<OfertaTrabajo> especificacion = Specification.allOf(
                vigente(),
                clienteActivo());

        if (criterio != null && !criterio.isBlank()) {
            Specification<OfertaTrabajo> busqueda = Specification.anyOf(
                    numeroIgualA(criterio),
                    nombreClienteContiene(criterio),
                    tituloContiene(criterio),
                    descripcionContiene(criterio));
            especificacion = especificacion.and(busqueda);
        }

        if (filtroArea != null) {
            especificacion = especificacion.and(areaIgualA(filtroArea));
        }

        if (filtroPostulado == 1) { // Postulaciones realizadas
            especificacion = especificacion.and(misPostulaciones(usuarioPostulante));
        } else if (filtroPostulado == 2) { // Sin postularme
            especificacion = especificacion.and(sinPostularme(usuarioPostulante));
        }

        return especificacion;
    }
}
