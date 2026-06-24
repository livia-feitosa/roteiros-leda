package adt.linkedList;

public class DoubleLinkedListImpl<T> extends SingleLinkedListImpl<T> implements
		DoubleLinkedList<T> {

	protected DoubleLinkedListNode<T> last;

	public DoubleLinkedListImpl() {
		DoubleLinkedListNode<T> nil = new DoubleLinkedListNode<>();

		nil.setNext(nil);
		nil.setPrevious(nil);

		this.last = nil;
		this.head = nil;
	}

	@Override
    public void insert(T element) {
        if (element != null) {
            DoubleLinkedListNode<T> newLast = new DoubleLinkedListNode<>(element, (DoubleLinkedListNode<T>) this.getLast().getNext(), this.getLast());
            
            if (this.getLast().isNIL()) {
                this.head = newLast;
            } else {
                this.getLast().setNext(newLast);
            }
            
            this.setLast(newLast);
        }
    }

	@Override
	public void remove(T element) {
		if (element != null && !this.isEmpty()) {
			if (this.getHead().getData().equals(element)) {
            	this.removeFirst();
        	} else {
            	DoubleLinkedListNode<T> aux = (DoubleLinkedListNode<T>) this.getHead();
			
				while (!aux.isNIL() && !aux.getData().equals(element)) {
                	aux = (DoubleLinkedListNode<T>) aux.getNext();
            	}

				if (!aux.isNIL()) {
                	DoubleLinkedListNode<T> previousNode = aux.getPrevious();
                	DoubleLinkedListNode<T> nextNode = (DoubleLinkedListNode<T>) aux.getNext();
                
                	previousNode.setNext(nextNode);
                	nextNode.setPrevious(previousNode);

					if (aux == this.getLast()) {
                    	this.setLast(previousNode);
                	}
            	}
			}
    	}
	}

	@Override
	public void insertFirst(T element) {
	if (element != null) {
            DoubleLinkedListNode<T> oldHead = (DoubleLinkedListNode<T>) this.head;
            DoubleLinkedListNode<T> newHead = new DoubleLinkedListNode<T>(element, oldHead, (DoubleLinkedListNode<T>) oldHead.getPrevious());

            oldHead.setPrevious(newHead);
            if (newHead.getPrevious() != null) {
                ((DoubleLinkedListNode<T>) newHead.getPrevious()).setNext(newHead);
            }

            if (oldHead.isNIL()) {
                this.setLast(newHead);
            } 
            this.head = newHead;
        }
    }

	@Override
	public void removeFirst() {
		if (!this.head.isNIL()) {
            DoubleLinkedListNode<T> oldHead = (DoubleLinkedListNode<T>) this.head;
            DoubleLinkedListNode<T> newHead = (DoubleLinkedListNode<T>) oldHead.getNext();
            
            newHead.setPrevious((DoubleLinkedListNode<T>) oldHead.getPrevious());
            if (oldHead.getPrevious() != null) {
                ((DoubleLinkedListNode<T>) oldHead.getPrevious()).setNext(newHead);
            }

            if (newHead.isNIL()) {
                this.setLast(newHead);
            }
            this.head = newHead;
        }
    }

	@Override
	public void removeLast() {
		DoubleLinkedListNode<T> oldLast = (DoubleLinkedListNode<T>) this.getLast();

        if (!oldLast.isNIL()) {
            DoubleLinkedListNode<T> newLast = oldLast.getPrevious();
            newLast.setNext(oldLast.getNext());

            if (oldLast.getNext() != null) {
                ((DoubleLinkedListNode<T>) oldLast.getNext()).setPrevious(newLast);
            }

            if (newLast.isNIL()) {
                this.head = newLast;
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
