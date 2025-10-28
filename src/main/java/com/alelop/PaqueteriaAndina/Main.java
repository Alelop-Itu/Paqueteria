package com.alelop.PaqueteriaAndina;

import com.alelop.PaqueteriaAndina.Paquete;
import com.alelop.PaqueteriaAndina.PaqueteInternacional;
import com.alelop.PaqueteriaAndina.PaqueteNacional;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // --- 1. Crear objetos ---

            System.out.println("=== Envío Nacional ===");
            System.out.print("Peso (kg): ");
            double peso1 = sc.nextDouble();
            System.out.print("Largo (cm): ");
            double largo1 = sc.nextDouble();
            System.out.print("Ancho (cm): ");
            double ancho1 = sc.nextDouble();
            System.out.print("Alto (cm): ");
            double alto1 = sc.nextDouble();
            sc.nextLine(); // limpiar buffer
            System.out.print("Zona (COSTA, SIERRA, ORIENTE, GALAPAGOS): ");
            String zona1 = sc.nextLine();

            Paquete p1 = new PaqueteNacional(peso1, largo1, ancho1, alto1, zona1);

            System.out.println("\n=== Envío Nacional a GALÁPAGOS ===");
            Paquete p2 = new PaqueteNacional(4.5, 60, 40, 30, "GALAPAGOS");

            System.out.println("\n=== Envío Internacional a EUROPE ===");
            System.out.print("Peso (kg): ");
            double peso2 = sc.nextDouble();
            System.out.print("Largo (cm): ");
            double largo2 = sc.nextDouble();
            System.out.print("Ancho (cm): ");
            double ancho2 = sc.nextDouble();
            System.out.print("Alto (cm): ");
            double alto2 = sc.nextDouble();
            sc.nextLine();
            System.out.print("Región (LATAM, NORTH_AMERICA, EUROPE, ASIA, AFRICA, OCEANIA): ");
            String region = sc.nextLine();
            System.out.print("Tipo contenido (DOCUMENTOS, ELECTRONICA, TEXTILES, OTRO): ");
            String tipo = sc.nextLine();

            Paquete p3 = new PaqueteInternacional(peso2, largo2, ancho2, alto2, region, tipo);

            // --- 2. Mostrar resumen usando polimorfismo ---
            System.out.println("\n=== RESÚMENES ===");
            System.out.println(p1.resumen());
            System.out.println(p2.resumen());
            System.out.println(p3.resumen());

            // --- 3. Intentar crear un paquete internacional de 35 kg ---
            System.out.println("\nIntentando crear paquete internacional de 35 kg...");
            try {
                Paquete p4 = new PaqueteInternacional(35, 50, 50, 50, "ASIA", "ELECTRONICA");
            } catch (IllegalArgumentException e) {
                System.out.println("Error al crear paquete: " + e.getMessage());
            }

            // --- 4. Demostrar encapsulamiento  ---
            System.out.println("\nIntentando modificar con valor inválido...");
            if (p1 instanceof PaqueteNacional) {
                try {
                    ((PaqueteNacional) p1).setZona("MARTE");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error al modificar zona: " + e.getMessage());
                }
            }

        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        } finally {
        }
    }
}
