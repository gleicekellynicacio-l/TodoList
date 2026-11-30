
package br.com.taskmanager.repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class GenericRepository<T> {

    private final List<T> elementos = new ArrayList<>();

    public void adicionar(T elemento) {
        elementos.add(elemento);
    }

    public List<T> listar() {
        return new ArrayList<>(elementos);
    }

    public void remover(T elemento) {
        elementos.remove(elemento);
    }

    public boolean existe(T elemento) {
        return elementos.contains(elemento);
    }

    public int quantidade() {
        return elementos.size();
    }

    // Recebe elementos de T ou de qualquer subtipo de T
    public void adicionarTodos(Collection<? extends T> novosElementos) {
        elementos.addAll(novosElementos);
    }

    // Copia elementos para uma coleção que aceita T ou supertipo de T
    public void copiarPara(Collection<? super T> destino) {
        destino.addAll(elementos);
    }

    public int quantidadeDeElementos(Collection<?> colecao) {
        return colecao.size();
    }
}
