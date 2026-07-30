package adt.problems.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import adt.bst.BSTNode;
import adt.problems.ContaParesBST;

public class TestBSTCaminhoContaPares {

    private ContaParesBST implementation;

    @BeforeEach
    public void setUp() {
        implementation = new ContaParesBST();
    }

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

    @Test
    public void testArvoreVazia() {
        // Raiz vazia (sentinela pura)
        implementation.root = new BSTNode<Integer>();
        
        int resultado = implementation.contaPares();
        assertEquals(0, resultado);
    }

    @Test
    public void testApenasImpares() {
        // Árvore: 3 (raiz) -> esquerda: 1, direita: 5
        BSTNode<Integer> root = criaBSTNode(3);
        root.setLeft(criaBSTNode(1));
        root.getLeft().setParent(root);
        root.setRight(criaBSTNode(5));
        root.getRight().setParent(root);

        implementation.root = root;

        int resultado = implementation.contaPares();
        assertEquals(0, resultado);
    }

    @Test
    public void testApenasPares() {
        // Árvore: 4 (raiz) -> esquerda: 2, direita: 6
        BSTNode<Integer> root = criaBSTNode(4);
        root.setLeft(criaBSTNode(2));
        root.getLeft().setParent(root);
        root.setRight(criaBSTNode(6));
        root.getRight().setParent(root);

        implementation.root = root;

        int resultado = implementation.contaPares();
        assertEquals(3, resultado); // 4, 2 e 6 são pares
    }

    @Test
    public void testArvoreMista() {
        // Árvore:
        //       10 (Par)
        //      /  \
        //   5(Ímp) 20 (Par)
        //         /
        //       15 (Ímp)
        BSTNode<Integer> root = criaBSTNode(10);
        
        BSTNode<Integer> esq = criaBSTNode(5);
        root.setLeft(esq);
        esq.setParent(root);

        BSTNode<Integer> dir = criaBSTNode(20);
        root.setRight(dir);
        dir.setParent(root);

        BSTNode<Integer> dirEsq = criaBSTNode(15);
        dir.setLeft(dirEsq);
        dirEsq.setParent(dir);

        implementation.root = root;

        int resultado = implementation.contaPares();
        assertEquals(2, resultado); // Apenas o 10 e o 20 são pares
    }
}