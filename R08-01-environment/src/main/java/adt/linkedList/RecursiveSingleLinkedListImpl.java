package adt.linkedList;

public class RecursiveSingleLinkedListImpl<T> implements LinkedList<T> {

	protected T data;
	protected RecursiveSingleLinkedListImpl<T> next;

	public RecursiveSingleLinkedListImpl() {

	}


	@Override
	public boolean isEmpty() {
		return this.data == null;
	}

	@Override
	public int size() {
		int result = 0;
		if(this.isEmpty()) {
			result = 0;
		} else {
			result = 1 + this.next.size();
		}
		return result;
	}

	@Override
	public T search(T element) {
		T ans = null;
		if(element != null && !this.isEmpty()) {
			if(this.data.equals(element)) {
				ans = this.data;
			} else {
				ans = this.next.search(element);
			}
		}
		return ans;
	}

	@Override
	public void insert(T element) {
		if(element != null) {
			if(this.isEmpty()) {
				this.data = element;
				this.next = new RecursiveSingleLinkedListImpl<>();
			} else {
				this.next.insert(element);
			}
		}
	}

	@Override
	public void remove(T element) {
		if(element != null && !this.isEmpty()) {
			if(this.data.equals(element)) {
				this.data = this.next.getData();
				this.next = this.next.getNext();
			} else {
				this.next.remove(element);
			}
		}
	}

	@Override
	public T[] toArray() {
		T[] result = (T[]) new Object[this.size()];
		getValues(result, this, 0);
		return result;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	public RecursiveSingleLinkedListImpl<T> getNext() {
		return next;
	}

	public void setNext(RecursiveSingleLinkedListImpl<T> next) {
		this.next = next;
	}

	private void getValues(T[] array, RecursiveSingleLinkedListImpl<T> node, int index) {
		if(!node.isEmpty()) {
			array[index] = node.getData();
			getValues(array, node.getNext(), index + 1);
		}
	}

}
