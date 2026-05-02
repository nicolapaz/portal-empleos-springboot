package obligatorio2025.obligatorio_spring_boot.dominio.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "consultores")
public class Consultor extends Usuario {
    
    @NotBlank
    @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String nombreCompleto;

    
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public Consultor() {
        this(null, null, false, null);
    }

    public Consultor(String usuario, String clave, boolean activo, String nombreCompleto) {
        super(usuario, clave, activo);
        this.nombreCompleto = nombreCompleto;
    }
}
