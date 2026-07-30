package adt.problems;

import adt.bst.BSTNode;
import adt.bt.BTNode;

public class ContaParesBST<T extends Comparable<T>> {

    public BSTNode<Integer> root;

    public int contaPares() {
        return contaParesRec(this.root);
    }

    private int contaParesRec(BSTNode<Integer> n) {
        int count = 0;

        if(!n.isEmpty()) {
            if(n.getData() % 2 == 0) {
                count = 1;
            }
            count += contaParesRec((BSTNode<Integer>) n.getLeft());
            count += contaParesRec((BSTNode<Integer>) n.getRight());
        }
        return count;
    }
    
}
