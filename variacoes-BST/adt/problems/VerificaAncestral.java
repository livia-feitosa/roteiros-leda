package adt.problems;

import adt.bst.BSTNode;

public class VerificaAncestral<T extends Comparable<T>> {
    
    public boolean verificaAncestral(BSTNode<T> nodeA, BSTNode<T> nodeB) {
        boolean r = false; 

        if(!nodeA.isEmpty() && !nodeB.isEmpty()) {
            int comparacao = nodeB.getData().compareTo(nodeA.getData());
            if(nodeA.equals(nodeB)) {
                r = true;   
            } else {
                if (comparacao < 0) {
                    r = verificaAncestral((BSTNode<T>)nodeA.getLeft(), nodeB);
                } else {
                    r = verificaAncestral((BSTNode<T>) nodeA.getRight(), nodeB);
                }
            }
        }
        return r;
    }
}   
