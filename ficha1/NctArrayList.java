package ficha1;

import java.util.Iterator;

public class NctArrayList<T> implements NctList<T>{

    private T[] dados;
    private int tamanho;

    
    @SuppressWarnings("unchecked")
    public NctArrayList() {
        dados = (T[]) new Object[10];
        tamanho = 0;
    }
  
    
    @Override
    public void add(T element) {
    	dados[tamanho] = element;
    	tamanho++;
    	
    }
    
    
	@Override
	public T get(int index) {
		// TODO Auto-generated method stub
		return null;
	}
	

	@Override
	public void add(T element, int index) {
		// TODO Auto-generated method stub
		
	}

	
	@Override
	public void remove(int index) {
		// TODO Auto-generated method stub
		
	}

	
	@Override
	public int getSize() {
		return this.tamanho;
	}
    
	
//	DEIXAR COMO IMPLEMENTAÇÃO FINAL
	@Override
	public Iterator<T> iterator() {
		// TODO Auto-generated method stub
		return null;
	}
}