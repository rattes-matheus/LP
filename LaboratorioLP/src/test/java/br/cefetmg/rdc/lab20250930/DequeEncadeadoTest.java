
package br.cefetmg.rdc.lab20250930;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class DequeEncadeadoTest {
    @Test
    public void testDequeEncadeado0() {
        System.out.println("testDequeEncadeado0");
        DequeEncadeado<Integer> deque = new DequeEncadeado();
        if (!deque.estaVazia())
            fail("Era esperada deque vazio.");
        if (deque.tamanho() > 0)
            fail("Era esperado tamanho zero.");

        try {
            deque.obterPrimeiro();
            fail("Devia lançar DequeVazioException");
        } catch (DequeVazioException ex) {
            assertEquals("ERRO! Deque vazia", ex.getMessage());
        }

        try {
            deque.obterUltimo();
            fail("Devia lançar DequeVazioException");
        } catch (DequeVazioException ex) {
            assertEquals("ERRO! Deque vazia", ex.getMessage());
        }
    }

    @Test
    public void testDequeEncadeado1() {
        System.out.println("testDequeEncadeado1");
        DequeEncadeado<Object> deque = new DequeEncadeado();
        assertTrue(deque.estaVazia());
        assertEquals(0, deque.tamanho());
        
        try {
            deque.removerPrimeiro();
            fail("Devia lançar DequeVazioException");
        } catch (DequeVazioException ex) {
            assertEquals("ERRO! Deque vazia", ex.getMessage());
        }

        try {
            deque.removerUltimo();
            fail("Devia lançar DequeVazioException");
        } catch (DequeVazioException ex) {
            assertEquals("ERRO! Deque vazia", ex.getMessage());
        }
    }

    @Test
    public void testDequeEncadeado2() {
        System.out.println("testDequeEncadeado2");
        DequeEncadeado<Integer> deque = new DequeEncadeado();
        int item = 1;
        deque.inserirNoInicio(item);

        assertFalse(deque.estaVazia());
        assertEquals(item, deque.obterPrimeiro());
        assertEquals(item, deque.obterUltimo());
        assertEquals(1, deque.tamanho());
        assertEquals(item, deque.removerPrimeiro());
        assertTrue (deque.estaVazia());
        assertEquals(0, deque.tamanho());
    }
    
    @Test
    public void testDequeEncadeado3() {
        System.out.println("testDequeEncadeado3");
        DequeEncadeado<String> deque = new DequeEncadeado();
        String item = "Maffort";
        deque.inserirNoInicio(item);

        assertFalse(deque.estaVazia());
        assertEquals(item, deque.obterPrimeiro());
        assertEquals(item, deque.obterUltimo());
        assertEquals(1, deque.tamanho());
        assertEquals(item, deque.removerPrimeiro());
        assertTrue (deque.estaVazia());
        assertEquals(0, deque.tamanho());
    }

    
}
