package adt.bt;

import adt.bst.BSTNode;

public class Util {


	/**
	 * A rotacao a esquerda em node deve subir o filho a direita, conectar todos os 
	 * nós corretamente e retornar o filho que subiu.
	 * 
	 * @param node
	 * @return - noh que se tornou a nova raiz
	 */
	public static <T extends Comparable<T>> BSTNode<T> leftRotation(BSTNode<T> node) {
        BSTNode<T> newRoot = node;

        if(node != null && !node.isEmpty()) {
            BSTNode<T> pivot = (BSTNode<T>)node.getRight();
            
            node.setRight(pivot.getLeft());
            pivot.getLeft().setParent(node);
            pivot.setLeft(node);

            pivot.setParent(node.getParent());
            node.setParent(pivot);

            if(pivot.getParent() != null) {
                if (pivot.getParent().getLeft() == node) {
                    pivot.getParent().setLeft(pivot);
                } else {
                    pivot.getParent().setRight(pivot);
                }
            }
            newRoot = pivot;
        }
        return newRoot;
    }

	/**
	 * A rotacao a direita em node deve subir o filho a esquerda, conectar todos os 
	 * nós corretamente e retornar o filho que subiu.
	 * 
	 * @param node
	 * @return noh que se tornou a nova raiz
	 */
	
	public static <T extends Comparable<T>> BSTNode<T> rightRotation(BSTNode<T> node) {
    	BSTNode<T> newRoot = node;

        if(node != null && !node.isEmpty()) {
            BSTNode<T> pivot = (BSTNode<T>)node.getLeft();
            
            node.setLeft(pivot.getRight());
            pivot.getRight().setParent(node);
            pivot.setRight(node);

            pivot.setParent(node.getParent());
            node.setParent(pivot);

            if(pivot.getParent() != null) {
                if(pivot.getParent().getLeft() == node) {
                    pivot.getParent().setLeft(pivot);
                } else {
                    pivot.getParent().setRight(pivot);
                }
            }
            newRoot = pivot;
        }
        return newRoot;
    }


	public static <T extends Comparable<T>> T[] makeArrayOfComparable(int size) {
		@SuppressWarnings("unchecked")
		T[] array = (T[]) new Comparable[size];
		return array;
	}
}
