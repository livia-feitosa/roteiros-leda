package adt.linkedList;

public class DoubleLinkedListImpl<T> extends SingleLinkedListImpl<T> implements
		DoubleLinkedList<T> {

	protected DoubleLinkedListNode<T> last;

	public DoubleLinkedListImpl() {
		DoubleLinkedListNode<T> nil = new DoubleLinkedListNode<>();

		this.last = nil;
		this.head = nil;
	}

	@Override
	public void insertFirst(T element) {
		DoubleLinkedListNode<T> oldHead = (DoubleLinkedListNode<T>) this.getHead();
		DoubleLinkedListNode<T> newHead = new DoubleLinkedListNode<T>(element, oldHead, oldHead.getPrevious());

		oldHead.setPrevious(newHead);
		newHead.getPrevious().setNext(newHead);

		if(this.getHead().isNIL()) {
			this.setLast(newHead);
		} 
		this.setHead(newHead);
	}

	@Override
	public void removeFirst() {
		DoubleLinkedListNode<T> oldHead = (DoubleLinkedListNode<T>) this.getHead();

		if(!oldHead.isNIL()) {
			DoubleLinkedListNode newHead = (DoubleLinkedListNode<T>) oldHead.getNext();
			newHead.setPrevious(oldHead.getPrevious());
			oldHead.getPrevious().setNext(newHead);

			if(newHead.isNIL()) {
				this.setLast(newHead);
			}
			this.setHead(newHead);
		}
	}

	@Override
	public void removeLast() {
		DoubleLinkedListNode<T> oldLast = (DoubleLinkedListNode<T>) this.getLast();

		if(!oldLast.isNIL()) {
			DoubleLinkedListNode<T> newLast = oldLast.getPrevious();
			newLast.setNext(oldLast.getNext());

			((DoubleLinkedListNode<T>) oldLast.getNext()).setPrevious(newLast);

			if(newLast.isNIL()) {
				this.setHead(newLast);
			}
			this.setLast(newLast);
		}
	}

	public DoubleLinkedListNode<T> getLast() {
		return last;
	}

	public void setLast(DoubleLinkedListNode<T> last) {
		this.last = last;
	}

}
