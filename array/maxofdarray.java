package array;



public class maxofdarray {

		public static void main(String[] args) {
			int arr[][]= {{5,7,12,98},{2,100,7,3}};

			for(int k=0;k<arr.length;k++) {

				int max=arr[k][0];

			for(int i=1;i<arr[k].length;i++) {

				if(arr[k][i]>max) {

					max=arr[k][i];

				}

		    }

			System.out.println("Maximum element in row "+k+" is: "+max);

		    }

		}

	}

