package obligatorio2025.obligatorio_spring_boot.configuracion;

import java.io.IOException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.security.web.authentication.logout.SimpleUrlLogoutSuccessHandler;
import org.springframework.web.servlet.FlashMap;
import org.springframework.web.servlet.FlashMapManager;
import org.springframework.web.servlet.support.SessionFlashMapManager;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class ConfiguracionSeguridad {
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authorize -> authorize
            .requestMatchers("/").authenticated()
            .requestMatchers("/consultores/**").hasAuthority("consultor")
            .requestMatchers("/areas/**").hasAuthority("consultor")
            .requestMatchers("/clientes/**").hasAuthority("consultor")
            .requestMatchers("/ofertastrabajo/**").hasAuthority("cliente")
            .requestMatchers("/miperfil/registrarpostulante").anonymous()
            .requestMatchers("/miperfil/**").hasAuthority("postulante")
            .requestMatchers("/postulaciones/**").hasAuthority("postulante")
            .requestMatchers("/error").permitAll()
            .anyRequest().authenticated()
            )
            .formLogin(login -> login
                .loginPage("/login").permitAll()
                .successHandler(new SimpleUrlAuthenticationSuccessHandler() {
                    @Override
                    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                            Authentication authentication) throws IOException, ServletException {
                        FlashMap flashMap = new FlashMap();
                        flashMap.put("mensaje", "Has ingresado a tu cuenta.");
 
                        FlashMapManager flashMapManager = new SessionFlashMapManager();
                        flashMapManager.saveOutputFlashMap(flashMap, request, response);
   
                        super.onAuthenticationSuccess(request, response, authentication);
                    }
                }))
            .logout(logout -> logout
                .logoutUrl("/logout").logoutSuccessUrl("/").permitAll()
                .logoutSuccessHandler(new SimpleUrlLogoutSuccessHandler() {
                    @Override
                    public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response,
                            Authentication authentication) throws IOException, ServletException {
                        FlashMap flashMap = new FlashMap();
                        flashMap.put("mensaje", "Has salido de tu cuenta.");
 
                        FlashMapManager flashMapManager = new SessionFlashMapManager();
                        flashMapManager.saveOutputFlashMap(flashMap, request, response);
   
                        super.onLogoutSuccess(request, response, authentication);
                    }
                }));

        return http.build();
    }

    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return (web) -> web.ignoring()
        .requestMatchers("/css/**", "/imagenes/**", "/fotografias-postulantes/**");
    }
}
