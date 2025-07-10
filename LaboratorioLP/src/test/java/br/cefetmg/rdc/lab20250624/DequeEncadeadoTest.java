package br.cefetmg.rdc.lab20250624;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import br.cefetmg.rdc.lab20250617.DequeEncadeado;

public class DequeEncadeadoTest {
    @Test
    public void testDequeEncadeado0() {
        System.out.println("testDequeEncadeado0");
        DequeEncadeado deque = new DequeEncadeado();
        if (!deque.estaVazia())
            fail("Era esperada deque vazio.");
        if (deque.tamanho() > 0)
            fail("Era esperado tamanho zero.");

        if (deque.obterPrimeiro() != null)
            fail("Primeiro elemento deveria ser null.");

        if (deque.obterUltimo() != null)
            fail("Ultimo elemento deveria ser null.");
    }

    @Test
    public void testDequeEncadeado1() {
        System.out.println("testDequeEncadeado1");
        DequeEncadeado deque = new DequeEncadeado();
        assertTrue(deque.estaVazia());
        assertEquals(0, deque.tamanho());
        assertNull(deque.obterPrimeiro());
        assertNull(deque.obterUltimo());
        assertNull(deque.removerPrimeiro());
        assertNull(deque.removerUltimo());
    }

    @Test
    public void testDequeEncadeado2() {
        System.out.println("testDequeEncadeado2");
        DequeEncadeado deque = new DequeEncadeado();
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
    public void testDequeEncadeado3() {
        System.out.println("testDequeEncadeado3");
        DequeEncadeado deque = new DequeEncadeado();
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

