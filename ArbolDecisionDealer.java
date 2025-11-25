//Árbol binario de decisión que determina las acciones del dealer
public class ArbolDecisionDealer {
    private NodoArbol raiz;

    private class NodoArbol {
        int puntajeUmbral;
        String decision;
        NodoArbol izquierdo; // Pedir carta
        NodoArbol derecho;   // Plantarse

        NodoArbol(int puntajeUmbral, String decision) {
            this.puntajeUmbral = puntajeUmbral;
            this.decision = decision;
            this.izquierdo = null;
            this.derecho = null;
        }
    }

    public ArbolDecisionDealer() {
        construirArbolDecision();
    }

    //Construye el árbol de decisión con las reglas del blackjack

    private void construirArbolDecision() {
        // Regla estándar pedir carta con < 17, plantarse con ≥ 17
        raiz = new NodoArbol(17, "Plantarse");
        
        // Si el puntaje es menor a 17, pedir carta
        raiz.izquierdo = new NodoArbol(16, "Pedir carta");
        raiz.izquierdo.izquierdo = new NodoArbol(15, "Pedir carta");
        raiz.izquierdo.izquierdo.izquierdo = new NodoArbol(14, "Pedir carta");
       
        
        // Si el puntaje es 17 o más, plantarse
        raiz.derecho = new NodoArbol(18, "Plantarse");
        raiz.derecho.derecho = new NodoArbol(19, "Plantarse");
        raiz.derecho.derecho.derecho = new NodoArbol(20, "Plantarse");
        raiz.derecho.derecho.derecho.derecho = new NodoArbol(21, "Plantarse");
    }

    //Toma una decisión basada en el puntaje actual del dealer
    public String tomarDecision(int puntajeActual) {
        // Regla simple si tiene menos de 17, pide carta; si tiene 17 o más, se planta
        if (puntajeActual < 17) {
            return "Pedir carta";
        } else {
            return "Plantarse";
        }
    }

    //Recorre recursivamente el árbol para tomar la decisión
    private String evaluarDecision(NodoArbol nodo, int puntaje) {
        if (nodo == null) {
            return "Plantarse"; // Decisión por defecto
        }

        if (puntaje >= 21) {
            return "Plantarse"; // Si tiene 21 o más, siempre se planta
        }

        if (puntaje < nodo.puntajeUmbral) {
            // Si no hay más nodos izquierdos, pedir carta
            if (nodo.izquierdo == null) {
                return "Pedir carta";
            }
            return evaluarDecision(nodo.izquierdo, puntaje);
        } else {
            // Si no hay más nodos derechos, plantarse
            if (nodo.derecho == null) {
                return "Plantarse";
            }
            return evaluarDecision(nodo.derecho, puntaje);
        }
    }
}