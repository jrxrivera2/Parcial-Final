//Implementación de una cola FIFO para gestionar los turnos de los jugadores
public class ColaTurnos {
    private NodoCola frente;
    private NodoCola fin;
    private int tamaño;

    private class NodoCola {
        String jugador;
        NodoCola siguiente;

        NodoCola(String jugador) {
            this.jugador = jugador;
            this.siguiente = null;
        }
    }

    public ColaTurnos() {
        this.frente = null;
        this.fin = null;
        this.tamaño = 0;
    }

    //Agrega un jugador al final de la cola
    public void encolar(String jugador) {
        NodoCola nuevoNodo = new NodoCola(jugador);
        if (estaVacia()) {
            frente = nuevoNodo;
        } else {
            fin.siguiente = nuevoNodo;
        }
        fin = nuevoNodo;
        tamaño++;
    }

    //Remueve y retorna el jugador del frente de la cola
    public String desencolar() {
        if (estaVacia()) {
            return null;
        }
        String jugador = frente.jugador;
        frente = frente.siguiente;
        if (frente == null) {
            fin = null;
        }
        tamaño--;
        return jugador;
    }

    //Retorna el jugador del frente sin removerlo
    public String verFrente() {
        return frente != null ? frente.jugador : null;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int obtenerTamaño() {
        return tamaño;
    }

    //Reinicia la cola con los jugadores básicos jugador y dealer
    public void inicializarTurnos(String nombreJugador) {
        encolar(nombreJugador);
        encolar("Dealer");
    }
}