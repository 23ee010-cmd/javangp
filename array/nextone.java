package array;
import java.util.Scanner;

public class nextone {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

		int arr[]= {5,7,12,4};

		int max = arr[0];

		for(int i:arr) {

			if(i>max) {

				max=i;

			}

		}

		System.out.println("Maximum element is: "+max);

	}



}
