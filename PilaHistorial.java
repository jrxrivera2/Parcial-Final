//Implementación de una pila LIFO para el historial de cartas jugadas
public class PilaHistorial {
    private NodoPila cima;
    private int tamaño;

    private class NodoPila {
        Carta carta;
        NodoPila siguiente;

        NodoPila(Carta carta) {
            this.carta = carta;
            this.siguiente = null;
        }
    }

    public PilaHistorial() {
        this.cima = null;
        this.tamaño = 0;
    }

    //Agrega una carta al tope de la pila
    public void apilar(Carta carta) {
        NodoPila nuevoNodo = new NodoPila(carta);
        nuevoNodo.siguiente = cima;
        cima = nuevoNodo;
        tamaño++;
    }

    //Remueve y retorna la carta del tope de la pila
    public Carta desapilar() {
        if (cima == null) {
            return null;
        }
        Carta carta = cima.carta;
        cima = cima.siguiente;
        tamaño--;
        return carta;
    }

    //Retorna la carta del tope sin removerla
    public Carta verCima() {
        return cima != null ? cima.carta : null;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public int obtenerTamaño() {
        return tamaño;
    }

    //Muestra las últimas cartas jugadas, las más recientes primero
    public void mostrarUltimasJugadas(int cantidad) {
        System.out.println("Últimas " + cantidad + " cartas jugadas:");
        NodoPila actual = cima;
        int contador = 0;
        while (actual != null && contador < cantidad) {
            System.out.println((contador + 1) + ". " + actual.carta);
            actual = actual.siguiente;
            contador++;
        }
    }
}