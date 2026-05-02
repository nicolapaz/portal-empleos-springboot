package obligatorio2025.obligatorio_spring_boot.excepciones;

public class ExcepcionTieneVinculos extends ExcepcionBiosWork {
    
    public ExcepcionTieneVinculos() {
    }

    public ExcepcionTieneVinculos(String mensaje) {
        super(mensaje);
    }

    public ExcepcionTieneVinculos(String mensaje, Exception excepcionInterna) {
        super(mensaje, excepcionInterna);
    }
}
