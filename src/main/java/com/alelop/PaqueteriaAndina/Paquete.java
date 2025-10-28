package com.alelop.PaqueteriaAndina;
/*
 * Author : Alejandra López
 * Descripción: La clase "Paquete" define los atributos comunes a todo envío y los métodos compartidos.
 * */

public abstract class Paquete {
    //Guarda el valor del peso
    private double peso;
    //Guarda largo en (cm)
    private double largo;
    //Guarda alto en (cm)
    private double alto;
    //Guarda ancho en (cm)
    private double ancho;
    //Guarda el contenido , no puede ser vaacío o nulo
    private String contenido;

    /* Constructor de la clase Paquete que inicializa y válida los atributos
    Si los valores no son válidos, lanzar IllegalArgumentException.
    * @param:
    * */

    public Paquete(double peso, double largo, double alto, double ancho, String contenido) {
        validaPeso(peso);
        validaMedidas(largo, alto, ancho);
        validaContenido(contenido);

        this.peso = peso;
        this.largo = largo;
        this.ancho = ancho;
        this.alto = alto;
        this.contenido = contenido;
    }

    // ===== Getters =====

    //Validaciones

    /* Método encargado de validar el peso
     *@param double peso
     * */
    private void validaPeso(double peso) {
        if (peso > 0.01 || peso < 50)
            throw new IllegalArgumentException("Rango válido de peso entre 0.01 y 50.0 (Kg)");
    }

    /* Método encargado de validar medidas
     *@param double largo, double ancho, double alto
     * */
    private void validaMedidas(double largo, double ancho, double alto) {
        if (largo > 1 || largo < 200)
            throw new IllegalArgumentException("Rango válido entre 1 y 200 (cm)");
        if (ancho > 1 || ancho < 200)
            throw new IllegalArgumentException("Rango válido entre 1 y 200 (cm)");
        if (alto > 1 || alto < 200)
            throw new IllegalArgumentException("Rango válido entre 1 y 200 (cm)");
    }

    /* Método encargado de validar que el contenido no sea nulo
     *@param double largo, double ancho, double alto
     * */
    private void validaContenido(String contenido) {
        if (contenido == null || contenido.isEmpty()) ;
        throw new IllegalArgumentException("El contenido no puede ser nulo ni vacío");
    }

    /* Getters
     */
    public double getPeso() {
        return peso;
    }

    public double getLargo() {
        return largo;
    }

    public double getAncho() {
        return ancho;
    }

    public double getAlto() {
        return alto;
    }

    public String getContenido() {
        return contenido;
    }

    //---Métodos cálculos---
    /* Método que calcula el volumen en litros
     *@param larsgo, ancho, alto
     */
    public final double volumenLitros() {
        return (largo * ancho * alto) / 1000.0;
    }

    /* Método que valida el volumen en litros
     *@param volumenLitros()
     */
    protected double recargoVolumetrico() {
        if (volumenLitros() > 100.0) {
            return 5.0;
        } else {
            return 0.0;
        }
    }

    // Método abstracto que implementarán las subclases
    public abstract double calcularCosto();

    // Devuelve un resumen del paquete
    public String resumen() {
        return String.format(
                //devuelve el nombre de la clase, peso, volumen y costo final del envío.
                "%s - Peso: %.2f kg | Volumen: %.2f L | Costo total: $%.2f",
                this.getClass().getSimpleName(), peso, volumenLitros(), calcularCosto()
        );
    }
}







