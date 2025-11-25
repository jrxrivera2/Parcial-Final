//Lista enlazada simple que representa la baraja de cartas
//Implementa las operaciones básicas de una lista enlazada
public class ListaEnlazadaBaraja {
    private Carta cabeza; //primero en la lista
    private int tamaño;

    public ListaEnlazadaBaraja() {
        this.cabeza = null;
        this.tamaño = 0;
    }

    //Agrega una carta al final de la lista
    public void agregarCarta(Carta nuevaCarta) {
        if (cabeza == null) {
            cabeza = nuevaCarta;
        } else {
            Carta actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevaCarta); //agrega al final
        }
        tamaño++;
    }

    //Elimina y retorna la primera carta simula robar la carta
    public Carta robarCarta() {
        if (cabeza == null) {
            return null;
        }
        Carta cartaRobada = cabeza;
        cabeza = cabeza.getSiguiente();
        cartaRobada.setSiguiente(null);
        tamaño--;
        return cartaRobada;
    }

    //Verifica si la baraja está vacía
    public boolean estaVacia() {
        return cabeza == null;
    }

    public int obtenerTamaño() {
        return tamaño;
    }

    //Muestra todas las cartas en la baraja

    public void mostrarBaraja() {
        Carta actual = cabeza;
        while (actual != null) {
            System.out.println(actual);
            actual = actual.getSiguiente();
        }
    }
}