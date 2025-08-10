package oopbasics;

public class Recur {
	static void guna(int n) {
		if(n==19) {
			return ;
		}
		System.out.println(n);
		guna(n+1);
	}
     public static void main(String[] args) {
	
    	int n=1;
    	System.out.println("by using recursion meth");
    	guna(n);
    	
}
}
