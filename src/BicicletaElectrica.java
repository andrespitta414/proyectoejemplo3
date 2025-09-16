public class BicicletaElectrica extends Bicicleta {
    private double capacidadBateria;
    private float nivelCargaActualPorcentaje;
    private float potenciaMotorWatts;
    private boolean asistenciaPedaleo;
    private int velocidadMaximaKmH;
    private boolean gpsIntegrado;
    private boolean bluetoothDisponible;

    public BicicletaElectrica(String marca, String modelo, double pesoKg, String tipoCuadro, float tamañoRuedaPulgadas, int numeroSerie, int idInternoSistema, double capacidadBateria, float nivelCargaActualPorcentaje, float potenciaMotorWatts, boolean asistenciaPedaleo, int velocidadMaximaKmH, boolean gpsIntegrado, boolean bluetoothDisponible) {
        super(marca, modelo, pesoKg, tipoCuadro, tamañoRuedaPulgadas,
                numeroSerie, idInternoSistema);
        this.capacidadBateria = capacidadBateria;
        this.nivelCargaActualPorcentaje = nivelCargaActualPorcentaje;
        this.potenciaMotorWatts = potenciaMotorWatts;
        this.asistenciaPedaleo = asistenciaPedaleo;
        this.velocidadMaximaKmH = velocidadMaximaKmH;
        this.gpsIntegrado = gpsIntegrado;
        this.bluetoothDisponible = bluetoothDisponible;
    }

    public void calcularAutonomiaRestanteKm() {
        // Fórmula simple: autonomía = (carga actual / 100) * autonomía máxima
        double autonomiaMaxima = capacidadBateria * 0.5; // Ejemplo: 0.5 km por Ah
        double autonomiaRestante = (nivelCargaActualPorcentaje / 100.0) * autonomiaMaxima;

        System.out.println("=== Autonomía Restante ===");
        System.out.println("Capacidad de batería: " + capacidadBateria + " Ah");
        System.out.println("Carga actual: " + nivelCargaActualPorcentaje + "%");
        System.out.println("Autonomía restante: " + String.format("%.1f", autonomiaRestante) + " km");
    }
}
