package adt.problems.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import adt.problems.*;

import adt.bst.BSTNode;

public class TestMinMaxRecursive {

    private BSTNode<Integer> root;

    // Auxiliar para criar nós sentinelas padrão do LEDA
    private BSTNode<Integer> criaBSTNode(Integer dado) {
        BSTNode<Integer> node = new BSTNode<Integer>();
        node.setData(dado);
        node.setLeft(new BSTNode<Integer>());
        node.getLeft().setParent(node);
        node.setRight(new BSTNode<Integer>());
        node.getRight().setParent(node);
        return node;
    }

    @BeforeEach
    public void setUp() {
        // Montando uma BST de teste:
        //       10
        //      /  \
        //     5    20
        //    / \   / \
        //   2   7 15  25
        root = criaBSTNode(10);

        BSTNode<Integer> esq = criaBSTNode(5);
        root.setLeft(esq);
        esq.setParent(root);

        BSTNode<Integer> dir = criaBSTNode(20);
        root.setRight(dir);
        dir.setParent(root);

        BSTNode<Integer> esqEsq = criaBSTNode(2);
        esq.setLeft(esqEsq);
        esqEsq.setParent(esq);

        BSTNode<Integer> esqDir = criaBSTNode(7);
        esq.setRight(esqDir);
        esqDir.setParent(esq);

        BSTNode<Integer> dirEsq = criaBSTNode(15);
        dir.setLeft(dirEsq);
        dirEsq.setParent(dir);

        BSTNode<Integer> dirDir = criaBSTNode(25);
        dir.setRight(dirDir);
        dirDir.setParent(dir);
    }

    @Test
    public void testMin() {
        MinRecursive<Integer> minRec = new MinRecursive<>();
        Integer menor = minRec.min(root);
        assertEquals(Integer.valueOf(2), menor);
    }

    @Test
    public void testMax() {
        MaxRecursive<Integer> maxRec = new MaxRecursive<>();
        Integer maior = maxRec.max(root);
        assertEquals(Integer.valueOf(25), maior);
    }

    @Test
    public void testArvoreVazia() {
        BSTNode<Integer> vazia = new BSTNode<Integer>(); // Nó sentinela vazio
        
        MinRecursive<Integer> minRec = new MinRecursive<>();
        assertNull(minRec.min(vazia));

        MaxRecursive<Integer> maxRec = new MaxRecursive<>();
        assertNull(maxRec.max(vazia));
    }
}