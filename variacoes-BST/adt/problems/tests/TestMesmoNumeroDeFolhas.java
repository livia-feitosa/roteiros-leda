package adt.problems.tests;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import adt.bst.BSTNode;
import adt.problems.*;

public class TestMesmoNumeroDeFolhas {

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
    public void testMesmaQuantidadeFolhas() {
        // Árvore 1: Raiz 10 com dois filhos (5 e 15) -> 2 folhas (5 e 15)
        BSTNode<Integer> bst1 = criaBSTNode(10);
        bst1.setLeft(criaBSTNode(5));
        bst1.setRight(criaBSTNode(15));

        // Árvore 2: Raiz 50 com dois filhos (30 e 70) -> 2 folhas (30 e 70)
        BSTNode<Integer> bst2 = criaBSTNode(50);
        bst2.setLeft(criaBSTNode(30));
        bst2.setRight(criaBSTNode(70));

        MesmoNumeroDeFolhas<Integer> validador = new MesmoNumeroDeFolhas<>();
        assertTrue(validador.mesmoNumDeFolhas(bst1, bst2));
    }

    @Test
    public void testQuantidadesDiferentesDeFolhas() {
        // Árvore 1: 2 folhas
        BSTNode<Integer> bst1 = criaBSTNode(10);
        bst1.setLeft(criaBSTNode(5));
        bst1.setRight(criaBSTNode(15));

        // Árvore 2: Apenas 1 nó raiz (que é folha) -> 1 folha
        BSTNode<Integer> bst2 = criaBSTNode(50);

        MesmoNumeroDeFolhas<Integer> validador = new MesmoNumeroDeFolhas<>();
        assertFalse(validador.mesmoNumDeFolhas(bst1, bst2));
    }

    @Test
    public void testAmbasVazias() {
        BSTNode<Integer> bst1 = new BSTNode<Integer>();
        BSTNode<Integer> bst2 = new BSTNode<Integer>();

        MesmoNumeroDeFolhas<Integer> validador = new MesmoNumeroDeFolhas<>();
        // 0 folhas == 0 folhas
        assertTrue(validador.mesmoNumDeFolhas(bst1, bst2));
    }

    @Test
    public void testEstruturasDiferentesMasMesmoNumeroDeFolhas() {
        // Árvore 1: Linha reta para a esquerda (1 nó folha no final)
        //       10
        //      /
        //     5
        //    /
        //   2 (folha)
        BSTNode<Integer> bst1 = criaBSTNode(10);
        BSTNode<Integer> esq1 = criaBSTNode(5);
        bst1.setLeft(esq1);
        esq1.setLeft(criaBSTNode(2));

        // Árvore 2: Raiz simples com apenas 1 filho à direita (1 nó folha)
        //       20
        //         \
        //          30 (folha)
        BSTNode<Integer> bst2 = criaBSTNode(20);
        bst2.setRight(criaBSTNode(30));

        MesmoNumeroDeFolhas<Integer> validador = new MesmoNumeroDeFolhas<>();
        // Ambas têm exatamente 1 folha, mesmo tendo formatos completamente diferentes!
        assertTrue(validador.mesmoNumDeFolhas(bst1, bst2));
    }
}