import java.util.Scanner;

//Integra todas las estructuras de datos y controla el flujo del juego
public class JuegoBlackjack {
    private ListaEnlazadaBaraja baraja;
    private PilaHistorial historialCartas;
    private ColaTurnos colaTurnos;
    private ArbolDecisionDealer arbolDecision;
    private TablaHashJugadores tablaJugadores;
    private Scanner scanner;

    public JuegoBlackjack() {
        this.baraja = new ListaEnlazadaBaraja();
        this.historialCartas = new PilaHistorial();
        this.colaTurnos = new ColaTurnos();
        this.arbolDecision = new ArbolDecisionDealer();
        this.tablaJugadores = new TablaHashJugadores();
        this.scanner = new Scanner(System.in);
    }

    //nicializa la baraja con 52 cartas
    private void inicializarBaraja() {
        String[] numeros = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
        String[] palos = {"Corazones", "Diamantes", "Picas", "Tréboles"};

        for (String palo : palos) {
            for (String numero : numeros) {
                Carta nuevaCarta = new Carta(numero, palo);
                baraja.agregarCarta(nuevaCarta);
            }
        }
    }

    //Baraja las cartas usando el algoritmo de Fisher-Yates
    private void barajarCartas() {
        // Convertir lista enlazada a array para barajar
        Carta[] cartasArray = new Carta[52];
        Carta actual = baraja.robarCarta();
        int i = 0;
        
        while (actual != null) {
            cartasArray[i++] = actual;
            actual = baraja.robarCarta();
        }

        // Algoritmo de Fisher-Yates
        for (i = cartasArray.length - 1; i > 0; i--) {
            int j = (int) (Math.random() * (i + 1));
            Carta temp = cartasArray[i];
            cartasArray[i] = cartasArray[j];
            cartasArray[j] = temp;
        }

        // Volver a construir la lista enlazada
        for (Carta carta : cartasArray) {
            carta.setSiguiente(null);
            baraja.agregarCarta(carta); //vuelve a llenar la lista
        }
    }

    //Reparte las cartas iniciales a los jugadores
    private void repartirCartasIniciales() {
        for (int i = 0; i < 2; i++) {
            for (String nombreJugador : new String[]{"Jugador", "Dealer"}) {
                Jugador jugador = tablaJugadores.obtener(nombreJugador);
                Carta carta = baraja.robarCarta();
                jugador.recibirCarta(carta);
                historialCartas.apilar(carta);
            }
        }
    }

  private void mostrarManoJugador(Jugador jugador, boolean mostrarTodas) {
    System.out.println("\n" + jugador.getNombre() + " tiene:");
    
    ListaEnlazadaMano cartas = jugador.getCartasMano();
    int tamaño = cartas.obtenerTamaño();
    
    for (int i = 0; i < tamaño; i++) {
        // Para el dealer, mostrar solo la primera carta inicialmente
        if (jugador.getNombre().equals("Dealer") && !mostrarTodas && i == 1) {
            System.out.println("Carta oculta");
        } else {
            System.out.println(cartas.obtenerCarta(i));
        }
    }
    
    if (mostrarTodas || !jugador.getNombre().equals("Dealer")) {
        System.out.println("Puntaje: " + jugador.getPuntaje());
    }
}
    // Ejecuta el turno del jugador que no es el dealer
    private void ejecutarTurnoJugador(Jugador jugador) {
        System.out.println("\n Turno de: " + jugador.getNombre() + " ");
        
        while (!jugador.isPlantado() && !jugador.sePaso()) {
            mostrarManoJugador(jugador, true);
            
            System.out.print("¿Desea otra carta? (s/n): ");
            String respuesta = scanner.nextLine().trim().toLowerCase();
            
            if (respuesta.equals("s")) {
                Carta nuevaCarta = baraja.robarCarta();
                jugador.recibirCarta(nuevaCarta);
                historialCartas.apilar(nuevaCarta);
                
                if (jugador.sePaso()) {
                    System.out.println("¡Te pasaste de 21! Puntaje: " + jugador.getPuntaje());
                    break;
                }
            } else if (respuesta.equals("n")) {
                jugador.setPlantado(true);
                System.out.println(jugador.getNombre() + " se planta.");
            } else {
                System.out.println("Por favor, ingrese 's' para sí o 'n' para no.");
            }
        }
    }

    //Ejecuta el turno del dealer usando el árbol de decisión
    private void ejecutarTurnoDealer(Jugador dealer) {
    System.out.println("\n Turno de: Dealer ");
    mostrarManoJugador(dealer, false);
    
    while (!dealer.isPlantado() && !dealer.sePaso()) {
        String decision = arbolDecision.tomarDecision(dealer.getPuntaje());
        
        if (decision.equals("Pedir carta")) {
            System.out.println("El dealer toma una carta...");
            Carta nuevaCarta = baraja.robarCarta();
            dealer.recibirCarta(nuevaCarta);
            historialCartas.apilar(nuevaCarta);
            
            if (dealer.sePaso()) {
                System.out.println("El dealer se pasó de 21! Puntaje: " + dealer.getPuntaje());
                break;
            }
        } else {
            dealer.setPlantado(true);
            System.out.println("El dealer se planta.");
        }
    }
    
    mostrarManoJugador(dealer, true);
}
    //Determina el ganador de la ronda
    private void determinarGanador(Jugador jugador, Jugador dealer) {
        System.out.println("\n RESULTADOS");
        
        mostrarManoJugador(jugador, true);
        mostrarManoJugador(dealer, true);
        
        int puntajeJugador = jugador.getPuntaje();
        int puntajeDealer = dealer.getPuntaje();
        
        if (jugador.sePaso()) {
            System.out.println("El dealer gana " + jugador.getNombre() + " se pasó de 21.");
        } else if (dealer.sePaso()) {
            System.out.println(jugador.getNombre() + " gana  El dealer se pasó de 21.");
        } else if (puntajeJugador > puntajeDealer) {
            System.out.println(jugador.getNombre() + " gana ");
        } else if (puntajeDealer > puntajeJugador) {
            System.out.println("El dealer gana");
        } else {
            System.out.println("Empate");
        }
    }

    //Método principal que ejecuta el juego completo
    public void ejecutarJuego() {
        System.out.println("Bienvenido a Blackjack");
        System.out.print("Ingrese su nombre: ");
        String nombreJugador = scanner.nextLine();
        
        // Configurar jugadores
        Jugador jugador = new Jugador(nombreJugador);
        Jugador dealer = new Jugador("Dealer");
        
        tablaJugadores.insertar("Jugador", jugador);
        tablaJugadores.insertar("Dealer", dealer);
        colaTurnos.inicializarTurnos(nombreJugador);
        
        // Inicializar y barajar la baraja
        inicializarBaraja();
        barajarCartas();
        
        // Repartir cartas iniciales
        repartirCartasIniciales();
        
        // Ejecutar turnos
        while (!colaTurnos.estaVacia()) {
            String turnoActual = colaTurnos.desencolar();
            
            if (turnoActual.equals(nombreJugador)) {
                ejecutarTurnoJugador(jugador);
            } else {
                ejecutarTurnoDealer(dealer);
            }
        }
        
        // Determinar resultado final
        determinarGanador(jugador, dealer);
        
        // Mostrar historial
        historialCartas.mostrarUltimasJugadas(5);
        
        scanner.close();
    }

    //Método main para ejecutar el juego
    public static void main(String[] args) {
        JuegoBlackjack juego = new JuegoBlackjack();
        juego.ejecutarJuego();
    }
}