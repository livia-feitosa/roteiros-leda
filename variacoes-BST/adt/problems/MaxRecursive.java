package adt.problems;

import adt.bst.BSTNode;

public class MaxRecursive<T extends Comparable<T>> {
    
    public BSTNode<T> root;

    public T max(BSTNode<T> root) {
        T ans = null;
        if(!root.isEmpty()) {
            ans = maxRecursive(root);
        }
        return ans;
    }

    public T maxRecursive(BSTNode<T> node) {
        T result = null;

        if(!node.isEmpty()) {
            if(node.getRight().isEmpty()) {
                result = node.getData();
            } else {
                result = maxRecursive((BSTNode<T>)node.getRight());
            }
        }
        return result;
    }
}
