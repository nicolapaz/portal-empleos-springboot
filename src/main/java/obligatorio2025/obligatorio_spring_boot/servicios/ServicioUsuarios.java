package obligatorio2025.obligatorio_spring_boot.servicios;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Rol;
import obligatorio2025.obligatorio_spring_boot.dominio.entidades.Usuario;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioClientes;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioConsultores;
import obligatorio2025.obligatorio_spring_boot.repositorios.IRepositorioPostulantes;

@Service
public class ServicioUsuarios implements UserDetailsService {
    
    @Autowired
    private IRepositorioClientes repositorioClientes;
    
    @Autowired
    private IRepositorioConsultores repositorioConsultores;

    @Autowired
    private IRepositorioPostulantes repositorioPostulantes;

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Usuario usuario = repositorioClientes.findById(username).orElse(null);

        if (usuario == null) {
            usuario = repositorioPostulantes.findById(username).orElse(null);
        }
        
        if (usuario == null) {
            usuario = repositorioConsultores.findById(username).orElse(null);
        }

        if (usuario == null || !usuario.isActivo()) throw new UsernameNotFoundException("El usuario no existe.");

        Set<GrantedAuthority> roles = new HashSet<>();

        for (Rol r : usuario.getRoles()) {
            roles.add(new SimpleGrantedAuthority(r.getNombreRol()));
        }

        return new User(usuario.getUsuario(), usuario.getContrasena(), roles);
    }
}
