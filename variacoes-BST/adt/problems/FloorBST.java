package adt.problems;
import adt.bt.BTNode;

public class FloorBST<T extends Comparable<T>> {

    public T floor(BTNode<T> node, T x) {
        T ans = null;
        if(node != null && !node.isEmpty()) {
            if(node.getData().compareTo(x) == 0) {
                ans = node.getData();
            } else if(node.getData().compareTo(x) > 0) {
                ans = floor(node.getLeft(), x);
            } else {
                T candidatoMelhor = floor(node.getRight(), x);

                if(candidatoMelhor != null) {
                    ans = candidatoMelhor;
                } else {
                    ans = node.getData();
                }
            }
        }
        return ans;
    }
    
}
