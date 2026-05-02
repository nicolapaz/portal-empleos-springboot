package obligatorio2025.obligatorio_spring_boot.utilidades;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.springframework.web.multipart.MultipartFile;

import obligatorio2025.obligatorio_spring_boot.excepciones.ExcepcionBiosWork;

public class UtilidadesArchivos {

    // Manejo imagenes
    public static void guardarFotografia(byte[] datos, String directorio, String nombreArchivo, String formato)
            throws IOException {
        BufferedImage imagen = ImageIO.read(new ByteArrayInputStream(datos));
        if (imagen == null) {
            throw new IOException("El archivo no es una imagen válida o está dañado.");
        }

        File archivo = new File(directorio, nombreArchivo + "." + formato.toLowerCase());
        archivo.createNewFile();

        ImageIO.write(imagen, formato.toLowerCase(), archivo);
    }

    public static void eliminarFotografia(String rutaArchivo) {
        File archivo = new File(rutaArchivo);

        archivo.delete();
    }

    // Manejo PDF
    public static void validarCurriculum(MultipartFile archivo) throws ExcepcionBiosWork {
        if (archivo == null || archivo.isEmpty()) {
            throw new ExcepcionBiosWork("Debe adjuntar un archivo PDF con su currículum.");
        }

        String tipo = archivo.getContentType();
        if (tipo == null || (!tipo.equalsIgnoreCase("application/pdf") && !archivo.getOriginalFilename().toLowerCase().endsWith(".pdf"))) {
            throw new ExcepcionBiosWork("El currículum debe ser un archivo en formato PDF.");
        }
    }

    
}
