package sorting.divideAndConquer.quicksort3;

import static util.Util.swap;

import sorting.AbstractSorting;

/**
 * A classe QuickSortMedianOfThree representa uma variação do QuickSort que
 * funciona de forma ligeiramente diferente. Relembre que quando o pivô
 * escolhido divide o array aproximadamente na metade, o QuickSort tem um
 * desempenho perto do ótimo. Para aproximar a entrada do caso ótimo, diversas
 * abordagens podem ser utilizadas. Uma delas é usar a mediana de 3 para achar o
 * pivô. Essa técnica consiste no seguinte:
 * 1. Comparar o elemento mais a esquerda, o central e o mais a direita do
 * intervalo.
 * 2. Ordenar os elementos, tal que: A[left] < A[center] < A[right].
 * 3. Adotar o A[center] como pivô.
 * 4. Colocar o pivô na penúltima posição A[right-1].
 * 5. Aplicar o particionamento considerando o vetor menor, de A[left+1] até
 * A[right-1].
 * 6. Aplicar o algoritmo na particao a esquerda e na particao a direita do
 * pivô.
 */
public class QuickSortMedianOfThree<T extends Comparable<T>> extends
		AbstractSorting<T> {

	@Override
	public void sort(T[] array, int leftIndex, int rightIndex) {
		if (array != null && leftIndex >= 0 && rightIndex < array.length && leftIndex < rightIndex) {
			medianOfThree(array, leftIndex, rightIndex);
		}
	}

	private void medianOfThree(T[] array, int leftIndex, int rightIndex) {
		if (leftIndex < rightIndex) {
			if (rightIndex - leftIndex == 1) {
				if (array[leftIndex].compareTo(array[rightIndex]) > 0) {
					swap(array, leftIndex, rightIndex);
				}
			} else {
				int pivot = particionar(array, leftIndex, rightIndex);
				medianOfThree(array, leftIndex, pivot - 1);
				medianOfThree(array, pivot + 1, rightIndex);
			}
		}
	}

	private int particionar(T[] array, int leftIndex, int rightIndex) {
		int mid = (leftIndex + rightIndex) / 2;

		if (array[leftIndex].compareTo(array[mid]) > 0) {
			swap(array, leftIndex, mid);
		}

		if (array[leftIndex].compareTo(array[rightIndex]) > 0) {
			swap(array, leftIndex, rightIndex);
		}

		if (array[mid].compareTo(array[rightIndex]) > 0) {
			swap(array, mid, rightIndex);
		}

		swap(array, mid, rightIndex - 1);
		T pivot = array[rightIndex - 1];

		int i = leftIndex;
		for (int j = leftIndex + 1; j <= rightIndex - 2; j++) {
			if (array[j].compareTo(pivot) <= 0) {
				i++;
				swap(array, i, j);
			}
		}

		swap(array, i + 1, rightIndex - 1);
		return i + 1;
	}
}