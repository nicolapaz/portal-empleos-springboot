package obligatorio2025.obligatorio_spring_boot.dominio.entidades;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "ofertas_trabajo")
public class OfertaTrabajo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime fechaPublicacion;
    
    @NotNull
    @Future
    @Column(nullable = false)
    private LocalDateTime fechaCierre;

    @NotBlank
    @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String titulo;
    
    @NotBlank
    @Size(max = 200)
    @Column(nullable = false, length = 200)
    private String descripcion;

    @NotNull
    @Min(1)
    private Long puestosVacantes;

    @NotNull
    @ManyToOne(optional = false)
    private Area area;

    @ManyToOne(optional = false)
    private Cliente cliente;

    @Valid
    @OneToMany(mappedBy = "ofertaTrabajo", cascade = CascadeType.REMOVE)
    private List<Postulacion> postulaciones;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(LocalDateTime fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public LocalDateTime getFechaCierre() {
        return fechaCierre;
    }

    public void setFechaCierre(LocalDateTime fechaCierre) {
        this.fechaCierre = fechaCierre;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Long getPuestosVacantes() {
        return puestosVacantes;
    }

    public void setPuestosVacantes(Long puestosVacantes) {
        this.puestosVacantes = puestosVacantes;
    }

    public Area getArea() {
        return area;
    }

    public void setArea(Area area) {
        this.area = area;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<Postulacion> getPostulaciones() {
        return postulaciones;
    }

    public void setPostulaciones(List<Postulacion> postulaciones) {
        this.postulaciones = postulaciones;
    }

    public OfertaTrabajo() {
        this(null, null, null, null, null, null, null, null);
    }

    public OfertaTrabajo(Long id, LocalDateTime fechaPublicacion, LocalDateTime fechaCierre, String titulo, String descripcion, Long puestosVacantes, Area area, Cliente cliente) {
        this.id = id;
        this.fechaPublicacion = fechaPublicacion;
        this.fechaCierre = fechaCierre;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.puestosVacantes = puestosVacantes;
        this.area = area;
        this.cliente = cliente;
        
        postulaciones = new ArrayList<>();
    }

    @Entity(name = "PostulacionOfertaTrabajo")
    @Table(name = "postulaciones_ofertasTrabajo")
    public static class Postulacion {
    
        @EmbeddedId
        private ClavePostulacion clave;

        @NotNull
        @ManyToOne(optional = false)
        @MapsId("ofertaTrabajoId")
        private OfertaTrabajo ofertaTrabajo;

        @NotNull
        @ManyToOne(optional = false)
        @MapsId("postulanteId")
        private Postulante postulante;

        @Column(nullable = false)
        private LocalDateTime fechaPostulacion;

        public ClavePostulacion getClave() {
            return clave;
        }

        public void setClave(ClavePostulacion clave) {
            this.clave = clave;
        }

        public OfertaTrabajo getOfertaTrabajo() {
            return ofertaTrabajo;
        }

        public void setOfertaTrabajo(OfertaTrabajo ofertaTrabajo) {
            this.ofertaTrabajo = ofertaTrabajo;
        }

        public Postulante getPostulante() {
            return postulante;
        }

        public void setPostulante(Postulante postulante) {
            this.postulante = postulante;
        }

        public LocalDateTime getFechaPostulacion() {
            return fechaPostulacion;
        }

        public void setFechaPostulacion(LocalDateTime fechaPostulacion) {
            this.fechaPostulacion = fechaPostulacion;
        }

        public Postulacion() {
            this(null, null, null, null);
        }

        public Postulacion(ClavePostulacion clave, OfertaTrabajo ofertaTrabajo, Postulante postulante, LocalDateTime fechaPostulacion) {
            this.clave = clave;
            this.ofertaTrabajo = ofertaTrabajo;
            this.postulante = postulante;
            this.fechaPostulacion = fechaPostulacion;
        }       
    }

    @Embeddable
    public static class ClavePostulacion implements Serializable {
        
        private Long ofertaTrabajoId;

        private String postulanteId;

        public Long getOfertaTrabajoId() {
            return ofertaTrabajoId;
        }

        public void setOfertaTrabajoId(Long ofertaTrabajoId) {
            this.ofertaTrabajoId = ofertaTrabajoId;
        }        

        public String getPostulanteId() {
            return postulanteId;
        }

        public void setPostulanteId(String postulanteId) {
            this.postulanteId = postulanteId;
        }

        public ClavePostulacion() {
            this(null, null);    
        }

        public ClavePostulacion(Long ofertaTrabajoId, String postulanteId) {
            this.ofertaTrabajoId = ofertaTrabajoId;
            this.postulanteId = postulanteId;
        }
    }
}
