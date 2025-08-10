package stringbasics;
public class counttheletters{
public static void main(String[] args) {
 
		String st="GuNAvAtHi is a good girl";
		int arr[]=new int[128];
		int max;
	
		for(char ch:st.toCharArray()) {
			if(ch>='a'&&ch<='z') {
			arr[ch]++;
		}
			else if(ch>='A'&&ch<='Z') {
				arr[ch]++;
			}
		}
		for(int i='A';i<'Z';i++) {
			if(arr[i]!=0) {
				System.out.println((char)(i)+":"+arr[i]);
			}
		for( i='a';i<'z';i++) {
			if(arr[i]!=0) {
				System.out.println((char)(i)+":"+arr[i]);
			}int c=arr[i];
			if(c>i) {
				System.out.println();
			}
		}
		}
		}
}