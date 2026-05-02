package obligatorio2025.obligatorio_spring_boot.excepciones;

public class ExcepcionNoExiste extends ExcepcionBiosWork {
    
    public ExcepcionNoExiste() {
    }

    public ExcepcionNoExiste(String mensaje) {
        super(mensaje);
    }

    public ExcepcionNoExiste(String mensaje, Exception excepcionInterna) {
        super(mensaje, excepcionInterna);
    }
}
