package telas;

import java.util.Iterator;

// Lista, Fila e Pilha feitas com nós encadeados
public class Estruturas {

    private static class No<T> {
        T valor;
        No<T> proximo;
        No(T valor) { this.valor = valor; }
    }

    private static <T> Iterator<T> percorrer(No<T> inicio) {
        return new Iterator<T>() {
            No<T> atual = inicio;
            public boolean hasNext() { return atual != null; }
            public T next() {
                T valor = atual.valor;
                atual = atual.proximo;
                return valor;
            }
        };
    }

    public static class Lista<T> implements Iterable<T> {
        private No<T> inicio;
        private int tamanho;

        public void adicionar(T valor) {
            No<T> novo = new No<>(valor);
            if (inicio == null) {
                inicio = novo;
            } else {
                No<T> atual = inicio;
                while (atual.proximo != null) atual = atual.proximo;
                atual.proximo = novo;
            }
            tamanho++;
        }

        public void remover(T valor) {
            No<T> anterior = null;
            for (No<T> atual = inicio; atual != null; anterior = atual, atual = atual.proximo) {
                if (atual.valor == valor) {
                    if (anterior == null) inicio = atual.proximo;
                    else anterior.proximo = atual.proximo;
                    tamanho--;
                    return;
                }
            }
        }

        public int tamanho() { return tamanho; }
        public Iterator<T> iterator() { return percorrer(inicio); }
    }

    // FIFO: entra no fim, sai do início
    public static class Fila<T> implements Iterable<T> {
        private No<T> inicio, fim;

        public void enfileirar(T valor) {
            No<T> novo = new No<>(valor);
            if (inicio == null) inicio = novo;
            else fim.proximo = novo;
            fim = novo;
        }

        public T desenfileirar() {
            if (inicio == null) return null;
            T valor = inicio.valor;
            inicio = inicio.proximo;
            return valor;
        }

        public T frente() { return inicio == null ? null : inicio.valor; }
        public Iterator<T> iterator() { return percorrer(inicio); }
    }

    // LIFO: entra e sai pelo topo
    public static class Pilha<T> implements Iterable<T> {
        private No<T> topo;

        public void empilhar(T valor) {
            No<T> novo = new No<>(valor);
            novo.proximo = topo;
            topo = novo;
        }

        public T desempilhar() {
            if (topo == null) return null;
            T valor = topo.valor;
            topo = topo.proximo;
            return valor;
        }

        public Iterator<T> iterator() { return percorrer(topo); }
    }
}
