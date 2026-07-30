package adt.problems.tests;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import adt.bst.BSTNode;
import adt.problems.VerificaAncestral;

public class TestVerificaAncestralProf {

    private BSTNode<Integer> root;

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
        // Árvore padrão robusta para testes de LEDA:
        //        50
        //       /  \
        //     30    70
        //    /  \   / \
        //   20  40 60  80
        //  /             \
        // 10              90
        
        root = criaBSTNode(50);

        BSTNode<Integer> n30 = criaBSTNode(30);
        root.setLeft(n30);
        n30.setParent(root);

        BSTNode<Integer> n70 = criaBSTNode(70);
        root.setRight(n70);
        n70.setParent(root);

        BSTNode<Integer> n20 = criaBSTNode(20);
        n30.setLeft(n20);
        n20.setParent(n30);

        BSTNode<Integer> n40 = criaBSTNode(40);
        n30.setRight(n40);
        n40.setParent(n30);

        BSTNode<Integer> n60 = criaBSTNode(60);
        n70.setLeft(n60);
        n60.setParent(n70);

        BSTNode<Integer> n80 = criaBSTNode(80);
        n70.setRight(n80);
        n80.setParent(n70);

        BSTNode<Integer> n10 = criaBSTNode(10);
        n20.setLeft(n10);
        n10.setParent(n20);

        BSTNode<Integer> n90 = criaBSTNode(90);
        n80.setRight(n90);
        n90.setParent(n80);
    }

    @Test
    public void testAncestralRaizParaFolhaProfunda() {
        VerificaAncestral<Integer> validador = new VerificaAncestral<>();
        BSTNode<Integer> n10 = (BSTNode<Integer>) root.getLeft().getLeft().getLeft();
        assertTrue(validador.verificaAncestral(root, n10));
    }

    @Test
    public void testAncestralRaizParaFilhoDireto() {
        VerificaAncestral<Integer> validador = new VerificaAncestral<>();
        BSTNode<Integer> n30 = (BSTNode<Integer>) root.getLeft();
        assertTrue(validador.verificaAncestral(root, n30));
    }

    @Test
    public void testAncestralIntermediarioParaFolha() {
        VerificaAncestral<Integer> validador = new VerificaAncestral<>();
        BSTNode<Integer> n30 = (BSTNode<Integer>) root.getLeft();
        BSTNode<Integer> n10 = (BSTNode<Integer>) n30.getLeft().getLeft();
        assertTrue(validador.verificaAncestral(n30, n10));
    }

    @Test
    public void testNaoAncestralFilhoParaPaiInvertido() {
        VerificaAncestral<Integer> validador = new VerificaAncestral<>();
        BSTNode<Integer> n20 = (BSTNode<Integer>) root.getLeft().getLeft();
        assertFalse(validador.verificaAncestral(n20, root));
    }

    @Test
    public void testNaoAncestralIrmaos() {
        VerificaAncestral<Integer> validador = new VerificaAncestral<>();
        BSTNode<Integer> n20 = (BSTNode<Integer>) root.getLeft().getLeft();
        BSTNode<Integer> n40 = (BSTNode<Integer>) root.getLeft().getRight();
        assertFalse(validador.verificaAncestral(n20, n40));
    }

    @Test
    public void testNaoAncestralSubarvoresOpostas() {
        VerificaAncestral<Integer> validador = new VerificaAncestral<>();
        BSTNode<Integer> n40 = (BSTNode<Integer>) root.getLeft().getRight();
        BSTNode<Integer> n60 = (BSTNode<Integer>) root.getRight().getLeft();
        assertFalse(validador.verificaAncestral(n40, n60));
    }

    @Test
    public void testNaoAncestralTioParaSobrinhoCruzado() {
        VerificaAncestral<Integer> validador = new VerificaAncestral<>();
        BSTNode<Integer> n30 = (BSTNode<Integer>) root.getLeft();
        BSTNode<Integer> n80 = (BSTNode<Integer>) root.getRight().getRight();
        assertFalse(validador.verificaAncestral(n30, n80));
    }

    @Test
    public void testMesmoNoComSigoMesmo() {
        VerificaAncestral<Integer> validador = new VerificaAncestral<>();
        BSTNode<Integer> n70 = (BSTNode<Integer>) root.getRight();
        assertTrue(validador.verificaAncestral(n70, n70));
    }

    @Test
    public void testNohAValidoMasNohBVazio() {
        VerificaAncestral<Integer> validador = new VerificaAncestral<>();
        BSTNode<Integer> vazio = new BSTNode<Integer>();
        assertFalse(validador.verificaAncestral(root, vazio));
    }

    @Test
    public void testNohAVazioMasNohBValido() {
        VerificaAncestral<Integer> validador = new VerificaAncestral<>();
        BSTNode<Integer> vazio = new BSTNode<Integer>();
        BSTNode<Integer> n20 = (BSTNode<Integer>) root.getLeft().getLeft();
        assertFalse(validador.verificaAncestral(vazio, n20));
    }
}