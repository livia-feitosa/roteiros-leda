package problems;

import adt.bt.BTNode;

public class BTOperationsImpl<T> implements BTOperations<T> {

    
    public boolean isSymmetric(BTNode<T> bt){
        boolean ans = false;
        if(bt != null) {
            ans = isMirror(bt.getLeft(), bt.getRight());
        }
        return ans;
    }

    private boolean isMirror(BTNode<T> left, BTNode<T> right) {
        boolean isSymmetric = false;
        if(left.isEmpty() && right.isEmpty()) {
            isSymmetric = true;
        } else if(left.isEmpty() || right.isEmpty()) {
            isSymmetric = false;
        } else {
            if(left.getData().equals(right.getData())) {
                isSymmetric = isMirror(left.getLeft(), right.getRight()) && isMirror(left.getRight(), right.getLeft());
            } else {
                isSymmetric = false;
            }
        }
        return isSymmetric;
    }

    public boolean isSimilar(BTNode<T> node1, BTNode<T> node2){
        boolean isSimilar = false;

        if(node1.isEmpty() && node2.isEmpty()) {
            isSimilar = true;
        } else if(node1.isEmpty() || node2.isEmpty()) {
            isSimilar = false;
        } else{
            isSimilar = isSimilar(node1.getLeft(), node2.getLeft()) && isSimilar(node1.getRight(), node2.getRight());
        }
        return isSimilar;
    }
}
