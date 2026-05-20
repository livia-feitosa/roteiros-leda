package sorting.divideAndConquer;

import sorting.AbstractSorting;

/**
 * Merge sort is based on the divide-and-conquer paradigm. The algorithm
 * consists of recursively dividing the unsorted list in the middle, sorting
 * each sublist, and then merging them into one single sorted list. Notice that
 * if the list has length == 1, it is already sorted.
 */
public class MergeSort<T extends Comparable<T>> extends AbstractSorting<T> {
	
	@Override
	public void sort(T[] array, int leftIndex, int rightIndex) {
		if (leftIndex < rightIndex) {
			int middle = (leftIndex + rightIndex) / 2;
			sort(array, leftIndex, middle);
			sort(array, middle + 1, rightIndex);
			merge(array, leftIndex, middle, rightIndex);
		}
	}

	public void merge(T[] array, int leftIndex, int middle, int rightIndex) {
		int leftSize = middle - leftIndex + 1;
		int rightSize = rightIndex - middle;

		T[] leftArray = (T[]) new Comparable[leftSize];
		T[] rightArray = (T[]) new Comparable[rightSize];

		for (int i = 0; i < leftSize; i++) {
			leftArray[i] = array[leftIndex + i];
		}
		for (int j = 0; j < rightSize; j++) {
			rightArray[j] = array[middle + 1 + j];
		}

		int i = 0, j = 0, k = leftIndex;
		while (i < leftSize && j < rightSize) {
			if (leftArray[i].compareTo(rightArray[j]) <= 0) {
				array[k++] = leftArray[i++];
			} else {
				array[k++] = rightArray[j++];
			}
		}

		while (i < leftSize) {
			array[k++] = leftArray[i++];
		}
		while (j < rightSize) {
			array[k++] = rightArray[j++];
		}
	}
}
