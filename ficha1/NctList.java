package ficha1;

public interface NctList<T> extends Iterable<T>{

	/**
	 * Retorna um elemento na posição especificada.
	 * 
	 * @param index é o índice do elemento a ser retornado
	 * @return o elemento presente no {@code index}
	 */
	public T get(int index);
	

	/**
	 * Adiciona um elemento no fim da lista
	 * @param element é o elemento a ser adicionado
	 */
	public void add(T element);
	
	
	/**
	 * Adiciona um elemento em qualquer posição da lista.
	 * 
	 * @param element é o elemento a ser adicionado
	 * @param index é o índice em que o elemento será adicionado
	 */
	public void add(T element, int index);
	
	
	/**
	 * Remove um elemento em uma posição específica.
	 * 
	 * @param index é o índice do elemento
	 */
	public void remove(int index);
		
	
	/**
	 * Retorna o tamanho da lista.
	 * @return o tamanho da lista
	 */
	public int getSize();

}
