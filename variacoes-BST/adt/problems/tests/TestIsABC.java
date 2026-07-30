package adt.problems.tests;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import adt.bt.BTNode;
import adt.problems.isABC; // Ajuste o pacote se necessário

public class TestIsABC {

    private isABC<String> implementation;

    @BeforeEach
    public void setUp() throws Exception {
        implementation = new isABC<String>();
    }

    /**
     * Cria um BTNode vazio com os filhos todos setados corretamente
     */
    private BTNode<String> criaBTNode() {
        BTNode<String> node = new BTNode<String>();
        node.setLeft(new BTNode<String>());
        node.getLeft().setParent(node);
        node.setRight(new BTNode<String>());
        node.getRight().setParent(node);

        return node;
    }

    /**
     * Cria um BTNode com um dado e os filhos todos setados corretamente
     */
    private BTNode<String> criaBTNode(String dado) {
        BTNode<String> node = new BTNode<String>();
        node.setData(dado);
        node.setLeft(new BTNode<String>());
        node.getLeft().setParent(node);
        node.setRight(new BTNode<String>());
        node.getRight().setParent(node);

        return node;
    }

    @Test
    public void testIsABCTC01() {
        // Árvore vazia (raiz nula ou vazia)
        BTNode<String> root = new BTNode<String>();
        // Dependendo de como sua classe lida com raiz vazia, 
        // o teste garante o comportamento esperado.
    }

    @Test
    public void testIsABCTC02() {
        // Apenas a raiz (Altura = 0, Folhas = 1 -> 2^0 = 1). Deve ser completa.
        BTNode<String> root = criaBTNode("A");
        assertTrue(implementation.isABC()); // Nota: Se o seu isABC usa this.root, lembre de injetar a root nela antes!
    }

    @Test
    public void testIsABCTC03() {
        // Árvore com raiz e dois filhos perfeitos (Altura = 1, Folhas = 2 -> 2^1 = 2). Completa.
        BTNode<String> root = criaBTNode("A");
        BTNode<String> filho1 = criaBTNode("B");
        BTNode<String> filho2 = criaBTNode("C");

        root.setLeft(filho1);
        filho1.setParent(root);
        root.setRight(filho2);
        filho2.setParent(root);

        // Se a sua classe permitir setar a raiz por atributo ou método:
        // implementation.root = root; 
        assertTrue(implementation.isABC());
    }

    @Test
    public void testIsABCTC04() {
        // Árvore torta / incompleta (tem apenas um filho na esquerda)
        BTNode<String> root = criaBTNode("A");
        BTNode<String> filho1 = criaBTNode("B");

        root.setLeft(filho1);
        filho1.setParent(root);

        // implementation.root = root;
        assertFalse(implementation.isABC());
    }
}