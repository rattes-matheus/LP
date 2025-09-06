package br.cefetmg.rdc.lab20250902;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ListaEncadeadaTest {
    @Test
    public void testListaArray0 (){
        ListaEncadeada lista = new ListaEncadeada();

        assertTrue(lista.estaVazia());
        assertEquals(0, lista.tamanho());
    }

    @Test
    public void testListaArray1 (){
        ListaEncadeada lista = new ListaEncadeada();

        try {
            lista.obterInicio();
            fail("Deveria lançar IllegalStateException");
        } catch (IllegalStateException ex) {
            assertEquals("Lista vazia", ex.getMessage());
        }
        try {
            lista.obterFim();
            fail("Deveria lançar IllegalStateException");
        } catch (IllegalStateException ex) {
            assertEquals("Lista vazia", ex.getMessage());
        }
        try {
            lista.obterPosicao(3);
            fail("Deveria lançar IllegalStateException");
        } catch (IllegalStateException ex) {
            assertEquals("Lista vazia", ex.getMessage());
        }
    }
    @Test
    public void testListaArray2 (){
        ListaEncadeada lista = new ListaEncadeada();
        double item = 5.5;

        lista.inserirInicio(item);

        assertFalse(lista.estaVazia());
        assertEquals(1, lista.tamanho());
        assertEquals(item, lista.obterInicio());
        assertEquals(item, lista.obterFim());
        assertEquals(item, lista.obterPosicao(0));

        try {
            lista.removerPosicao(5);
            fail("Deveria lançar IndexOutOfBoundsException");
        } catch (IndexOutOfBoundsException ex) {
            assertEquals("Posição inválida: 5", ex.getMessage());
        }

        assertEquals(item, lista.removerInicio());

        try {
            lista.removerInicio();
            fail("Deveria lançar IllegalStateException");
        } catch (IllegalStateException ex) {
            assertEquals("Lista vazia", ex.getMessage());
        }
        try {
            lista.removerFim();
            fail("Deveria lançar IllegalStateException");
        } catch (IllegalStateException ex) {
            assertEquals("Lista vazia", ex.getMessage());
        }
        try {
            lista.removerPosicao(5);
            fail("Deveria lançar IllegalStateException");
        } catch (IllegalStateException ex) {
            assertEquals("Lista vazia", ex.getMessage());
        }
    }
    @Test
    public void testListaArray3 (){
        ListaEncadeada lista = new ListaEncadeada();
        Object[] itens = {1, 5.2, "Maffort"};

        for (int i = 0; i < itens.length; i++){
            lista.inserirInicio(itens[i]);
            try {
                lista.removerPosicao(9);
                fail("Deveria lançar IndexOutOfBoundsException");
            } catch (IndexOutOfBoundsException ex) {
                assertEquals("Posição inválida: 9", ex.getMessage());
            }
            assertFalse(lista.estaVazia());
            assertEquals(itens[i], lista.obterInicio());
            assertEquals(1, lista.obterFim());
            assertEquals(itens[i], lista.obterPosicao(0));

            try {
                lista.obterPosicao(9);
                fail("Deveria lançar IndexOutOfBoundsException");
            } catch (IndexOutOfBoundsException ex) {
                assertEquals("Posição inválida: 9", ex.getMessage());
            }
        }

        for (int i = 0; i < itens.length; i++){
            assertEquals(1, lista.obterFim());
            assertFalse(lista.estaVazia());
            Object item = lista.removerInicio();
        }
        assertTrue(lista.estaVazia());
        assertEquals(0, lista.tamanho());
    }
}
