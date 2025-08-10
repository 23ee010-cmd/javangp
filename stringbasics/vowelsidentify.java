package stringbasics;

public class vowelsidentify {
	public static void main(String[] args) {

		String st1="gunavathi";

		char ch;

		for(int i=0;i<st1.length();i++) {

			ch=st1.charAt(i);

			if(ch=='a'||ch=='i'||ch=='o'||ch=='u'||ch=='e'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {

				System.out.println(i+" : "+ch);

			}

		}

	}

}
