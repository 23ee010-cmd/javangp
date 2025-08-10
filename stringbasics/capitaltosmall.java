package stringbasics;

public class capitaltosmall{
	public static void main(String[] args) {
		String q="GuNa";
		char ch;
		String res="";
		for(int i=0;i<q.length();i++) {
			ch=q.charAt(i);
			if(ch>='a'&&ch<='z') {
				ch=(char)(ch-32);
				
			}
			else if(ch>='A'&&ch<='Z') {
				ch=(char)(ch+32);
				
			}
			res=res+ch;
		}
		System.out.println(res);
	}

}
