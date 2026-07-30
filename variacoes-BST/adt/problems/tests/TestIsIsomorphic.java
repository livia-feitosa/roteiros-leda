package adt.problems.tests;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import adt.bst.BSTNode;
import adt.problems.*;

public class TestIsIsomorphic {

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
    public void testAmbasVazias() {
        BSTNode<Integer> bst1 = new BSTNode<Integer>();
        BSTNode<Integer> bst2 = new BSTNode<Integer>();

        IsIsomorphic<Integer> validador = new IsIsomorphic<>();
        // Duas árvores vazias têm exatamente a mesma estrutura (nenhuma)
        assertTrue(validador.isIsomorphic(bst1, bst2));
    }

    @Test
    public void testMesmaEstruturaValoresDiferentes() {
        // Árvore 1: Raiz 10, esquerda 5, direita 20 (Valores 10, 5, 20)
        BSTNode<Integer> bst1 = criaBSTNode(10);
        bst1.setLeft(criaBSTNode(5));
        bst1.setRight(criaBSTNode(20));

        // Árvore 2: Raiz 100, esquerda 50, direita 200 (Valores completamente diferentes, MAS MESMA ESTRUTURA!)
        BSTNode<Integer> bst2 = criaBSTNode(100);
        bst2.setLeft(criaBSTNode(50));
        bst2.setRight(criaBSTNode(200));

        IsIsomorphic<Integer> validador = new IsIsomorphic<>();
        assertTrue(validador.isIsomorphic(bst1, bst2));
    }

    @Test
    public void testEstruturasDiferentes() {
        // Árvore 1: Raiz 10 com filho só à esquerda
        BSTNode<Integer> bst1 = criaBSTNode(10);
        bst1.setLeft(criaBSTNode(5));

        // Árvore 2: Raiz 10 com filho só à direita
        BSTNode<Integer> bst2 = criaBSTNode(10);
        bst2.setRight(criaBSTNode(20));

        IsIsomorphic<Integer> validador = new IsIsomorphic<>();
        // Estruturas espelhadas/diferentes -> falso
        assertFalse(validador.isIsomorphic(bst1, bst2));
    }

    @Test
    public void testUmaVaziaeOutraNao() {
        BSTNode<Integer> bst1 = criaBSTNode(10);
        BSTNode<Integer> bst2 = new BSTNode<Integer>(); // Vazia

        IsIsomorphic<Integer> validador = new IsIsomorphic<>();
        assertFalse(validador.isIsomorphic(bst1, bst2));
        assertFalse(validador.isIsomorphic(bst2, bst1)); // Testando o inverso também
    }

    @Test
    public void testArvoreComplexaIsomorfica() {
        // Árvore 1
        //       50
        //      /  \
        //     30   70
        //    /
        //   20
        BSTNode<Integer> bst1 = criaBSTNode(50);
        BSTNode<Integer> b1_30 = criaBSTNode(30);
        BSTNode<Integer> b1_70 = criaBSTNode(70);
        BSTNode<Integer> b1_20 = criaBSTNode(20);
        bst1.setLeft(b1_30); b1_30.setParent(bst1);
        bst1.setRight(b1_70); b1_70.setParent(bst1);
        b1_30.setLeft(b1_20); b1_20.setParent(b1_30);

        // Árvore 2 (Mesma estrutura exata, dados diferentes)
        //       1
        //      /  \
        //     2    3
        //    /
        //   4
        BSTNode<Integer> bst2 = criaBSTNode(1);
        BSTNode<Integer> b2_2 = criaBSTNode(2);
        BSTNode<Integer> b2_3 = criaBSTNode(3);
        BSTNode<Integer> b2_4 = criaBSTNode(4);
        bst2.setLeft(b2_2); b2_2.setParent(bst2);
        bst2.setRight(b2_3); b2_3.setParent(bst2);
        b2_2.setLeft(b2_4); b2_4.setParent(b2_2);

        IsIsomorphic<Integer> validador = new IsIsomorphic<>();
        assertTrue(validador.isIsomorphic(bst1, bst2));
    }

    @Test
    public void testEspelhamentoFalsoInvertido() {
        // Árvore 1: Raiz com filho à esquerda, que tem filho à esquerda
        //       10
        //      /
        //     5
        //    /
        //   2
        BSTNode<Integer> bst1 = criaBSTNode(10);
        BSTNode<Integer> e1 = criaBSTNode(5);
        bst1.setLeft(e1); e1.setParent(bst1);
        BSTNode<Integer> ee1 = criaBSTNode(2);
        e1.setLeft(ee1); ee1.setParent(e1);

        // Árvore 2: Raiz com filho à esquerda, mas o filho está à direita (formato zigue-zague ou espelhado)
        //       10
        //      /
        //     5
        //      \
        //       2
        BSTNode<Integer> bst2 = criaBSTNode(10);
        BSTNode<Integer> e2 = criaBSTNode(5);
        bst2.setLeft(e2); e2.setParent(bst2);
        BSTNode<Integer> ed2 = criaBSTNode(2);
        e2.setRight(ed2); ed2.setParent(e2);

        IsIsomorphic<Integer> validador = new IsIsomorphic<>();
        // Estruturas diferentes (uma desce pela esquerda e outra faz curva pra direita) -> DEVE SER FALSE
        assertFalse(validador.isIsomorphic(bst1, bst2));
    }

    @Test
    public void testDesbalanceadaProfundaDeUmLadoSo() {
        // Árvore 1: Linha reta de 4 nós descendo estritamente pela direita
        BSTNode<Integer> bst1 = criaBSTNode(1);
        BSTNode<Integer> atual1 = bst1;
        for (int i = 2; i <= 4; i++) {
            BSTNode<Integer> prox = criaBSTNode(i);
            atual1.setRight(prox);
            prox.setParent(atual1);
            atual1 = prox;
        }

        // Árvore 2: Linha reta de 4 nós descendo estritamente pela direita (mesma estrutura)
        BSTNode<Integer> bst2 = criaBSTNode(100);
        BSTNode<Integer> atual2 = bst2;
        for (int i = 200; i <= 400; i += 100) {
            BSTNode<Integer> prox = criaBSTNode(i);
            atual2.setRight(prox);
            prox.setParent(atual2);
            atual2 = prox;
        }

        IsIsomorphic<Integer> validador = new IsIsomorphic<>();
        assertTrue(validador.isIsomorphic(bst1, bst2));
    }

    @Test
    public void testDiferencaNaUltimaFolha() {
        // Árvore 1: Árvore cheia de altura 2 (3 nós: raiz, esq, dir)
        BSTNode<Integer> bst1 = criaBSTNode(10);
        bst1.setLeft(criaBSTNode(5));
        bst1.setRight(criaBSTNode(15));

        // Árvore 2: Mesma raiz e esq, mas a direita tem mais um filho pendurado
        BSTNode<Integer> bst2 = criaBSTNode(10);
        bst2.setLeft(criaBSTNode(5));
        BSTNode<Integer> dir2 = criaBSTNode(15);
        bst2.setRight(dir2); dir2.setParent(bst2);
        dir2.setRight(criaBSTNode(20)); // Nó extra na árvore 2!

        IsIsomorphic<Integer> validador = new IsIsomorphic<>();
        // Estruturas divergem na folha final -> DEVE SER FALSE
        assertFalse(validador.isIsomorphic(bst1, bst2));
    }
}