package sorting.divideAndConquer;

import java.util.Arrays;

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
		if (array != null && leftIndex >= 0 && rightIndex < array.length && leftIndex < rightIndex) {			
			int middle = (leftIndex + rightIndex) / 2;
			sort(array, leftIndex, middle);
			sort(array, middle + 1, rightIndex);
			merge(array, leftIndex, rightIndex);
		}
	}

	public void merge(T[] array, int leftIndex, int rightIndex) {
		int middle = (leftIndex + rightIndex) / 2;

		T[] leftArray = Arrays.copyOfRange(array, leftIndex, middle + 1);
		T[] rightArray = Arrays.copyOfRange(array, middle + 1, rightIndex + 1);

		int i = 0;
		int j  = 0 ;
		int k = leftIndex;
		int leftSize = leftArray.length;
		int rightSize = rightArray.length;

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
