
package application;

public class Node <T> {
	  public T data;
	  public Node<T> prev;
      public Node<T> next;
    
    
      
    public Node(T data) {
        this.data = data;
        this.prev = null; 
        this.next = null;
       
        
    }


	public T getData() {
		return data;
	}


	public void setData(T data) {
		this.data = data;
	}


	public Node<T> getPrev() {
		return prev;
	}


	public void setPrev(Node<T> prev) {
		this.prev = prev;
	}


	public Node<T> getNext() {
		return next;
	}


	public void setNext(Node<T> next) {
		this.next = next;
	}

}

