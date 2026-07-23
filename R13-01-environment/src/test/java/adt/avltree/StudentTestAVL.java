package adt.avltree;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import adt.bst.BSTNode;

public class StudentTestAVL {

	private AVLTree<Integer> avl;
	private BSTNode<Integer> NIL = new BSTNode<Integer>();

	@BeforeEach
	public void setUp() {
		this.avl = new AVLTreeImpl<>();
	}

	@Test
	public void testInit() {
		assertTrue(this.avl.isEmpty());
		assertEquals(0, avl.size());
		assertEquals(-1, avl.height());
		assertEquals(NIL, avl.getRoot());
	}

	@Test
	public void testInsert() {
		avl.insert(-10);
		assertEquals(1, avl.size());
		assertEquals(0, avl.height());
		assertTrue(Arrays.asList(-10 ).equals(avl.preOrder()));

		assertFalse(avl.isEmpty());
		assertEquals(Integer.valueOf(-10), avl.getRoot().getData());

		avl.insert(-15);
		assertEquals(2, avl.size());
		assertEquals(1, avl.height());
		assertTrue(Arrays.asList( -10, -15 ).equals(avl.preOrder()));

		avl.insert(20);
		assertEquals(3, avl.size());
		assertEquals(1, avl.height());
		assertTrue(Arrays.asList( -10, -15, 20 ).equals(avl.preOrder()));
	}

	@Test
	public void testRemove() {
		avl.insert(55);
		avl.insert(9);
		avl.insert(91);
		avl.insert(12);

		avl.remove(-1);
		assertEquals(4, avl.size());

		avl.remove(91);
		assertEquals(3, avl.size());
		assertTrue(Arrays.asList( 12, 9, 55 ).equals(avl.preOrder()));

		avl.remove(12);
		assertEquals(2, avl.size());
		assertTrue(Arrays.asList( 55, 9 ).equals(avl.preOrder()));

		avl.remove(9);
		avl.remove(55);
		assertEquals(NIL, avl.getRoot());
		assertTrue(avl.isEmpty());
	}
}
