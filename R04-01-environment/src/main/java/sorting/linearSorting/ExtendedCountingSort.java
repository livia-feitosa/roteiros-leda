package sorting.linearSorting;

import sorting.AbstractSorting;

/**
 * Classe que implementa do Counting Sort vista em sala. Desta vez este
 * algoritmo deve satisfazer os seguitnes requisitos:
 * - Alocar o tamanho minimo possivel para o array de contadores (C)
 * - Ser capaz de ordenar arrays contendo numeros negativos
 */
public class ExtendedCountingSort extends AbstractSorting<Integer> {

	@Override
	public void sort(Integer[] array, int leftIndex, int rightIndex) {
		if(array != null && leftIndex >= 0 && rightIndex < array.length && leftIndex < rightIndex) {
			int maiorIndex = array[leftIndex];
			int menorIndex = array[leftIndex];

			for(int i = leftIndex; i <= rightIndex; i++) {
				if(array[i] > maiorIndex){
					maiorIndex = array[i];
				}

				if(array[i] < menorIndex) {
					menorIndex = array[i];	
				}
			}

			int[] C = new int[maiorIndex - menorIndex + 1];
			Integer[] B = new Integer[array.length];

			for(int i = leftIndex; i <= rightIndex; i++) {
				C[array[i] - menorIndex]++;
			
			}

			for(int i = 1; i < C.length; i++) {
				C[i] += C[i -1];
			}

			for(int i = rightIndex; i >= leftIndex; i--) {
				B[C[array[i] - menorIndex] - 1] = array[i];
				C[array[i] - menorIndex]--;
			}

			int j = 0;
			for(int i = leftIndex; i <= rightIndex; i++) {
				array[i] = B[j];
				j++;
			}
		}
	}
}
