package adt.problems.tests;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import adt.bst.BSTNode;
import adt.problems.NodesAtDistance;

public class TestNodesAtDistance {

    private NodesAtDistance<String> implementation;

    @BeforeEach
    public void setUp() throws Exception {
        implementation = new NodesAtDistance<String>();
    }

    /**
     * Cria um BSTNode vazio com os filhos setados corretamente
     */
    private BSTNode<String> criaBSTNode() {
        BSTNode<String> node = new BSTNode<String>();
        node.setLeft(new BSTNode<String>());
        node.getLeft().setParent(node);
        node.setRight(new BSTNode<String>());
        node.getRight().setParent(node);
        return node;
    }

    /**
     * Cria um BSTNode com um dado e os filhos setados corretamente
     */
    private BSTNode<String> criaBSTNode(String dado) {
        BSTNode<String> node = new BSTNode<String>();
        node.setData(dado);
        node.setLeft(new BSTNode<String>());
        node.getLeft().setParent(node);
        node.setRight(new BSTNode<String>());
        node.getRight().setParent(node);
        return node;
    }

    @Test
    public void testNodesAtDistanceK0() {
        // Árvore com apenas a raiz "A". Distância 0 deve retornar ["A"]
        BSTNode<String> root = criaBSTNode("A");
        implementation.root = root;

        String[] esperado = { "A" };
        String[] resultado = implementation.nodesAtDistance(0);

        assertArrayEquals(esperado, resultado);
    }

    @Test
    public void testNodesAtDistanceK1() {
        // Raiz "B", com filhos "A" e "C". Distância 1 deve retornar ["A", "C"] (ou ordem dependendo da árvore)
        BSTNode<String> root = criaBSTNode("B");
        BSTNode<String> filho1 = criaBSTNode("A");
        BSTNode<String> filho2 = criaBSTNode("C");

        root.setLeft(filho1);
        filho1.setParent(root);
        root.setRight(filho2);
        filho2.setParent(root);

        implementation.root = root;

        String[] esperado = { "A", "C" };
        String[] resultado = implementation.nodesAtDistance(1);

        assertArrayEquals(esperado, resultado);
    }
}
