package br.cefetmg.rdc.lab20250624;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import br.cefetmg.rdc.lab20250617.PilhaEncadeada;

public class PilhaEncadeadaTest {

    @Test
    public void testPilhaEncadeada0() {
        System.out.println("testPilhaEncadeada0");
        PilhaEncadeada pilha = new PilhaEncadeada();
        if (!pilha.estaVazia())
            fail("Era esperada pilha vazia.");

        if (pilha.tamanho() > 0)
            fail("Era esperado tamanho zero.");

        if (pilha.obterNoTopo() != null)
            fail("Elemento no topo deveria ser null.");
    }

    @Test
    public void testPilhaEncadeada1() {
        System.out.println("testPilhaEncadeada1");
        PilhaEncadeada pilha = new PilhaEncadeada();
        assertTrue(pilha.estaVazia());
        assertEquals(0, pilha.tamanho());
        assertNull(pilha.obterNoTopo());
        assertNull(pilha.desempilhar());
    }

    @Test
    public void testPilhaEncadeada2() {
        System.out.println("testPilhaEncadeada2");
        PilhaEncadeada pilha = new PilhaEncadeada();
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
    public void testPilhaEncadeada3() {
        System.out.println("testPilhaEncadeada3");
        PilhaEncadeada pilha = new PilhaEncadeada();
        assertTrue(pilha.estaVazia());

        int[] itens = {1, 2};
        for(int i=0, tamanho=1; i < itens.length; i++, tamanho++) {
            int item = itens[i];
            pilha.empilhar(item);
            assertFalse(pilha.estaVazia());
            assertEquals(tamanho, pilha.tamanho());
            assertEquals(item, pilha.obterNoTopo());
        }

        for(int i=itens.length-1, tamanho = itens.length - 1; i >= 0; i--, tamanho--) {
            int item = pilha.desempilhar();
            assertEquals(item, itens[i]);
            assertEquals(tamanho, pilha.tamanho());
        }
        assertTrue(pilha.estaVazia());
        assertEquals(0, pilha.tamanho());

        assertNull(pilha.obterNoTopo());
        assertNull(pilha.desempilhar());
    }
}
