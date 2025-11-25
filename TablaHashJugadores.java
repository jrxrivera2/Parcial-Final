//Implementación de tabla hash para almacenar información de los jugadores
public class TablaHashJugadores {
    private EntradaHash[] tabla;
    private int capacidad;
    private int tamaño;

    private class EntradaHash {
        String clave; // Nombre del jugador
        Jugador valor;
        EntradaHash siguiente;

        EntradaHash(String clave, Jugador valor) {
            this.clave = clave;
            this.valor = valor;
            this.siguiente = null;
        }
    }

    public TablaHashJugadores(int capacidad) {
        this.capacidad = capacidad;
        this.tabla = new EntradaHash[capacidad];
        this.tamaño = 0;
    }

    public TablaHashJugadores() {
        this(16); // Capacidad por defecto
    }

    //Función hash simple para distribuir las claves
    private int calcularHash(String clave) {
        return Math.abs(clave.hashCode()) % capacidad;
    }

    //Inserta o actualiza un jugador en la tabla hash
    public void insertar(String clave, Jugador valor) {
        int indice = calcularHash(clave);
        EntradaHash entrada = tabla[indice];

        // Buscar si ya existe la clave
        while (entrada != null) {
            if (entrada.clave.equals(clave)) {
                entrada.valor = valor; // Actualizar
                return;
            }
            entrada = entrada.siguiente;
        }

        // Insertar nueva entrada al inicio de la lista
        EntradaHash nuevaEntrada = new EntradaHash(clave, valor);
        nuevaEntrada.siguiente = tabla[indice];
        tabla[indice] = nuevaEntrada;
        tamaño++;
    }

    //Obtiene un jugador por su nombre
    public Jugador obtener(String clave) {
        int indice = calcularHash(clave);
        EntradaHash entrada = tabla[indice];

        while (entrada != null) {
            if (entrada.clave.equals(clave)) {
                return entrada.valor;
            }
            entrada = entrada.siguiente;
        }
        return null; // No encontrado
    }

    //Verifica si un jugador existe en la tabla
    public boolean contiene(String clave) {
        return obtener(clave) != null;
    }

    public int obtenerTamaño() {
        return tamaño;
    }

    public boolean estaVacia() {
        return tamaño == 0;
    }
}