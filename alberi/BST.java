package alberi;

import liste.List;
import liste.Queue;

public class BST<T extends Comparable<T>> {
    private class NodoAlbero {
        private NodoAlbero sx;
        private final T dato;
        private NodoAlbero dx;
        
        public NodoAlbero(T dato) {
            this.sx = null;
            this.dato = dato;
            this.dx = null;
        }

        public NodoAlbero(NodoAlbero sx, T dato) {
            this.sx = sx;
            this.dato = dato;
            this.dx = null;
        }

        public NodoAlbero(T dato, NodoAlbero dx) {
            this.sx = null;
            this.dato = dato;
            this.dx = dx;
        }

        public NodoAlbero(NodoAlbero sx, T dato, NodoAlbero dx) {
            this.sx = sx;
            this.dato = dato;
            this.dx = dx;
        }

        public T getDato() {
            return dato;
        }

        public NodoAlbero getSx() {
            return sx;
        }

        public NodoAlbero getDx() {
            return dx;
        }

        public void setSx(NodoAlbero sx) {
            this.sx = sx;
        }

        public void setDx(NodoAlbero dx) {
            this.dx = dx;
        }
    }
    
    private NodoAlbero radice;

    public boolean cerca(T dato) {
        return cercaAux(dato, this.radice);
    }

    private boolean cercaAux(T dato, NodoAlbero n) {
        if (n == null) return false;
        if (n.getDato().compareTo(dato) == 0) return true;
        if (n.getDato().compareTo(dato) > 0) return cercaAux(dato, n.getSx());
        return cercaAux(dato, n.getDx());
    }

    public void inserisci(T dato) {
        if (this.radice == null) this.radice = new NodoAlbero(dato);
        else inserisciAux(dato, this.radice);
    }

    private void inserisciAux(T dato, NodoAlbero n) {
        int cmp = n.getDato().compareTo(dato);
        if (cmp > 0) {
            if (n.getSx() == null) n.setSx(new NodoAlbero(dato));
            else inserisciAux(dato, n.getSx());
        }
        else if (cmp < 0) {
            if (n.getDx() == null) n.setDx(new NodoAlbero(dato));
            else inserisciAux(dato, n.getDx());
        }
    }


    public List<T> toListBFS(){
        List<T> risultato = new List<>();
        if (this.radice != null) {
            Queue<NodoAlbero> coda = new Queue<>();
            coda.enqueue(this.radice);
            while (!coda.isEmpty()) {
                NodoAlbero estratto = coda.dequeue();
                if (estratto == null) continue;
                risultato.add(estratto.getDato());
                coda.enqueue(estratto.getSx());
                coda.enqueue(estratto.getDx());
            }
        }
        return risultato;
    }

    public List<T> heapSort(){
        List<T> risultato = new List<>();
        List<T> lista = toListBFS();
        int index = (lista.length() / 2) - 1;

        for (int i = index; i >= 0; i--) {
            heapify(i, lista);
        }

        while (!lista.isEmpty()){
            lista.swap(0, lista.length() -1);
            risultato.insert(lista.get(lista.length() -1), 0);
            lista.remove(lista.length() -1);
            heapify(0, lista);
        }
        return risultato;
    }

    public void heapify(int index , List<T> lista){
        int idxSinistra = (index * 2) +1;
        int idxDestra = (index * 2 ) +2;

        if (idxSinistra >= lista.length()) return;

        T e = lista.get(index);
        T sx = lista.get(idxSinistra);

        if (idxDestra >= lista.length()) {
            if (sx.compareTo(e) > 0) {
                lista.swap(index, idxSinistra);
                heapify(idxSinistra, lista);
            }
            return;
        }

        T dx = lista.get(idxDestra);

        if (sx.compareTo(e) > 0 && sx.compareTo(dx) > 0){
            lista.swap(index, idxSinistra);
            heapify(idxSinistra, lista);
 
        }
        else if (dx.compareTo(e) > 0 && dx.compareTo(sx) > 0){
            lista.swap(index, idxDestra);
            heapify(idxDestra, lista);
            
        }
    }
    
    
   public static void main(String[] args) {
        BST<Integer> bst = new BST<>();

        bst.inserisci(10);
        bst.inserisci(5);
        bst.inserisci(15);
        bst.inserisci(2);
        bst.inserisci(7);
        bst.inserisci(12);
        bst.inserisci(20);
        bst.inserisci(3);
        bst.inserisci(7);
        bst.inserisci(1);
        bst.inserisci(9);


        bst.heapSort().stampaLista();
   }
}