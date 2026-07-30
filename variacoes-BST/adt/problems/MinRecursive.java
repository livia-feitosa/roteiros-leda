package adt.problems;

import adt.bst.BSTNode;
import adt.bt.BTNode;

public class MinRecursive<T extends Comparable<T>> {

    private BSTNode<T> root;

    public T min(BSTNode<T> root) {
        T ans = null;
        if(!root.isEmpty()) {
            ans = minRecursive(root);
        }
        return ans;
    }

    private T minRecursive(BSTNode<T> node) {
        T result = null;
        if(!node.isEmpty()) {
            if(node.getLeft().isEmpty()) {
                result = node.getData();
            } else {
                result = minRecursive((BSTNode<T>) node.getLeft());
            }
        }
        return result;
    }

}