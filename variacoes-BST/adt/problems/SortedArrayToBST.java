package adt.problems;

import adt.bt.BTNode;

public class SortedArrayToBST<T extends Comparable<T>> {
    
    public BTNode<T> sortedArrayToBST(T[] array, int left, int right) {
        BTNode<T> node = new BTNode<>();

        if(left <= right) {
            int mid = (left + right) / 2;
            
            node.setData(array[mid]);
            node.setLeft(sortedArrayToBST(array, left, mid - 1));
            node.setRight(sortedArrayToBST(array, mid + 1, right));
            
        }
        return node;
    }
}
