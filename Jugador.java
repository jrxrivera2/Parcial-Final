//Clase que representa a un jugador 
public class Jugador {
    private String nombre;
    private ListaEnlazadaMano cartasMano;
    private int puntaje;
    private boolean plantado;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.cartasMano = new ListaEnlazadaMano();
        this.puntaje = 0;
        this.plantado = false;
    }

    //Agrega una carta a la mano del jugador
    public void recibirCarta(Carta carta) {
        cartasMano.agregarCarta(carta);
        calcularPuntaje();
    }

    //Calcula el puntaje actual considerando los Ases
    private void calcularPuntaje() {
        puntaje = 0;
        int cantidadAses = 0;

        // Sumar valores básicos y contar Ases
        ListaEnlazadaMano.NodoMano actual = cartasMano.getCabeza();
        while (actual != null) {
            int valor = actual.carta.obtenerValor();
            puntaje += valor;
            if (actual.carta.getNumero().equals("A")) {
                cantidadAses++;
            }
            actual = actual.siguiente;
        }

        // Ajustar valor de los Ases (1 u 11)
        for (int i = 0; i < cantidadAses; i++) {
            if (puntaje + 10 <= 21) {
                puntaje += 10;
            }
        }
    }

    //Reinicia la mano para una nueva ronda
    public void reiniciarMano() {
        this.cartasMano = new ListaEnlazadaMano();
        this.puntaje = 0;
        this.plantado = false;
    }

    // Getters
    public String getNombre() { return nombre; }
    public int getPuntaje() { return puntaje; }
    public ListaEnlazadaMano getCartasMano() { return cartasMano; }
    public boolean isPlantado() { return plantado; }
    
    // Setters
    public void setPlantado(boolean plantado) { this.plantado = plantado; }

    //Verifica si el jugador se pasó de 21
    public boolean sePaso() {
        return puntaje > 21;
    }

    //Verifica si el jugador tiene blackjack con 2 cartas
    public boolean tieneBlackjack() {
        return puntaje == 21 && cartasMano.obtenerTamaño() == 2;
    }

    @Override
    public String toString() {
        return nombre + " - Puntaje: " + puntaje + " - Cartas: " + cartasMano.obtenerTamaño();
    }
}