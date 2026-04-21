package parcial;

public class Parcial {

    public class NodoArbol {

        int valor;
        NodoArbol izquierdo;
        NodoArbol derecho;

        public NodoArbol(int valor) {
            this.valor = valor;
            izquierdo = null;
            derecho = null;
        }
    }

    NodoArbol raiz;

    public Parcial() {
        raiz = null;
    }

    public NodoArbol insertar(NodoArbol nodo, int valor) {
    if (nodo == null) {
        return new NodoArbol(valor);
    }
    if (valor < nodo.valor) {
        nodo.izquierdo = insertar(nodo.izquierdo, valor);
    } else {
        nodo.derecho = insertar(nodo.derecho, valor);
    }
    return nodo;
}

    public void inOrden(NodoArbol nodo) {
        if (nodo != null) {
            inOrden(nodo.izquierdo);
            System.out.print(nodo.valor + " ");
            inOrden(nodo.derecho);
        }
    }

    public int contarHojas(NodoArbol nodo) {
        if (nodo == null) {
            return 0;
        }
        if (nodo.izquierdo == null && nodo.derecho == null) {
            return 1;
        }
        return contarHojas(nodo.izquierdo) + contarHojas(nodo.derecho);
    }

    public NodoArbol eliminar(NodoArbol nodo, int valor) {
        if (nodo == null) {
            return nodo;
        }
        if (valor < nodo.valor) {
            nodo.izquierdo = eliminar(nodo.izquierdo, valor);
        } else if (valor > nodo.valor) {
            nodo.derecho = eliminar(nodo.derecho, valor);
        } else {
            if (nodo.izquierdo == null) {
                return nodo.derecho;
            }
            if (nodo.derecho == null) {
                return nodo.izquierdo;
            }
            nodo.valor = encontrarMin(nodo.derecho);
            nodo.derecho = eliminar(nodo.derecho, nodo.valor);
        }
        return nodo;
    }

    private int encontrarMin(NodoArbol nodo) {
        while (nodo.izquierdo != null) {
            nodo = nodo.izquierdo;
        }
        return nodo.valor;
    }

    public static void main(String[] args) {

        Parcial arbol = new Parcial();

        int[] datos = {55, 25, 75, 15, 35, 65, 8555, 25, 75, 15, 35, 65, 85};
        System.out.println("Valores a ingresar:");
        for (int valor : datos) {
            arbol.raiz = arbol.insertar(arbol.raiz, valor);
            System.out.print(valor + " ");
        }

        System.out.print("\nArbol In-Orden: ");
        arbol.inOrden(arbol.raiz);

        System.out.println("\nCantidad de hojas: " + arbol.contarHojas(arbol.raiz));

        arbol.raiz = arbol.insertar(arbol.raiz, 30);

        System.out.print("Arbol In-Orden actualizado: ");
        arbol.inOrden(arbol.raiz);

        arbol.raiz = arbol.eliminar(arbol.raiz, 65);

        System.out.println("\nArbol eliminando el nodo 65:");
        arbol.inOrden(arbol.raiz);
    }

}
