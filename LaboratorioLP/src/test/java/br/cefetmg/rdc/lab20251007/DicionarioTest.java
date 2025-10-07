
package br.cefetmg.rdc.lab20251007;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;



public class DicionarioTest {
    
    @Test
    public void testDicionario0() {
        
        Dicionario<Aluno, Long> dicionario = new Dicionario<>();
        assertTrue(dicionario.estaVazia());
        assertEquals(0, dicionario.tamanho());
        
        assertNull(dicionario.obter(12345L));
        
        try {
            dicionario.remover(5623L);
            fail("Devia lançar IllegalArgumentException");
        } catch (IllegalArgumentException ex) {
            assertEquals("[ERRO] Chave não encontrada!", ex.getMessage());
        }
    }
    
    @Test
    public void testDicionario1() {
        
        Dicionario<Aluno, Long> dicionario = new Dicionario<>();
        Aluno aluno = new Aluno(12345L, "Matheus", "Redes");
        
        dicionario.inserir(aluno, aluno.matricula);
        
        Aluno obtido = dicionario.obter(aluno.matricula);
        assertEquals("Matheus", obtido.nome);
        
        try {
            dicionario.inserir(aluno, aluno.matricula);
            fail("Deveria lançar IllegalArgumentException");
        } catch (IllegalArgumentException ex){
            assertEquals("[ERRO] Dado já existe!", ex.getMessage());
        }
        
        Aluno removido = dicionario.remover(aluno.matricula);
        assertEquals("Matheus", removido.nome);
    }
   
}
