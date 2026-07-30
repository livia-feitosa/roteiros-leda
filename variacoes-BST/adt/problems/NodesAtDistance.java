package adt.problems;

import adt.bst.BSTNode;
import java.util.ArrayList;

public class NodesAtDistance<T extends Comparable<T>> {
    
    public BSTNode<T> root;

    public T[] nodesAtDistance(int d) {
        ArrayList<T> list = new ArrayList<>();
        nodesAtDistance(this.root, d, list);
        return (T[]) list.toArray((T[]) new Comparable[list.size()]);
    }

    private void nodesAtDistance(BSTNode<T> n, int d, ArrayList<T> list) {
        if(!n.isEmpty()) {
            if(d == 0) {
                list.add(n.getData());
            }
            else {
                nodesAtDistance((BSTNode<T>)n.getLeft(), d - 1, list);
                nodesAtDistance((BSTNode<T>)n.getRight(), d -1, list);
            }
        }
    }
}
