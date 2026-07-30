package adt.problems;

import adt.bt.BTNode;

public class OrderStatistic<T extends Comparable<T>> {
    
    public T orderStatistic(BTNode<T> node, int k) {
        T ans = null;

        if(node != null && !node.isEmpty()) {
            int leftSize = size(node.getLeft());

            if(k == leftSize + 1) {
                ans = node.getData();
            } else if(k <= leftSize) {
                ans = orderStatistic(node.getLeft(), k); 
            } else {
                ans = orderStatistic(node.getRight(), k - (leftSize + 1));
            }
        }
        return ans;
    }

    private int size(BTNode<T> node) {
        if (node == null || node.isEmpty()) return 0;
        return 1 + size(node.getLeft()) + size(node.getRight());
    }
}
