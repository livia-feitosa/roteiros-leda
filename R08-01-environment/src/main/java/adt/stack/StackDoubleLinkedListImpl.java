package adt.stack;

import adt.linkedList.DoubleLinkedList;
import adt.linkedList.DoubleLinkedListImpl;

public class StackDoubleLinkedListImpl<T> implements Stack<T> {

	protected DoubleLinkedList<T> top;
	protected int size;
	protected int elementsCount;

	public StackDoubleLinkedListImpl(int size) {
		this.size = size;
		this.top = new DoubleLinkedListImpl<T>();
		this.elementsCount = 0;
	}

	@Override
	public void push(T element) throws StackOverflowException {
		if(isFull()) {
			throw new StackOverflowException();
		}

		if(element != null) {
			this.top.insert(element);
			this.elementsCount++;
		}

	}

	@Override
	public T pop() throws StackUnderflowException {
		T elementTop = this.top();
		if(isEmpty()) {
			throw new StackUnderflowException();
		}
		((DoubleLinkedListImpl<T>) this.top).removeLast();
		this.elementsCount--;

		return elementTop;
	}

	@Override
	public T top() {
		T result = null;
		if(!isEmpty()) {
			result = ((DoubleLinkedListImpl<T>) this.top).getLast().getData();
		}
		return result;
	}

	@Override
	public boolean isEmpty() {
		return this.elementsCount == 0;
	}

	@Override
	public boolean isFull() {
		return this.elementsCount ==  this.size;
	}

}
