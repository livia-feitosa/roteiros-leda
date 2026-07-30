package adt.problems;

import adt.bt.BTNode;

public class CeilBST <T extends Comparable<T>> {

    public T ceilBST(BTNode<T> node, T x) {
        T ans = null;

        if(node != null && !node.isEmpty()) {
            if(node.getData().compareTo(x) == 0) {
                ans = node.getData();
            } else if(node.getData().compareTo(x) < 0) {
                ans = ceilBST(node.getRight(), x);
            } else {
                T candidatoMelhor = ceilBST(node.getLeft(), x);

                if(candidatoMelhor != null) {
                    ans = candidatoMelhor;
                } else {
                    ans = node.getData();
                }
            }
        }
        return ans;
    }
    
}
