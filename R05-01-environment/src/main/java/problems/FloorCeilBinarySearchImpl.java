/*
package problems;

/**
 * Calcula o floor e ceil de um numero em um array usando a estrategia de busca
 * binaria.
 * 
 * Restricoes: 
 * - Algoritmo DEVE ser in-place (o uso de memória auxiliar deve ser O(1)). 
 * - O tempo de seu algoritmo deve ser O(log n).
 * - Você deve usar a estratégia de busca binária para resolver o problema.
 * - Você DEVE usar recursão para resolver o problema. Sua solução não pode conter loops (for, while, etc).
 * - Você NÃO pode usar return em métodos void
 * - Você NÃO pode usar mais de um retur em método que retorna algum valor
 * - Você NÃO pode criar atributos novos na classe
 * - Você pode implementar no máximo 2 métodos auxiliares com, no máximo, 4 parâmetros cada um.
 * 
 * @author Adalberto
 *
 */

<<<<<<< HEAD
=======
/* 
>>>>>>> 3adb6fbd2d923c9502a866bf0b786a286b7cd0a1
public class FloorCeilBinarySearchImpl implements FloorCeil {

	@Override
	public Integer floor(Integer[] array, Integer x) {
		Integer result = null;
		if(array != null && array.length > 0 && x != null) {
			result = helperFloor(array, x, 0, array.length - 1);
		}
		return result;
	}

	@Override
	public Integer ceil(Integer[] array, Integer x) {
		Integer result = null;
		if(array != null && array.length > 0 && x != null) {
			result = helperCeil(array, x, 0, array.length - 1);
		}
		return result;
	}

<<<<<<< HEAD
	private Integer helperFloor(Integer[] array, Integer x, Integer left, Integer right) {
		Integer result = null;
		if(left <= right) {
			Integer mid = (left + right) / 2;
			if(array[mid] == x) {
				result = array[mid];
			} else if(array[mid] > x) {
				result = helperFloor(array, x, left, mid - 1);
			} else {
				result = helperFloor(array, x, mid + 1, right);
				if(result == null) {
					result = array[mid];
				}
			}
		}
		return result;
	}

	private Integer helperCeil(Integer[] array, Integer x, Integer left, Integer right) {
		Integer result = null;
		if(left <= right) {
			Integer mid = (left + right) / 2;
			if(array[mid] == x) {
				result = array[mid];
			} else if(array[mid] < x) {
				result = helperCeil(array, x, mid + 1, right);
			} else {
				result = helperCeil(array, x, left, mid -1);
				if(result == null) {
					result = array[mid];
				}
			}
		}
		return result;
	}
=======
	private Interger floorHelper(Interger [] array, Interger x, int leftIndex, int rightIndex) {
		if(leftIndex <= rightIndex) {
			int mid =  leftIndex + (rightIndex - leftIndex) / 2;
		}
/* 
		if (array[mid] == x) {
			//... 
		}

		if (array[mid] <= x) {
			//...
		}

		if (array[mid] >= x) {
			//...
		}
		*/
/*		}
>>>>>>> 3adb6fbd2d923c9502a866bf0b786a286b7cd0a1
}
*/
