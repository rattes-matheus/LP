
package br.cefetmg.rdc.lab20250930;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class DequeCircularTest {
    @Test
    public void testDequeCircular0() {
        System.out.println("testDequeCircular0");
        DequeCircular<Integer> deque = new DequeCircular();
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
    public void testDequeCircular1() {
        System.out.println("testDequeCircular1");
        DequeCircular<Object> deque = new DequeCircular();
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
    public void testDequeCircular2() {
        System.out.println("testDequeCircular2");
        DequeCircular<Integer> deque = new DequeCircular();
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
    public void testDequeCircular3() {
        System.out.println("testDequeCircular3");
        DequeCircular<String> deque = new DequeCircular();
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

    @Test
    public void testDequeCircular4() {
        System.out.println("testDequeCircular4");
        DequeCircular<Integer> deque = new DequeCircular();

        for (int i = 0; i < 10; i++)
            deque.inserirNoInicio(i);

        try {
            deque.inserirNoInicio(1);
            fail("Devia lançar IllegalStateException");
        } catch (IllegalStateException ex) {
            assertEquals("Deque cheia", ex.getMessage());
        }
    }

    @Test
    public void testDequeCircular5() {
        System.out.println("testDequeCircular5");
        DequeCircular<Integer> deque = new DequeCircular();

        int[] itens = {5, 7, 1, 2, 9};

        for (int i = 0; i < itens.length; i++)
            deque.inserirNoInicio(itens[i]);

        Integer[] comparableItens = {9, 2, 1, 7, 5};

        assertArrayEquals(comparableItens, deque.mostrarElementos());
    }

    @Test
    public void testDequeCircular6() {
        System.out.println("testDequeCircular6");
        DequeCircular<Integer> deque = new DequeCircular();

        try {
            deque.mostrarElementos();
            fail("Deveria lançar DequeVazioException");
        } catch (DequeVazioException ex) {
            assertEquals("ERRO! Deque vazia", ex.getMessage());
        }

    }
}
