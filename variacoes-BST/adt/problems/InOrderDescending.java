package adt.problems;

import adt.bt.BTNode;
import java.util.ArrayList;
import java.util.List;

public class InOrderDescending<T extends Comparable<T>> {
    
    public List<T> descendingOrder(BTNode<T> node) {
        List<T> result = new ArrayList<>();
        descendingOrder(node, result);
        return result;
    }

    private void descendingOrder(BTNode<T> node, List<T> result) {
        if(node != null && !node.isEmpty()) {
            descendingOrder(node.getRight(), result);
            result.add(node.getData());
            descendingOrder(node.getLeft(), result); 
        }
    }
}
