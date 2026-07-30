package adt.problems;

import java.util.ArrayList;

import adt.bst.BSTNode;
import adt.bt.*;

public class NodesAtDistanceDescending<T extends Comparable<T>> {
    private BTNode<T> root;

    public T[] nodesAtDistance(int d) {
        ArrayList<T> list = new ArrayList<>();
        nodesAtDistance(this.root, d, list);
        return (T[]) list.toArray((T[]) new Comparable[list.size()]);
    }

    private void nodesAtDistance(BTNode<T> n, int d, ArrayList<T> l) {
        if(!n.isEmpty()) {
            if(d == 0) {
                l.add(n.getData());
            } else {
                nodesAtDistance((BSTNode<T>) n.getRight(), d - 1, l);
                nodesAtDistance((BSTNode<T>) n.getLeft(), d - 1, l);
            }
        }
    }
}