package obligatorio2025.obligatorio_spring_boot.dominio.entidades.enumerables;

public enum Departamento {
    
    Artigas("Artigas"),
    Canelones("Canelones"),
    CerroLargo("Cerro Largo"),
    Colonia("Colonia"),
    Durazno("Durazno"),
    Flores("Flores"),
    Florida("Florida"),
    Lavalleja("Lavalleja"),
    Maldonado("Maldonado"),
    Montevideo("Montevideo"),
    Paysandu("Paysandú"),
    RioNegro("Río Negro"),
    Rivera("Rivera"),
    Rocha("Rocha"),
    Salto("Salto"),
    SanJose("San José"),
    Soriano("Soriano"),
    Tacuarembo("Tacuarembó"),
    TreintaYTres("Treinta y Tres");

    private final String descripcion;

    Departamento(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}



