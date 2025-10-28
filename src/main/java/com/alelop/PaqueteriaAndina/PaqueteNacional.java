package com.alelop.PaqueteriaAndina;
/*
 * Author : Alejandra López
 * Descripción: La clase "Paquete Nacional" Representa los envíos dentro del país
 * */

public class PaqueteNacional extends Paquete {
    private String zona;

    /* Constructor
     *@param (peso, largo, ancho, alto, contenido)
     * */
    // El constructor DEBE estar dentro de la clase
    public PaqueteNacional(double peso, double largo, double ancho, double alto, String contenido){
        super(peso, largo, ancho, alto, contenido);
        setZona(zona); // Usa el setter para validar la zona
    }

    // Método setter para la zona
    public void setZona(String zona) {
        // Asigna a una variable local para la validación/normalización
        String zonaNormalizada = zona.toUpperCase();

        if (!zonaNormalizada.equals("COSTA") && !zonaNormalizada.equals("SIERRA") &&
                !zonaNormalizada.equals("ORIENTE") && !zonaNormalizada.equals("GALAPAGOS")) {
            throw new IllegalArgumentException("Zona inválida. Debe ser COSTA, SIERRA, ORIENTE o GALAPAGOS.");
        }
        // Asigna al atributo de la clase
        this.zona = zonaNormalizada;
    }


    /* Método que sobreescribe (asumo que sobreescribe un método abstracto o de la superclase)
     *@param calcularCosto, costoBase, recargoZona
     */
    //
    public double calcularCosto() {
        //
        double costoBase = 3.00 + (1.20 * getPeso());
        double recargoZona = 0.0;

        // Usa el atributo de la clase (this.zona)
        switch (this.zona) {
            case "ORIENTE":
                recargoZona = 2.00;
                break;
            case "GALAPAGOS":
                recargoZona = 6.00;
                break;

        }


        return costoBase + recargoZona;
    }
}