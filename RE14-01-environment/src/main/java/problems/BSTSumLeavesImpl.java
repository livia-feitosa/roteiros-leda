package problems;

import adt.bst.BST;
import adt.bt.BTNode;

public class BSTSumLeavesImpl implements BSTSumLeaves{
    public int sumLeaves(BST<Integer> bst){
        int r = 0;
        if(!bst.getRoot().isEmpty()) {
            r = sumLeavesRec(bst.getRoot());
        }
        return r;
    }

    private int sumLeavesRec(BTNode<Integer> node) {
        int sum = 0;

        if(!node.isEmpty()) {
            if(node.isLeaf()) {
                sum = node.getData();
            } else {
                sum += sumLeavesRec(node.getLeft());
                sum += sumLeavesRec(node.getRight());
            }
        }
        return sum;
    }
}
