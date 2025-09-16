import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE BICICLETAS URBANBIKE ===\n");

        // ===============================================
        // ACTIVIDAD 3: CREAR LISTA MIXTA Y POLIMORFISMO
        // ===============================================

        // 1. Crear la lista que puede contener ambos tipos
        ArrayList<Bicicleta> flotaBicicletas = new ArrayList<>();

        // 2. Crear bicicletas eléctricas
        BicicletaElectrica electrica1 = new BicicletaElectrica(
                "Trek", "PowerFly 5", 22.5, "Aluminio", 27.5f,
                1001, 1, 500.0, 85.0f, 250.0f, true, 45, true, true
        );

        BicicletaElectrica electrica2 = new BicicletaElectrica(
                "Giant", "Explore E+", 24.0, "Aluminio", 28.0f,
                1002, 2, 400.0, 60.0f, 300.0f, true, 50, false, true
        );

        // 3. Crear bicicletas mecánicas
        BicicletaMecanica mecanica1 = new BicicletaMecanica(
                "Specialized", "Rockhopper", 13.5, "Aluminio", 29.0f,
                2001, 3, 21, "Disco hidráulico", true
        );

        BicicletaMecanica mecanica2 = new BicicletaMecanica(
                "Cannondale", "Quick CX", 11.8, "Carbono", 28.0f,
                2002, 4, 16, "V-brake", false
        );

        // 4. Agregar todas a la lista (POLIMORFISMO)
        flotaBicicletas.add(electrica1);
        flotaBicicletas.add(mecanica1);
        flotaBicicletas.add(electrica2);
        flotaBicicletas.add(mecanica2);

        // 5. Recorrer la lista usando polimorfismo
        System.out.println("RECORRIENDO LA FLOTA CON POLIMORFISMO:");
        System.out.println("=====================================");
        for (int i = 0; i < flotaBicicletas.size(); i++) {
            System.out.println("BICICLETA #" + (i + 1) + ":");
            flotaBicicletas.get(i).mostrarEstado(); // ¡POLIMORFISMO EN ACCIÓN!
            System.out.println();
        }

        // 6. Mostrar funcionalidades específicas
        System.out.println("FUNCIONALIDADES ESPECÍFICAS:");
        System.out.println("============================");

        // Para eléctricas - mostrar autonomía
        electrica1.calcularAutonomiaRestanteKm();
        System.out.println();

        electrica2.calcularAutonomiaRestanteKm();
        System.out.println();

        // Para mecánicas - mostrar descripción técnica
        mecanica1.descripcionTecnica();
        System.out.println();

        mecanica2.descripcionTecnica();
        System.out.println();

        // ===============================================
        // ACTIVIDAD 4: SIMULAR REGISTRO DE MANTENIMIENTO
        // ===============================================

        System.out.println("SIMULACIÓN DE MANTENIMIENTO:");
        System.out.println("============================");

        // Mostrar estado antes del mantenimiento
        System.out.println("ANTES DEL MANTENIMIENTO:");
        System.out.println("Bicicleta eléctrica Trek - Estado: " + electrica1.getEstadoActual());
        System.out.println("Bicicleta mecánica Specialized - Estado: " + mecanica1.getEstadoActual());
        System.out.println();

        // Registrar mantenimiento
        System.out.println("REGISTRANDO MANTENIMIENTO...");
        electrica1.registrarMantenimiento();
        mecanica1.registrarMantenimiento();
        System.out.println();

        // Mostrar estado después del mantenimiento
        System.out.println("DESPUÉS DEL MANTENIMIENTO:");
        System.out.println("Bicicleta eléctrica Trek - Estado: " + electrica1.getEstadoActual());
        System.out.println("Bicicleta mecánica Specialized - Estado: " + mecanica1.getEstadoActual());
        System.out.println();

        // ===============================================
        // DEMOSTRACIÓN ADICIONAL DE POLIMORFISMO
        // ===============================================

        System.out.println("DEMOSTRACIÓN FINAL - TODA LA FLOTA DESPUÉS DE ALGUNOS MANTENIMIENTOS:");
        System.out.println("=====================================================================");

        // Recorrer otra vez para ver los cambios
        for (Bicicleta bici : flotaBicicletas) {
            bici.mostrarEstado();
            System.out.println("------------------------");
        }

        System.out.println("=== FIN DEL SISTEMA ===");
    }
}