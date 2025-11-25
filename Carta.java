//Clase que representa una carta de la baraja
 //Contiene número y palo de la carta
public class Carta {
    private String numero;
    private String palo;
    private Carta siguiente;

    public Carta(String numero, String palo) {
        this.numero = numero;
        this.palo = palo;
        this.siguiente = null;
    }

    // Getters y setters
    public String getNumero() { return numero; }
    public String getPalo() { return palo; }
    public Carta getSiguiente() { return siguiente; }
    public void setSiguiente(Carta siguiente) { this.siguiente = siguiente; }

    //Obtiene el valor numérico de la carta para el cálculo del puntaje
    public int obtenerValor() {
        switch (numero) {
            case "A": return 1;  // El As puede valer 1 u 11, se manejará en la lógica del juego
            case "J": case "Q": case "K": return 10;
            default: return Integer.parseInt(numero);
        }
    }

    @Override
    public String toString() {
        return numero + " de " + palo;
    }
}
