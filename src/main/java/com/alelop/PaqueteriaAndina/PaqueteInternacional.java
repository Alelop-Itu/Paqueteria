package com.alelop.PaqueteriaAndina;
/*
 * Author : Alejandra López
 * Descripción: La clase "PaqueteInternacional" Representa los envíos internacionales
 * */
public class PaqueteInternacional extends Paquete {
    private String region;
    private String tipoContenido;

    public PaqueteInternacional(double peso, double largo, double ancho, double alto, String region, String tipoContenido) {
        // Asumiendo que Paquete requiere 4 argumentos (peso, largo, ancho, alto)
        super(peso, largo, ancho, alto);

        // Validar peso máximo
        if (peso > 30.0) {
            throw new IllegalArgumentException("El peso no puede superar los 30 kg para envíos internacionales.");
        }

        // Normalización y asignación (mejorar el código para usar setters o validar)
        this.region = region;
        this.tipoContenido = tipoContenido;
    }


    public double calcularCosto() {
        double costo = 10.0 + (2.50 * getPeso());

        // Arancel según tipo de contenido
        switch (tipoContenido) {
            case "DOCUMENTOS":
                break;
            case "ELECTRONICA":
                costo += 8;
                break;
            case "TEXTILES":
                costo += 4;
                break;
            default:
                costo += 6;
                break;
        }

        // Recargo por región
        switch (region) {
            case "LATAM":
                costo += 5;
                break;
            case "NORTH_AMERICA":
            case "EUROPE":
                costo += 8;
                break;
            case "ASIA":
            case "AFRICA":
            case "OCEANIA":
                costo += 12;
                break;
        }

        // Recargo volumétrico (asumo que recargoVolumetrico() es un método de Paquete)
        costo += recargoVolumetrico();

        return costo;
    }
}