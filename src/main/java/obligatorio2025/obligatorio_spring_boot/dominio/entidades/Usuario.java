package obligatorio2025.obligatorio_spring_boot.dominio.entidades;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "usuarios")
@Inheritance(strategy = InheritanceType.JOINED)
public class Usuario {
    
    @NotBlank
    @Size(max = 30)
    @Id
    @Column(length = 30)
    private String usuario;

    @NotBlank
    @Size(max = 80)
    @Column(nullable = false, length = 80)
    private String contrasena;

    @Transient
    private String repetirContrasena;

    private boolean activo;

    @ManyToMany
    @JoinTable(joinColumns = { @JoinColumn(name = "usuario_usuario") }, inverseJoinColumns = { @JoinColumn(name = "rol_nombre_rol") })
    private Set<Rol> roles;


    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getRepetirContrasena() {
        return repetirContrasena;
    }
 
    public void setRepetirContrasena(String repetirContrasena) {
        this.repetirContrasena = repetirContrasena;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Set<Rol> getRoles() {
        return roles;
    }

    public Usuario() {
        this(null, null, false);
    }

    public Usuario(String usuario, String contrasena, boolean activo) {
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.activo = activo;

        roles = new HashSet<>();
    }
}
