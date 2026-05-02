package obligatorio2025.obligatorio_spring_boot.dominio.entidades;

import java.time.LocalDate;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.enumerables.Departamento;

@Entity
@Table(name = "postulantes")
public class Postulante extends Usuario {
    
    @NotBlank
    @Size(max = 20)
    @Column(nullable = false, unique = true, length = 20)
    private String cedula;

    @NotBlank
    @Size(max = 80)
    @Column(nullable = false, length = 80)
    private String nombreCompleto;

    @NotNull
    @Past
    @Column(nullable = false)
    private LocalDate fechaNacimiento;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Departamento departamento;

    private boolean tieneFotografia;

    // @NotNull // Para evitar error de validacion debido al binding, evito tener que cargarlo nuevamente al modificar
    @Lob
    @Column(nullable = true) // Campo acepta nulos para poder hacer inserts de Postulantes
    @Basic(fetch = FetchType.LAZY)
    private byte[] curriculum;

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Departamento getDepartamento() {
        return departamento;
    }
    
    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    public boolean getTieneFotografia() {
        return tieneFotografia;
    }

    public void setTieneFotografia(boolean tieneFotografia) {
        this.tieneFotografia = tieneFotografia;
    }

    public byte[] getCurriculum() {
        return curriculum;
    }

    public void setCurriculum(byte[] curriculum) {
        this.curriculum = curriculum;
    }

    public Postulante() {
        this(null, null, false, null, null, null, null, false, null);
    };

    public Postulante(String usuario, String clave, boolean activo, String cedula, String nombreCompleto,
            LocalDate fechaNacimiento, Departamento departamento, boolean tieneFotografia, byte[] curriculum) {
        super(usuario, clave, activo);
        this.cedula = cedula;
        this.nombreCompleto = nombreCompleto;
        this.fechaNacimiento = fechaNacimiento;
        this.departamento = departamento;
        this.tieneFotografia = tieneFotografia;
        this.curriculum = curriculum;
    }
}
