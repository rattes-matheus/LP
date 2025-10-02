
package br.cefetmg.rdc.lab20250930;

public interface Deque<T> {
     /**
     * Insere um elemento no inicio da deque.
     * 
     * @param item o elemento que será adicionado.
     */
    public void inserirNoInicio(T item);

    /**
     * Insere um elemento no final da deque.
     * 
     * @param item o elemento que será adicionado.
     */
    public void inserirNoFim(T item);
    
    /**
     * Remove o elemento no início da deque.
     * 
     * @return o elemento no início da deque ou {@code null} se a deque
     * estiver vazia.
     */
    public T removerPrimeiro();
    
    /**
     * Remove o elemento no final da deque.
     * 
     * @return o elemento no final da deque ou {@code null} se a deque
     * estiver vazia.
     */
    public T removerUltimo();
    
    /**
     * Retorna, sem remover, o elemento no início da deque.
     * 
     * @return o primeiro elemento da deque ou {@code null} se a deque
     * estiver vazia.
     */    
    public T obterPrimeiro();

    /**
     * Retorna, sem remover, o elemento no final da deque.
     * 
     * @return o último elemento da deque ou {@code null} se a deque
     * estiver vazia.
     */    
    public T obterUltimo();

    public T[] mostrarElementos();
    
    /** 
     * @return {@code false} se a deque possuir elementos.
     */

    public boolean estaVazia();
    
    /** 
     * @return o número de elementos presentes na deque.
     */
    public int tamanho();
}
