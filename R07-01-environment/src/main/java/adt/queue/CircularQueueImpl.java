package adt.queue;

@SuppressWarnings("unused")
public class CircularQueueImpl<T> implements Queue<T> {

	protected T[] array;
	protected int tail;
	protected int head;
	protected int elements;

	@SuppressWarnings("unchecked")
	public CircularQueueImpl(int size) {
		array = (T[]) new Object[size];
		head = -1;
		tail = -1;
		elements = 0;
	}

	@Override
	public void enqueue(T element) throws QueueOverflowException {
		if(isFull()) {
			throw new QueueOverflowException();
		}

		if(element != null) {
			tail = (tail + 1) % array.length;
			array[tail] = element;
			if(elements == 0) {
				head = tail;
			}
			elements++;
		}
	}

	@Override
	public T dequeue() throws QueueUnderflowException {
		if(isEmpty()) {
			throw new QueueUnderflowException();
		}

		T ans = head();
		array[head] = null;
		head = (head + 1) % array.length;
		elements--;
		return ans;
	}

	@Override
	public T head() {
		T ans = null;
		if(!isEmpty()) {
			ans = array[head];
		}
		return ans;
	}

	@Override
	public boolean isEmpty() {
		return elements == 0;
	}

	@Override
	public boolean isFull() {
		return elements == array.length;
	}

}
