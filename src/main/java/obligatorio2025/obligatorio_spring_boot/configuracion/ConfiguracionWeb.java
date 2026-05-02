package obligatorio2025.obligatorio_spring_boot.configuracion;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class ConfiguracionWeb implements WebMvcConfigurer {

    @Value("${osb.ruta-fotografias-postulantes}")
    private String rutaFotografiasPostulantes;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/fotografias-postulantes/**").addResourceLocations("file:" + rutaFotografiasPostulantes + "/");
    }

}
