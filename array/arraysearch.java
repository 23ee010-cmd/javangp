package array;

import java.util.Scanner;

public class arraysearch {

	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
	int arr[]= new int[n];
	for (int i=0;i<n;i++){
	System.out.println("enter:"+(i+1));
	arr[i]=sc.nextInt();
	}
	System.out.println("enter the saear element");
	int search=sc.nextInt();
	boolean flag=false;
	for (int i=arr.length-1;i>=0;i--){
		if(arr[i]==search) {
			flag=true;
			
		}
	}
	if(flag) {
	System.out.println("search element found");
	}
	else {
		System.out.println("search element not found");
		
	}
	}
}
	
