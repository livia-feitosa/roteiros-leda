package problems;

import adt.bst.BSTImpl;
import adt.bst.BSTNode;

/**
 * Note que esta classe estende sua implementacao de BST (BSTImpl).
 * Dependendo do design que voce use, sua BSTImpl precisa ter apenas funcionando
 * corretamente o metodo insert para que voce consiga testar esta classe.
 */
public class FloorCeilBSTImpl extends BSTImpl<Integer> implements FloorCeil {

	/**
	 * Esse calculo deve ser feito usando a BST. 
	 * Restricoes
	 * - O unico metodo da BST que voce pode usar eh o insert. Ou seja, dentro
	 * do metodo floor pode-se apenas invocar this.insert(elem) da BST
	 * - Voce DEVE implementar seu metodo usando recursao
	 * - Voce NAO pode usar nenhum algoritmo de ordenacao
	 * - Voce NAO pode usar memoria/estrutura auxiliar
	 * - Seu algoritmo DEVE ter complexidade O(n), onde n eh o tamanho do array
	 * ENTRETANTO, o processo de buscar o ceil DEVE ser O(log n)
	 */
	@Override
	public Integer floor(Integer[] array, Integer numero) {
		this.root = new BSTNode<Integer>();
		Integer floor = null;

		if(array != null && array.length > 0) {
			insertAll(array, 0);
			floor = findFloor(this.root, numero, null);
		}
		return floor;
	}

	private void insertAll(Integer[] array, int index) {
		if(index < array.length) {
			if(array[index] != null) {
				this.insert(array[index]);
			}
			insertAll(array, index + 1);
		}
	}

	private Integer findFloor(BSTNode<Integer> node, Integer numero, Integer bestFloor) {
		Integer result = bestFloor;
		if(node != null && !node.isEmpty()) {
			Integer nodeValue = node.getData();
			int comparison = nodeValue.compareTo(numero);
			
			if(comparison == 0) {
				result = nodeValue;
			} else if(comparison < 0) {
				result = findFloor((BSTNode<Integer>) node.getRight(), numero, nodeValue);
			} else {
				result = findFloor((BSTNode<Integer>) node.getLeft(), numero, bestFloor);
			}
		}
		return result;
	}

	/**
   * Esse calculo deve ser feito usando a BST. 
	 * 
	 * Restricoes
	 * - O unico metodo da BST que voce pode usar eh o insert. Ou seja, dentro
	 * do metodo floor pode-se apenas invocar this.insert(elem) da BST
	 * - Voce DEVE implementar seu metodo usando recursao
	 * - Voce NAO pode usar nenhum algoritmo de ordenacao
	 * - Voce NAO pode usar memoria/estrutura auxiliar
	 * - Seu algoritmo DEVE ter complexidade O(n), onde n eh o tamanho do array
	 * ENTRETANTO, o processo de buscar o ceil DEVE ser O(log n)
	 */
	@Override
	public Integer ceil(Integer[] array, Integer numero) {
		this.root = new BSTNode<Integer>();
		Integer ceil = null;

		if(array != null && array.length > 0) {
			insertAll(array, 0);
			ceil = findCeil(this.root, numero, null);
		}
		return ceil;
	}

	private Integer findCeil(BSTNode<Integer> node, Integer numero, Integer bestCeil) {
		Integer result = bestCeil;
		if(node != null && !node.isEmpty()) {
			Integer nodeValue = node.getData();
			int comparison = nodeValue.compareTo(numero);
			
			if(comparison == 0) {
				result = nodeValue;
			} else if(comparison > 0) {
				result = findCeil((BSTNode<Integer>) node.getLeft(), numero, nodeValue);
			} else {
				result = findCeil((BSTNode<Integer>) node.getRight(), numero, bestCeil);
			}
		}
		return result;
	}

}
