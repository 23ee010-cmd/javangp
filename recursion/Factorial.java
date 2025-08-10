package recursion;

public class Factorial {
	//Factorial using loop
	int loop(int num) {
		int fact=1;
		for(int i=2;i<=num;i++) {
			fact=fact*i;
			
		}
		return fact;
	}
	
	//Factorial using recursion
	int rec(int num) {
		if(num==1) {
			return 1;
		}
		return num*rec(num-1);
	}
	//binary to decimal
	int dec(int num) {//2
		if(num==0) {
			return 0;
		}
		else if(num==1) {
			return 1;
			
		}
		else {
			return dec(num/2)+(num%2);
		}
	}
	
	public static void main(String[] args) {
		Factorial f=new Factorial();
		int num=5;
		System.out.println("By Loop:"+f.loop(num));
		System.out.println("By Recursion:"+f.rec(num));
		System.out.println("decimal to binary:"+f.dec(num));//1
	
	}

} 
