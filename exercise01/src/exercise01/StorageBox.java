package exercise01;

import java.util.ArrayList;

public class StorageBox {
	private ArrayList<Object> boxContainer;
	private int size; 
	
	public StorageBox(int size) {
		this.boxContainer = new ArrayList<Object>();
		this.size = size;
	}
	
	public boolean isEmpty() {
		return this.boxContainer.isEmpty();
	}
	
	public boolean isFull() {
		return this.boxContainer.size() >= this.size;
	}
	
	public void push(Object x) {
		if (this.isFull()) {
			throw new IllegalStateException("Storage is Full");
		}
		this.boxContainer.add(x);
	}
	
	public Object pop() {
		if (!this.isEmpty()) {
			return this.boxContainer.remove(this.boxContainer.size()-1);
		}
		return null;
		
	}
	
	public Object top() {
		return (this.isEmpty()) ? null : this.boxContainer.get(this.boxContainer.size()-1) ;
	}

}
