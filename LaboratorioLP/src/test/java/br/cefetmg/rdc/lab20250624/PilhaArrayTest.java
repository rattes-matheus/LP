package br.cefetmg.rdc.lab20250624;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import br.cefetmg.rdc.lab20250617.PilhaArray;

public class PilhaArrayTest {
    @Test
    public void testPilhaArray0() {
        System.out.println("testPilhaArray0");
        PilhaArray pilha = new PilhaArray();
        if (!pilha.estaVazia())
            fail("Era esperada pilha vazia.");

        if (pilha.tamanho() > 0)
            fail("Era esperado tamanho zero.");

        if (pilha.obterNoTopo() != null)
            fail("Elemento no topo deveria ser null.");
    }

    @Test
    public void testPilhaArray1() {
        System.out.println("testPilhaArray1");
        PilhaArray pilha = new PilhaArray();
        assertTrue(pilha.estaVazia());
        assertEquals(0, pilha.tamanho());
        assertNull(pilha.obterNoTopo());
        assertNull(pilha.desempilhar());
    }

    @Test
    public void testPilhaArray2() {
        System.out.println("testPilhaArray2");
        PilhaArray pilha = new PilhaArray();
        int item = 1;
        pilha.empilhar(item);

        assertFalse(pilha.estaVazia());
        assertEquals(1, pilha.tamanho());
        assertEquals(item, pilha.obterNoTopo());
        assertEquals(item, pilha.desempilhar());
        assertTrue(pilha.estaVazia());
        assertEquals(0, pilha.tamanho());
    }

    @Test
    public void testPilhaArray3() {
        System.out.println("testPilhaArray3");
        PilhaArray pilha = new PilhaArray();
        int[] itens = {1, 2};

        for (int i = 0, tamanho = 1; i < itens.length; i++, tamanho++) {
            pilha.empilhar(itens[i]);
            assertFalse(pilha.estaVazia());
            assertEquals(tamanho, pilha.tamanho());
            assertEquals(itens[i], pilha.obterNoTopo());
        }

        for (int i = itens.length - 1, tamanho = itens.length - 1; i >= 0; i--, tamanho--) {
            int item = pilha.desempilhar();
            assertEquals(itens[i], item);
            assertEquals(tamanho, pilha.tamanho());
        }

        assertTrue(pilha.estaVazia());
        assertEquals(0, pilha.tamanho());
        assertNull(pilha.obterNoTopo());
        assertNull(pilha.desempilhar());
    }
}
