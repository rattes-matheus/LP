package br.cefetmg.rdc.lab20250624;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import br.cefetmg.rdc.lab20250617.DequeCircular;

public class DequeCircularTest {
    @Test
    public void testDequeCircular0() {
        System.out.println("testDequeCircular0");
        DequeCircular deque = new DequeCircular();
        if (!deque.estaVazia())
            fail("Era esperada deque vazia.");
        if (deque.tamanho() > 0)
            fail("Era esperado tamanho zero.");

        if (deque.obterPrimeiro() != null)
            fail("Primeiro elemento deveria ser null.");

        if (deque.obterUltimo() != null)
            fail("Ultimo elemento deveria ser null.");
    }


    @Test
    public void testDequeCircular1() {
        System.out.println("testDequeCircular1");
        DequeCircular deque = new DequeCircular();
        assertTrue(deque.estaVazia());
        assertEquals(0, deque.tamanho());
        assertNull(deque.obterPrimeiro());
        assertNull(deque.obterUltimo());
        assertNull(deque.removerPrimeiro());
        assertNull(deque.removerUltimo());
    }

    @Test
    public void testDequeCircular2() {
        System.out.println("testDequeCircular2");
        DequeCircular deque = new DequeCircular();
        int item = 1;
        deque.inserirNoInicio(item);

        assertFalse(deque.estaVazia());
        assertEquals(item, deque.obterPrimeiro());
        assertEquals(item, deque.obterUltimo());
        assertEquals(1, deque.tamanho());
        assertEquals(item, deque.removerPrimeiro());
        assertTrue (deque.estaVazia());
        assertNull(deque.obterPrimeiro());
        assertNull(deque.removerUltimo());
        assertNull(deque.removerPrimeiro());
        assertNull(deque.removerUltimo());
        assertEquals(0, deque.tamanho());
    }

    @Test
    public void testDequeCircular3() {
        System.out.println("testDequeCircular3");
        DequeCircular deque = new DequeCircular();
        int[] itens = {1, 2};

        for (int i = 0, tamanho = 1; i < itens.length; i++, tamanho++) {
            deque.inserirNoInicio(itens[i]);
            assertFalse(deque.estaVazia());
            assertEquals(tamanho, deque.tamanho());
            assertEquals(itens[i], deque.obterPrimeiro());
            assertEquals(itens[0], deque.obterUltimo());
        }

        for (int i = itens.length - 1, tamanho = itens.length - 1; i >= 0; i--, tamanho--) {
            int item = deque.removerPrimeiro();
            assertEquals (itens[i], item);
            assertEquals(tamanho, deque.tamanho());
        }

        assertTrue(deque.estaVazia());
        assertEquals(0, deque.tamanho());
        assertNull(deque.obterUltimo());
        assertNull(deque.obterUltimo());
        assertNull(deque.removerUltimo());
        assertNull(deque.removerPrimeiro());

        for (int i = 0, tamanho = 1; i < itens.length; i++, tamanho++) {
            deque.inserirNoFim(itens[i]);
            assertFalse(deque.estaVazia());
            assertEquals(tamanho, deque.tamanho());
            assertEquals(itens[0], deque.obterPrimeiro());
            assertEquals(itens[i], deque.obterUltimo());
        }

        for (int i = itens.length - 1, tamanho = itens.length - 1; i >= 0; i--, tamanho--) {
            int item = deque.removerUltimo();
            assertEquals (itens[i], item);
            assertEquals(tamanho, deque.tamanho());
        }

        assertTrue(deque.estaVazia());
        assertEquals(0, deque.tamanho());
        assertNull(deque.obterUltimo());
        assertNull(deque.obterUltimo());
        assertNull(deque.removerUltimo());
        assertNull(deque.removerPrimeiro());
    }
}

