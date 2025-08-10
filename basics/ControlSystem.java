package basics;

import java.util.Scanner;
public class ControlSystem {
	public static void main(String args[]) {
		try (Scanner sc = new Scanner(System.in)) {
			int n=sc.nextInt();
int arr[]= new int[n];
float sum=0;
float avg=0;
for (int i=0;i<n;i++){
System.out.println("enter:"+(i+1));
arr[i]=sc.nextInt();
sum+=arr[i];
}
avg=sum/arr.length;
for(int i : arr) {
			System.out.print(i+" ");
}
System.out.println("avg:"+avg+"\nsum:"+sum);
		}
	}
}
