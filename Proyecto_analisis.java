/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyecto_analisis;


import java.util.Scanner;

public class Proyecto_analisis {

    public static void main(String[] args) {
        Metodos grafo = new Metodos();
        Scanner sc = new Scanner(System.in);
        int contadorId = 1;

        grafo.insertarVertice("A");
        grafo.insertarVertice("B");
        grafo.insertarVertice("C");
        grafo.insertarVertice("D");
        grafo.insertarVertice("E");
        grafo.insertarVertice("F");

        grafo.buscarVertice("A").tipoSede = "Bomberos";
        grafo.buscarVertice("F").tipoSede = "Policia";
        grafo.buscarVertice("D").tipoSede = "Cruz Roja";

        conectar(grafo, "A", "B", 5);
        conectar(grafo, "B", "C", 4);
        conectar(grafo, "A", "D", 6);
        conectar(grafo, "B", "E", 3);
        conectar(grafo, "C", "F", 6);
        conectar(grafo, "D", "E", 4);
        conectar(grafo, "E", "F", 5);

        int opcion = -1;
        while (opcion != 0) {
            System.out.println();
            System.out.println("1. Reportar emergencia");
            System.out.println("2. Ver historial");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1) {
                System.out.print("Vertice del incidente (A-F): ");
                Vertice incidente = grafo.buscarVertice(sc.nextLine().toUpperCase());
                System.out.print("Tipo (Bomberos / Policia / Cruz Roja): ");
                String tipo = sc.nextLine();

                if (incidente == null) {
                    System.out.println("Ese vertice no existe");
                } else {
                    HiloEmergencia h = new HiloEmergencia(contadorId, tipo, incidente, grafo);
                    contadorId++;
                    h.start();
                }
            }

            if (opcion == 2) {
                NodoHistorial n = grafo.primeraH();
                if (n == null) {
                    System.out.println("El historial esta vacio");
                } else {
                    n.imprimir();
                    String op = "";
                    while (!op.equals("x")) {
                        System.out.print("(s) siguiente, (a) anterior, (p) primera, (u) ultima, (x) salir: ");
                        op = sc.nextLine();
                        if (op.equals("s")) {
                            grafo.siguienteH().imprimir();
                        }
                        if (op.equals("a")) {
                            grafo.anteriorH().imprimir();
                        }
                        if (op.equals("p")) {
                            grafo.primeraH().imprimir();
                        }
                        if (op.equals("u")) {
                            grafo.ultimaH().imprimir();
                        }
                    }
                }
            }
        }
        sc.close();
        System.exit(0);
    }

    // arco en ambos sentidos
    static void conectar(Metodos grafo, String a, String b, int peso) {
        Vertice o = grafo.buscarVertice(a);
        Vertice d = grafo.buscarVertice(b);
        grafo.insertarArco(o, d, peso);
        grafo.insertarArco(d, o, peso);
    }
}
