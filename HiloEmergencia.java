/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto_analisis;

/**
 *
 * @author aboga
 */
import java.util.ArrayList;

public class HiloEmergencia extends Thread {

    int id;
    String tipo;
    Vertice incidente;
    Metodos grafo;

    public HiloEmergencia(int id, String tipo, Vertice incidente, Metodos grafo) {
        this.id = id;
        this.tipo = tipo;
        this.incidente = incidente;
        this.grafo = grafo;
    }

    // Busca la sede del tipo requerido con menor costo.
    // desdeSede = true: ruta de la sede al incidente. false: del incidente a la sede.
    private Vertice buscarSede(boolean desdeSede, ArrayList<Vertice> mejorRuta) {
        Vertice mejorSede = null;
        int mejorCosto = 999999999;

        Vertice aux = grafo.inicio;
        while (aux != null) {
            if (aux.tipoSede != null && aux.tipoSede.equals(tipo)) {
                ArrayList<Vertice> rutaTemp = new ArrayList<>();
                int costo;
                if (desdeSede) {
                    costo = grafo.caminoMinimo(aux, incidente, rutaTemp);
                } else {
                    costo = grafo.caminoMinimo(incidente, aux, rutaTemp);
                }
                if (costo >= 0 && costo < mejorCosto) {
                    mejorCosto = costo;
                    mejorSede = aux;
                    mejorRuta.clear();
                    mejorRuta.addAll(rutaTemp);
                }
            }
            aux = aux.sig;
        }
        return mejorSede;
    }

    private void recorrer(ArrayList<Vertice> ruta) throws InterruptedException {
        for (int i = 0; i < ruta.size(); i++) {
            System.out.println("[#" + id + "] Pasando por " + ruta.get(i).nombre);
            Thread.sleep(800);
        }
    }

    public void run() {
        String sedeSalida = "Ninguna";
        String sedeRegreso = "Ninguna";
        String estado = "Atendida";

        try {
            ArrayList<Vertice> rutaIda = new ArrayList<>();
            Vertice salida = buscarSede(true, rutaIda);

            if (salida == null) {
                estado = "Sin ruta de ida";
                System.out.println("[#" + id + "] No hay sede de " + tipo + " que llegue al incidente");
            } else {
                sedeSalida = salida.nombre;
                System.out.println("[#" + id + "] Sale de " + sedeSalida + " hacia " + incidente.nombre);
                recorrer(rutaIda);

                System.out.println("[#" + id + "] Atendiendo incidente en " + incidente.nombre);
                Thread.sleep(1500);

                ArrayList<Vertice> rutaRegreso = new ArrayList<>();
                Vertice regreso = buscarSede(false, rutaRegreso);

                if (regreso == null) {
                    estado = "Sin ruta de regreso";
                    System.out.println("[#" + id + "] No tiene ruta de regreso");
                } else {
                    sedeRegreso = regreso.nombre;
                    System.out.println("[#" + id + "] Regresa a " + sedeRegreso);
                    recorrer(rutaRegreso);
                    System.out.println("[#" + id + "] Emergencia completada");
                }
            }
        } catch (InterruptedException e) {
            estado = "Interrumpida";
        }

        grafo.insertarHistorial(id, tipo, incidente.nombre, sedeSalida, sedeRegreso, estado);
    }
}
