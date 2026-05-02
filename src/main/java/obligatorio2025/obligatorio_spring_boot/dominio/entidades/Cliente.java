package obligatorio2025.obligatorio_spring_boot.dominio.entidades;

import org.hibernate.validator.constraints.URL;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "clientes")
public class Cliente extends Usuario {
    
    @NotBlank
    @Size(max = 30)
    @Column(nullable = false, unique = true, length = 30)
    private String rut;

    @NotBlank
    @Size(max = 80)
    @Column(nullable = false, length = 80)
    private String nombre;

    @Size(max = 80)
    @URL
    @Column(length = 80)
    private String urlSitioWeb;


    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUrlSitioWeb() {
        return urlSitioWeb;
    }

    public void setUrlSitioWeb(String urlSitioWeb) {
        this.urlSitioWeb = urlSitioWeb;
    }

    public Cliente() {
        this(null, null, false, null, null, null);
    }

    public Cliente(String usuario, String clave, boolean activo, String rut, String nombre, String urlSitioWeb) {
        super(usuario, clave, activo);
        this.rut = rut;
        this.nombre = nombre;
        this.urlSitioWeb = urlSitioWeb;
    }
}
