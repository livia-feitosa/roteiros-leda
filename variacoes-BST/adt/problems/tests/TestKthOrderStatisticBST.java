package adt.problems.tests;

import adt.problems.OrderStatistic; // Importando a classe com o nome correto
import adt.bt.BTNode;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestKthOrderStatisticBST {

    private OrderStatistic<Integer> kthBST; // Instanciando a classe correta
    private BTNode<Integer> raiz;

    @BeforeEach
    public void setUp() {
        kthBST = new OrderStatistic<>();
        
        BTNode<Integer> nil1 = new BTNode<>();
        BTNode<Integer> nil2 = new BTNode<>();
        BTNode<Integer> nil3 = new BTNode<>();
        BTNode<Integer> nil4 = new BTNode<>();
        BTNode<Integer> nil5 = new BTNode<>();
        BTNode<Integer> nil6 = new BTNode<>();
        
        BTNode<Integer> no2 = new BTNode<>();
        no2.setData(2); no2.setLeft(nil1); no2.setRight(nil2);
        
        BTNode<Integer> no7 = new BTNode<>();
        no7.setData(7); no7.setLeft(nil3); no7.setRight(nil4);
        
        BTNode<Integer> no15 = new BTNode<>();
        no15.setData(15); no15.setLeft(nil5); no15.setRight(nil6);
        
        BTNode<Integer> no5 = new BTNode<>();
        no5.setData(5); no5.setLeft(no2); no5.setRight(no7);
        
        raiz = new BTNode<>();
        raiz.setData(10);
        raiz.setLeft(no5);
        raiz.setRight(no15);
    }

    @Test
    public void testPrimeiroMenor() {
        assertEquals(2, kthBST.orderStatistic(raiz, 1), "O 1º menor deve ser 2");
    }

    @Test
    public void testTerceiroMenor() {
        assertEquals(7, kthBST.orderStatistic(raiz, 3), "O 3º menor deve ser 7");
    }

    @Test
    public void testUltimoMenor() {
        assertEquals(15, kthBST.orderStatistic(raiz, 5), "O 5º menor deve ser 15");
    }

    @Test
    public void testKInvalido() {
        assertNull(kthBST.orderStatistic(raiz, 0), "K = 0 deve retornar null");
        assertNull(kthBST.orderStatistic(raiz, 6), "K maior que o tamanho deve retornar null");
    }

    @Test
    public void testArvoreVazia() {
        BTNode<Integer> arvoreVazia = new BTNode<>();
        assertNull(kthBST.orderStatistic(arvoreVazia, 1), "Árvore vazia deve retornar null");
        assertNull(kthBST.orderStatistic(null, 1), "Nó nulo deve retornar null");
    }
}