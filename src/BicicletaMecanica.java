public class BicicletaMecanica extends Bicicleta {
    private int numeroVelocidades;
    private String tipoFrenos;
    private boolean tienePortaequipaje;

    public BicicletaMecanica(String marca, String modelo, double pesoKg, String tipoCuadro, float tamañoRuedaPulgadas, int numeroSerie, int idInternoSistema, int numeroVelocidades, String tipoFrenos, boolean tienePortaequipaje) {
        super(marca, modelo, pesoKg, tipoCuadro, tamañoRuedaPulgadas, numeroSerie, idInternoSistema);
        this.numeroVelocidades = numeroVelocidades;
        this.tipoFrenos = tipoFrenos;
        this.tienePortaequipaje = tienePortaequipaje;
    }
    public void descripcionTecnica() {
        System.out.println("=== Descripción Técnica - Bicicleta Mecánica ===");
        System.out.println("Número de velocidades: " + numeroVelocidades);
        System.out.println("Tipo de frenos: " + tipoFrenos);
        System.out.println("Portaequipaje: " + (tienePortaequipaje ? "Sí" : "No"));
        System.out.println("Peso: " + getPesoKg() + " kg");
        System.out.println("Tamaño de rueda: " + getTamañoRuedaPulgadas() + "\"");
    }
}
