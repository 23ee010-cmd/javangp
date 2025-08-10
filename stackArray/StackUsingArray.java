package stackArray;

public class StackUsingArray {
	int capacity=6;
	int top=-1;
	String arr[]=new String[capacity];
	
	void push(String data) {
		if(top>=capacity-1) {
			System.out.println("Stack overflow");
			return;
		}
		arr[++top]=data;
	}

	String pop() {
		if(top<=-1) {
			return null;
		}
		return arr[top--];
	}
	
    String peak() {
	   if(top<=-1) {
		  return null;
	}
	 return arr[top];
}

    int size() {
	    return top+1;
 }
    boolean isEmpty() {
    	if(top==1) {
    		return true;
    	}
    	return false;
    }	
}
    

