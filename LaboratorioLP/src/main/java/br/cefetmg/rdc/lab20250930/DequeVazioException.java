
package br.cefetmg.rdc.lab20250930;


public class DequeVazioException extends RuntimeException {
    public DequeVazioException(){
        super("ERRO! Deque vazia");
    }
}
