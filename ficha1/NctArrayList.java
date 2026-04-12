package ficha1;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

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
    	
    	if(element == null || Objects.isNull(element)) throw new NoSuchElementException("Objeto " + element + " não existe (está nulo).");
    	
    	if(this.tamanho == this.dados.length) aumentarArray();
    	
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

		if(this.tamanho == 0 && index > 0) throw new RuntimeException("Lista vazia;");
		
		if(element == null || Objects.isNull(element)) throw new NoSuchElementException("Objeto " + element + " não existe (está nulo).");
		
		if(index == this.tamanho) {
			this.add(element);
			return;
		}
		
		for(int i = this.tamanho; i > index; i--) {
			
			this.dados[i] = this.dados[i - 1];
			
		}
		
		this.dados[index] = element;
		this.tamanho++;
		
	}

	
	@Override
	public void remove(int index) {
		// TODO Auto-generated method stub
		
	}

	
	@Override
	public int getSize() {
		return this.tamanho;
	}
	
	
	@SuppressWarnings("unchecked")
	private void aumentarArray() {
		
		T[] novoArray = (T[]) new Object[this.tamanho * 2];
		
		for(int i = 0; i < this.dados.length; i++) {
			novoArray[i] = this.dados[i];
		}
		
		this.dados = novoArray;
		
	}
    
	
//	DEIXAR COMO IMPLEMENTAÇÃO FINAL
	@Override
	public Iterator<T> iterator() {

		return null;
	}
}