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
        BSTNode<T> newNode = node;

        if(!node.isEmpty() && !node.getRight().isEmpty()) {
            BSTNode<T> pivot = (BSTNode<T>)node.getRight();
            node.setRight(pivot.getLeft());

            if(!pivot.getLeft().isEmpty()) {
                pivot.getLeft().setParent(node);
            }

            pivot.setLeft(node);
            pivot.setParent(node.getParent());
            node.setParent(pivot);

            if(pivot != null) {
                if(pivot.getParent().getLeft().equals(node)) {
                    pivot.getParent().setLeft(pivot);
                } else {
                    pivot.getParent().setRight(pivot);
                }
            }
            newNode = pivot;
        }
        return newNode;
    }

	/**
	 * A rotacao a direita em node deve subir o filho a esquerda, conectar todos os 
	 * nós corretamente e retornar o filho que subiu.
	 * 
	 * @param node
	 * @return noh que se tornou a nova raiz
	 */
	
	public static <T extends Comparable<T>> BSTNode<T> rightRotation(BSTNode<T> node) {
    	BSTNode<T> newNode = node;

        if(!node.isEmpty() && !node.getLeft().isEmpty()) {
            BSTNode<T> pivot = (BSTNode<T>)node.getLeft();
            node.setLeft(pivot.getRight());

            if(!pivot.getRight().isEmpty()) {
                pivot.getRight().setParent(node);
            }

            pivot.setRight(pivot);
            pivot.setParent(node.getParent());
            node.setParent(pivot);

            if(pivot != null) {
                if(pivot.getParent().getLeft().equals(node)) {
                    pivot.getParent().setLeft(pivot);
                } else {
                    pivot.getParent().setRight(pivot);
                }
            }
            newNode = pivot;
        }
        return newNode;
    }


	public static <T extends Comparable<T>> T[] makeArrayOfComparable(int size) {
		@SuppressWarnings("unchecked")
		T[] array = (T[]) new Comparable[size];
		return array;
	}
}
