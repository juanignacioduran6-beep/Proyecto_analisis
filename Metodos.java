/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author aboga
 */

  import java.util.ArrayList;

public class Metodos {

    Vertice inicio;
    NodoHistorial inicioH;
    NodoHistorial actualH;

    // ---------- GRAFO ----------

    public boolean insertarVertice(String nombre) {
        if (inicio == null) {
            Vertice nuevo = new Vertice(nombre);
            inicio = nuevo;
            return true;
        }
        if (buscarVertice(nombre) == null) {
            Vertice nuevo = new Vertice(nombre);
            nuevo.sig = inicio;
            inicio.ant = nuevo;
            inicio = nuevo;
            return true;
        }
        return false;
    }

    public Vertice buscarVertice(String nombre) {
        Vertice aux = inicio;
        while (aux != null) {
            if (aux.nombre.equals(nombre)) {
                return aux;
            }
            aux = aux.sig;
        }
        return null;
    }

    public boolean insertarArco(Vertice origen, Vertice destino, int peso) {
        if (origen.sigA == null) {
            Arco nuevo = new Arco(peso);
            nuevo.destino = destino;
            origen.sigA = nuevo;
            return true;
        }
        if (buscarArco(origen, destino) == null) {
            Arco nuevo = new Arco(peso);
            nuevo.destino = destino;
            nuevo.sig = origen.sigA;
            origen.sigA.ant = nuevo;
            origen.sigA = nuevo;
            return true;
        }
        return false;
    }

    public Arco buscarArco(Vertice origen, Vertice destino) {
        Arco aux = origen.sigA;
        while (aux != null) {
            if (aux.destino == destino) {
                return aux;
            }
            aux = aux.sig;
        }
        return null;
    }

    public void limpiarMarcas() {
        Vertice aux = inicio;
        while (aux != null) {
            aux.marca = false;
            aux = aux.sig;
        }
    }

    public void profundidad(Vertice grafo) {
        if (grafo == null || grafo.marca == true) {
            return;
        }
        grafo.marca = true;
        Arco aux = grafo.sigA;
        while (aux != null) {
            System.out.println("Origen: " + grafo.nombre);
            System.out.println("Peso: " + aux.peso);
            System.out.println("Destino: " + aux.destino.nombre);
            profundidad(aux.destino);
            aux = aux.sig;
        }
    }

    // Dijkstra. Devuelve el costo y llena "ruta" (origen ... destino).
    // Devuelve -1 si no hay camino.
    public synchronized int caminoMinimo(Vertice origen, Vertice destino, ArrayList<Vertice> ruta) {
        ruta.clear();
        int infinito = 999999999;

        Vertice aux = inicio;
        while (aux != null) {
            aux.distancia = infinito;
            aux.visitado = false;
            aux.anterior = null;
            aux = aux.sig;
        }
        origen.distancia = 0;

        while (true) {
            Vertice actual = null;
            int menor = infinito;
            aux = inicio;
            while (aux != null) {
                if (aux.visitado == false && aux.distancia < menor) {
                    menor = aux.distancia;
                    actual = aux;
                }
                aux = aux.sig;
            }

            if (actual == null || actual == destino) {
                break;
            }
            actual.visitado = true;

            Arco a = actual.sigA;
            while (a != null) {
                Vertice vecino = a.destino;
                if (vecino.visitado == false && actual.distancia + a.peso < vecino.distancia) {
                    vecino.distancia = actual.distancia + a.peso;
                    vecino.anterior = actual;
                }
                a = a.sig;
            }
        }

        if (destino.distancia == infinito) {
            return -1;
        }

        aux = destino;
        while (aux != null) {
            ruta.add(0, aux);
            aux = aux.anterior;
        }
        return destino.distancia;
    }

    // ---------- HISTORIAL (lista circular doble) ----------

    public synchronized void insertarHistorial(int id, String tipo, String ubicacion,
            String sedeSalida, String sedeRegreso, String estado) {
        NodoHistorial nuevo = new NodoHistorial(id, tipo, ubicacion, sedeSalida, sedeRegreso, estado);
        if (inicioH == null) {
            inicioH = nuevo;
            nuevo.sig = nuevo;
            nuevo.ant = nuevo;
        } else {
            NodoHistorial ultimo = inicioH.ant;
            ultimo.sig = nuevo;
            nuevo.ant = ultimo;
            nuevo.sig = inicioH;
            inicioH.ant = nuevo;
        }
        actualH = nuevo;
    }

    public NodoHistorial primeraH() {
        actualH = inicioH;
        return actualH;
    }

    public NodoHistorial ultimaH() {
        if (inicioH != null) {
            actualH = inicioH.ant;
        }
        return actualH;
    }

    public NodoHistorial siguienteH() {
        if (actualH != null) {
            actualH = actualH.sig;
        }
        return actualH;
    }

    public NodoHistorial anteriorH() {
        if (actualH != null) {
            actualH = actualH.ant;
        }
        return actualH;
    }
}  

