package br.cefetmg.rdc.lab20250624;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import br.cefetmg.rdc.lab20250715.FilaCircular;

public class FilaCircularTest {
    @Test
    public void testFilaCircular0() {
        System.out.println("testFilaCircular0");
        FilaCircular fila = new FilaCircular();
        if (!fila.estaVazia())
            fail("Era esperada fila vazia.");
        if (fila.tamanho() > 0)
            fail("Era esperado tamanho zero.");

        if (fila.obterNoInicio() != null)
            fail("Elemento no topo deveria ser null.");
    }

    @Test
    public void testFilaCircular1() {
        System.out.println("testFilaCircular1");
        FilaCircular fila = new FilaCircular();
        assertTrue(fila.estaVazia());
        assertEquals(0, fila.tamanho());
        assertNull(fila.obterNoInicio());
        assertNull(fila.desenfileirar());
    }

    @Test
    public void testFilaCircular2() {
        System.out.println("testFilaCircular2");
        FilaCircular fila = new FilaCircular();
        int item = 1;
        fila.enfileirar(item);

        assertFalse(fila.estaVazia());
        assertEquals(item, fila.obterNoInicio());
        assertEquals(1, fila.tamanho());
        assertEquals(item, fila.desenfileirar());
        assertTrue (fila.estaVazia());
        assertNull(fila.obterNoInicio());
        assertNull(fila.desenfileirar());
        assertEquals(0, fila.tamanho());
    }

    @Test
    public void testFilaCircular3() {
        System.out.println("testFilaCircular3");
        FilaCircular fila = new FilaCircular();
        int[] itens = {1, 2};

        for (int i = 0, tamanho = 1; i < itens.length; i++, tamanho++) {
            fila.enfileirar(itens[i]);
            assertFalse(fila.estaVazia());
            assertEquals(tamanho, fila.tamanho());
            assertEquals(itens[0], fila.obterNoInicio());
        }

        for (int i = 0, tamanho = itens.length - 1; i < itens.length; i++, tamanho--) {
            Object item = fila.desenfileirar();
            assertEquals(itens[i], item);
            assertEquals(tamanho, fila.tamanho());
        }

        assertTrue(fila.estaVazia());
        assertEquals(0, fila.tamanho());
        assertNull(fila.obterNoInicio());
        assertNull(fila.desenfileirar());
    }
}
