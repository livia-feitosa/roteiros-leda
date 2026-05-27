package sorting.linearSorting;

import sorting.AbstractSorting;

/**
 * Classe que implementa a estratégia de Counting Sort vista em sala.
 *
 * Procure evitar desperdício de memória: AO INVÉS de alocar o array de contadores
 * com um tamanho arbitrariamente grande (por exemplo, com o maior valor de entrada possível),
 * aloque este array com o tamanho sendo o máximo inteiro presente no array a ser ordenado.
 *
 * Seu algoritmo deve assumir que o array de entrada nao possui numeros negativos,
 * ou seja, possui apenas numeros inteiros positivos e o zero.
 *
 */
public class CountingSort extends AbstractSorting<Integer> {

	@Override
	public void sort(Integer[] array, int leftIndex, int rightIndex) {
		if(array != null && leftIndex >= 0 && rightIndex < array.length && leftIndex < rightIndex) {
			countingSort(array, leftIndex, rightIndex);
		}
	}

	private void countingSort(Integer[] array, int leftIndex, int rightIndex) {
		int maior = array[leftIndex];
		for(int i = leftIndex; i <= rightIndex; i++) {
			if (array[i] > maior) {
				maior = array[i];
			}
		}

		int[] C = new int[maior + 1];
		Integer[] B = new Integer[array.length];

		for(int i = leftIndex; i <= rightIndex; i++) {
			C[array[i]]++;
		}

		for(int i = 1; i < C.length; i++) {
			C[i] += C[i - 1];
		}

		for(int i = rightIndex; i >= leftIndex; i--) {
			B[C[array[i]] -1] = array[i];
			C[array[i]]--;
		}
		
		int j = 0;
		for(int i = leftIndex; i <= rightIndex; i++) {
			array[i] = B[j];
			j++;
		}
	}

}
