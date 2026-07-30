package adt.problems.tests;

import adt.problems.SortedArrayToBST;
import adt.bt.BTNode;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestSortedArrayToBST {

    private SortedArrayToBST<Integer> sorter;

    @BeforeEach
    public void setUp() {
        sorter = new SortedArrayToBST<>();
    }

    @Test
    public void testSortedArrayToBalancedBST() {
        // Array ordenado de 7 elementos
        Integer[] array = {1, 2, 3, 4, 5, 6, 7};

        // Constrói a BST balanceada passando os limites (0 até array.length - 1)
        BTNode<Integer> raiz = sorter.sortedArrayToBST(array, 0, array.length - 1);

        // 1. A raiz tem que ser o elemento do meio exato (4)
        assertNotNull(raiz, "A raiz não deveria ser nula");
        assertEquals(4, raiz.getData(), "O elemento do meio (4) deve ser a raiz");

        // 2. O filho esquerdo da raiz deve ser o meio da metade esquerda (2)
        assertEquals(2, raiz.getLeft().getData(), "O filho esquerdo da raiz deve ser 2");

        // 3. O filho direito da raiz deve ser o meio da metade direita (6)
        assertEquals(6, raiz.getRight().getData(), "O filho direito da raiz deve ser 6");

        // 4. Verificando as folhas mais extremas
        assertEquals(1, raiz.getLeft().getLeft().getData(), "O neto mais à esquerda deve ser 1");
        assertEquals(7, raiz.getRight().getRight().getData(), "O neto mais à direita deve ser 7");
    }

    @Test
    public void testArrayVazioOuInvalido() {
        Integer[] arrayVazio = {};
        BTNode<Integer> raiz = sorter.sortedArrayToBST(arrayVazio, 0, -1);
        
        // Dependendo de como sua implementação trata nós vazios, 
        // validamos se o nó retornado está vazio ou se o data é nulo.
        assertTrue(raiz == null || raiz.isEmpty(), "Array vazio deve retornar um nó vazio ou nulo");
    }
}
