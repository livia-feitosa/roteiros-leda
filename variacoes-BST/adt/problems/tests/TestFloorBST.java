package adt.problems.tests;
import adt.problems.FloorBST; 
import adt.bt.BTNode;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class TestFloorBST {
    private FloorBST<Integer> floorBST;
    private BTNode<Integer> raiz; 

    @BeforeEach
    public void setUp() {
        floorBST = new FloorBST<>();
        
        // Criando nós vazios (NIL) para servirem de folhas
        BTNode<Integer> nil1 = new BTNode<>();
        BTNode<Integer> nil2 = new BTNode<>();
        BTNode<Integer> nil3 = new BTNode<>();
        BTNode<Integer> nil4 = new BTNode<>();
        BTNode<Integer> nil5 = new BTNode<>();
        BTNode<Integer> nil6 = new BTNode<>();
        
        // Criando os nós com dados e ligando aos NILs
        BTNode<Integer> no2 = new BTNode<>();
        no2.setData(2); no2.setLeft(nil1); no2.setRight(nil2);
        
        BTNode<Integer> no7 = new BTNode<>();
        no7.setData(7); no7.setLeft(nil3); no7.setRight(nil4);
        
        BTNode<Integer> no15 = new BTNode<>();
        no15.setData(15); no15.setLeft(nil5); no15.setRight(nil6);
        
        BTNode<Integer> no5 = new BTNode<>();
        no5.setData(5); no5.setLeft(no2); no5.setRight(no7);
        
        // Criando a raiz principal (10) e ligando a 5 e 15
        raiz = new BTNode<>();
        raiz.setData(10);
        raiz.setLeft(no5);
        raiz.setRight(no15);
    }

    @Test
    public void testFloorExato() {
        Integer esperado = 7;
        Integer resultado = floorBST.floor(raiz, 7);
        assertEquals(esperado, resultado, "O floor de 7 deveria ser 7");
    }

    @Test
    public void testFloorAbaixo() {
        Integer esperado = 7;
        Integer resultado = floorBST.floor(raiz, 9);
        assertEquals(esperado, resultado, "O floor de 9 deveria ser 7");
    }

    @Test
    public void testNaoTemFloor() {
        // Cenário 3: O número é menor que todo mundo da árvore.
        // O número 1 é menor que o nosso menor nó (2). Então não tem floor (é null).
        Integer resultado = floorBST.floor(raiz, 1);
        assertNull(resultado, "Não deveria existir floor para o 1");
    }

    @Test
    public void testFloorMaiorQueTodos() {
        // Cenário 4: O número é gigante.
        // O número 100 é maior que todo mundo. O maior número da árvore (15) é o floor!
        Integer esperado = 15;
        Integer resultado = floorBST.floor(raiz, 100);
        assertEquals(esperado, resultado, "O floor de 100 deveria ser 15");
    }

    @Test
    public void testArvoreVazia() {
        // Cenário 5: A raiz é um nó vazio (NIL) ou null.
        // Se eu passar uma árvore vazia, não importa o X, tem que dar null.
        BTNode<Integer> arvoreVazia = new BTNode<>(); // Crie como for o padrão do seu projeto
        assertNull(floorBST.floor(arvoreVazia, 10), "Árvore vazia deve retornar null");
    }
    
}
