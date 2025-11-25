//Lista enlazada simple para manejar las cartas en mano de un jugador
public class ListaEnlazadaMano {
    private NodoMano cabeza;
    private int tamaño;

    public class NodoMano {
        public Carta carta;
        public NodoMano siguiente;

        public NodoMano(Carta carta) {
            this.carta = carta;
            this.siguiente = null;
        }
    }

    public ListaEnlazadaMano() {
        this.cabeza = null;
        this.tamaño = 0;
    }

    //Agrega una carta al final de la lista
    public void agregarCarta(Carta nuevaCarta) {
        NodoMano nuevoNodo = new NodoMano(nuevaCarta);
        if (cabeza == null) {
            cabeza = nuevoNodo;
        } else {
            NodoMano actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevoNodo;
        }
        tamaño++;
    }

    //Obtiene la carta en una posición específica
    public Carta obtenerCarta(int indice) {
        if (indice < 0 || indice >= tamaño) {
            return null;
        }
        NodoMano actual = cabeza;
        for (int i = 0; i < indice; i++) {
            actual = actual.siguiente;
        }
        return actual.carta;
    }

    //Obtiene el tamaño de la lista
    public int obtenerTamaño() {
        return tamaño;
    }

    //Verifica si la lista está vacía
    public boolean estaVacia() {
        return cabeza == null;
    }

    //Obtiene la cabeza de la lista (para recorrer)
    public NodoMano getCabeza() {
        return cabeza;
    }

    //Muestra todas las cartas en la mano
    public void mostrarMano() {
        NodoMano actual = cabeza;
        while (actual != null) {
            System.out.println(actual.carta);
            actual = actual.siguiente;
        }
    }
}