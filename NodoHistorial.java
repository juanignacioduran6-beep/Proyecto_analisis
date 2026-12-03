/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_analisis;

/**
 *
 * @author aboga
 */
public class NodoHistorial {

    int id;
    String tipo;
    String ubicacion;
    String sedeSalida;
    String sedeRegreso;
    String estado;
    NodoHistorial sig;
    NodoHistorial ant;

    public NodoHistorial(int id, String tipo, String ubicacion,
            String sedeSalida, String sedeRegreso, String estado) {
        this.id = id;
        this.tipo = tipo;
        this.ubicacion = ubicacion;
        this.sedeSalida = sedeSalida;
        this.sedeRegreso = sedeRegreso;
        this.estado = estado;
    }

    public void imprimir() {
        System.out.println("Emergencia #" + id + " | Tipo: " + tipo + " | Ubicacion: " + ubicacion
                + " | Salio de: " + sedeSalida + " | Regreso a: " + sedeRegreso + " | Estado: " + estado);
    }
}
