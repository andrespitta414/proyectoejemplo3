import java.util.Date;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public abstract class Bicicleta {
    private String marca;
    private String modelo;
    private double pesoKg;
    private String tipoCuadro;
    private float tamañoRuedaPulgadas;
    private float kilometrajeTotalKm;
    private Date fechaUltimoMantenimiento;
    private boolean necesitaServicio;
    private String estadoActual;
    private int numeroSerie;
    private int idInternoSistema;
    private Date fechaRegistro;

    public Bicicleta(String marca, String modelo, double pesoKg, String tipoCuadro,
                     float tamañoRuedaPulgadas, int numeroSerie, int idInternoSistema) {
        this.marca = marca;
        this.modelo = modelo;
        this.pesoKg = pesoKg;
        this.tipoCuadro = tipoCuadro;
        this.tamañoRuedaPulgadas = tamañoRuedaPulgadas;
        this.numeroSerie = numeroSerie;
        this.idInternoSistema = idInternoSistema;
        this.kilometrajeTotalKm = 0.0f;
        this.estadoActual = "disponible";
        this.fechaRegistro = new Date();
        this.necesitaServicio = false;
    }
    public void mostrarEstado() {
        System.out.println("---------Bienvenido!--------");
        System.out.println("---Estado de la Bicicleta---");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Estado actual: " + estadoActual);
        System.out.println("Kilometraje: " + kilometrajeTotalKm + " km");
        System.out.println("¿Necesita servicio: " + (necesitaServicio ? "Sí" : "No"));
    }
    public void registrarMantenimiento() {
        this.fechaUltimoMantenimiento = new Date();
        this.estadoActual = "en mantenimiento";
        this.necesitaServicio = false;
        System.out.println("Mantenimiento registrado para la bicicleta " + numeroSerie);
    }
    public String getMarca() {
        return marca;
    }
    public String getModelo() {
        return modelo;
    }
    public double getPesoKg() {
        return pesoKg;
    }
    public float getTamañoRuedaPulgadas() {
        return tamañoRuedaPulgadas;
    }
    public String getEstadoActual() {
        return estadoActual;
    }
    public int getNumeroSerie() {
        return numeroSerie;
    }
    public void setEstadoActual(String estadoActual) {
        this.estadoActual = estadoActual;
    }
    public void setKilometrajeTotalKm(float kilometrajeTotalKm) {
        this.kilometrajeTotalKm = kilometrajeTotalKm;
    }

    }