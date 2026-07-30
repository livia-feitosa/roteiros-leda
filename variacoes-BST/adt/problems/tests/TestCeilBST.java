package adt.problems.tests;

import adt.problems.CeilBST;
import adt.bt.BTNode;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestCeilBST {

    private CeilBST<Integer> ceilBST;
    private BTNode<Integer> raiz;

    @BeforeEach
    public void setUp() {
        ceilBST = new CeilBST<>();
        
        // Criando nós vazios (NIL)
        BTNode<Integer> nil1 = new BTNode<>();
        BTNode<Integer> nil2 = new BTNode<>();
        BTNode<Integer> nil3 = new BTNode<>();
        BTNode<Integer> nil4 = new BTNode<>();
        BTNode<Integer> nil5 = new BTNode<>();
        BTNode<Integer> nil6 = new BTNode<>();
        
        // Criando os nós com dados (Árvore: 10, 5, 15, 2, 7)
        BTNode<Integer> no2 = new BTNode<>();
        no2.setData(2); no2.setLeft(nil1); no2.setRight(nil2);
        
        BTNode<Integer> no7 = new BTNode<>();
        no7.setData(7); no7.setLeft(nil3); no7.setRight(nil4);
        
        BTNode<Integer> no15 = new BTNode<>();
        no15.setData(15); no15.setLeft(nil5); no15.setRight(nil6);
        
        BTNode<Integer> no5 = new BTNode<>();
        no5.setData(5); no5.setLeft(no2); no5.setRight(no7);
        
        // Raiz (10)
        raiz = new BTNode<>();
        raiz.setData(10);
        raiz.setLeft(no5);
        raiz.setRight(no15);
    }

    @Test
    public void testCeilExato() {
        // Cenário 1: O número EXISTE na árvore.
        assertEquals(7, ceilBST.ceilBST(raiz, 7), "O ceil de 7 deveria ser 7");
        assertEquals(10, ceilBST.ceilBST(raiz, 10), "O ceil de 10 deveria ser 10");
    }

    @Test
    public void testCeilIntermediario() {
        // Cenário 2: O número NÃO existe, mas tem um teto.
        // O número 6 não existe. O teto mais próximo é o 7.
        assertEquals(7, ceilBST.ceilBST(raiz, 6), "O ceil de 6 deveria ser 7");
        // O número 12 não existe. O teto mais próximo é o 15.
        assertEquals(15, ceilBST.ceilBST(raiz, 12), "O ceil de 12 deveria ser 15");
    }

    @Test
    public void testCeilMenorQueTodos() {
        // Cenário 3: O número é muito pequeno.
        // O número 1 é menor que todos. O teto de todo mundo é o menor elemento da árvore (2).
        assertEquals(2, ceilBST.ceilBST(raiz, 1), "O ceil de 1 deveria ser 2");
    }

    @Test
    public void testNaoTemCeil() {
        // Cenário 4: O número é gigante (maior que o maior da árvore).
        // Não existe nenhum número >= 20 na árvore para servir de teto.
        assertNull(ceilBST.ceilBST(raiz, 20), "Não deveria existir ceil para 20");
    }

    @Test
    public void testArvoreVazia() {
        // Cenário 5: Passando a árvore vazia ou null diretamente.
        BTNode<Integer> arvoreVazia = new BTNode<>(); 
        
        assertNull(ceilBST.ceilBST(arvoreVazia, 10), "Árvore (NIL) deve retornar null");
        assertNull(ceilBST.ceilBST(null, 10), "Nó nulo deve retornar null");
    }
}