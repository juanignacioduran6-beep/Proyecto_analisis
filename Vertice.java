/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author aboga
 */
public class Vertice {

    String nombre;
    String tipoSede;   // null si no es sede
    boolean marca;
    boolean visitado;
    int distancia;
    Vertice anterior;
    Vertice sig;
    Vertice ant;
    Arco sigA;

    public Vertice(String nombre) {
        this.nombre = nombre;
    }
}
