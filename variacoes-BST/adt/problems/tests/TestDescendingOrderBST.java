package adt.problems.tests;

import adt.problems.InOrderDescending;
import adt.bt.BTNode;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestDescendingOrderBST {

    private InOrderDescending<Integer> descOrder;
    private BTNode<Integer> raiz;

    @BeforeEach
    public void setUp() {
        descOrder = new InOrderDescending<>();
        
        BTNode<Integer> nil = new BTNode<>();
        
        BTNode<Integer> no2 = new BTNode<>(); no2.setData(2); no2.setLeft(nil); no2.setRight(nil);
        BTNode<Integer> no7 = new BTNode<>(); no7.setData(7); no7.setLeft(nil); no7.setRight(nil);
        BTNode<Integer> no15 = new BTNode<>(); no15.setData(15); no15.setLeft(nil); no15.setRight(nil);
        
        BTNode<Integer> no5 = new BTNode<>(); no5.setData(5); no5.setLeft(no2); no5.setRight(no7);
        
        raiz = new BTNode<>();
        raiz.setData(10);
        raiz.setLeft(no5);
        raiz.setRight(no15);
    }

    @Test
    public void testDescendingOrder() {
        List<Integer> resultado = descOrder.descendingOrder(raiz);
        
        List<Integer> esperado = List.of(15, 10, 7, 5, 2);
        
        assertEquals(esperado, resultado, "A lista deveria estar em ordem estritamente decrescente");
    }

    @Test
    public void testArvoreVazia() {
        BTNode<Integer> vazia = new BTNode<>();
        List<Integer> resultado = descOrder.descendingOrder(vazia);
        
        assertTrue(resultado.isEmpty(), "Árvore vazia deve retornar uma lista vazia");
    }
}