package adt.problems;

import adt.bt.BTNode;

public class IsBST<T extends Comparable<T>> {

    public boolean isBST(BTNode<T> node) {
        return isBSTRec(node, null, null);
    }

    private boolean isBSTRec(BTNode<T> node, T min, T max) {
        boolean isValid = true;

        if(node != null && !node.isEmpty()) {
            if((min != null && node.getData().compareTo(min) <= 0) || 
            (max != null && node.getData().compareTo(max) >= 0)) {
                isValid = false;
            } else {
                isValid = isBSTRec(node.getLeft(), min, node.getData()) &&
                isBSTRec(node.getRight(), node.getData(), max);
            }
        }
        return isValid;
    }
    
}
